
def compteur(func):
    def wrapper():
        wrapper.count+=1
        print(f"Appel n°{wrapper.count} de la fonction {func.__name__}")
        return func()
    wrapper.count = 0
    return wrapper



@compteur
def say_hello():
    print("hello")


if __name__ == "__main__" : 
    say_hello()
    say_hello()
    say_hello()
    say_hello()