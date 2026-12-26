def add(a, b):
    return a + b

def subtract(a, b):
    return a - b

def multiply(a, b):
    return a * b

def unused():
    return 0

def compute():
    add(2,3)

class Calculator:
    def compute(self):
        x = add(3, 4)
        y = subtract(8, 2)
        z = multiply(x, y)
        return z

    def run(self):
        self.compute()

multiply(2, 3)
calculator = Calculator()
calculator.run()

