from functools import wraps


from functools import wraps

def memoize(func):
    cache = {}
    @wraps(func)
    def wrapper(n):
        if n not in cache:
            cache[n] = func(n)
        return cache[n]
    return wrapper

@memoize
def fibonacci(n):
    if n <= 1:
        return n
    return fibonacci(n - 1) + fibonacci(n - 2)


def compteur(func):
    @wraps(func)
    def wrapper():
        wrapper.count+=1
        print(f"Appel n°{wrapper.count} de la fonction {func.__name__}")
        func()
    wrapper.count = 0
    return wrapper



@compteur
def say_hello():
    print("hello")


if __name__ == "__main__" : 
    print(fibonacci(10))   # 55
    print(fibonacci(100))  # 354224848179261915075 