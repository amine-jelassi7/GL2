def deco1(func):
    def wrapper():
        print("debut1")
        func()
        print("fin1")
    return wrapper


def deco2(func):
    def wrapper():
        print("debut2")
        func()
        print("fin2")
    return wrapper

@deco1
@deco2
def say_hello():
    print("func")


if __name__ == "__main__":
    say_hello()