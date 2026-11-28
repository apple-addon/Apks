.class public Lorg/bytedeco/javacpp/tools/Info;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field annotations:[Ljava/lang/String;

.field base:Ljava/lang/String;

.field beanify:Z

.field cast:Z

.field cppNames:[Ljava/lang/String;

.field cppText:Ljava/lang/String;

.field cppTypes:[Ljava/lang/String;

.field define:Z

.field enumerate:Z

.field flatten:Z

.field friendly:Z

.field immutable:Z

.field javaNames:[Ljava/lang/String;

.field javaText:Ljava/lang/String;

.field linePatterns:[Ljava/lang/String;

.field objectify:Z

.field pointerTypes:[Ljava/lang/String;

.field purify:Z

.field skip:Z

.field skipDefaults:Z

.field translate:Z

.field upcast:Z

.field valueTypes:[Ljava/lang/String;

.field virtualize:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    .line 10
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 11
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    .line 12
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    .line 13
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    .line 14
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    .line 15
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    .line 16
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    .line 17
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    .line 18
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 19
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    .line 20
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    .line 21
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    .line 22
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    .line 23
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    .line 24
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 25
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Info;)V
    .locals 2

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 52
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 53
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    .line 54
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    .line 55
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 56
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    .line 57
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    .line 58
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 59
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    .line 60
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 61
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    .line 62
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    .line 63
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    .line 64
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    .line 65
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    .line 66
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    .line 67
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    .line 68
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 69
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    .line 70
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    .line 71
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    .line 72
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    .line 73
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    .line 74
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 75
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    .line 76
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 77
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v1, v0

    :goto_1
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    .line 78
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v1, v0

    :goto_2
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    .line 79
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object v1, v0

    :goto_3
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 80
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object v1, v0

    :goto_4
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    .line 81
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object v1, v0

    :goto_5
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    .line 82
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    :cond_6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    .line 83
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    .line 84
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 85
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    .line 86
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    .line 87
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    .line 88
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    .line 89
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    .line 90
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    .line 91
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    .line 92
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 93
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    .line 94
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    .line 95
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    .line 96
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    .line 97
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    .line 98
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 99
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/String;)V
    .locals 2

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    .line 28
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    .line 29
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 30
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    .line 31
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    .line 32
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 33
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    .line 34
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    .line 35
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    .line 36
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    .line 37
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    .line 38
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    .line 39
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    .line 40
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    .line 41
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    .line 42
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    .line 43
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    .line 44
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    .line 45
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    .line 46
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    .line 47
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    .line 48
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 49
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    .line 50
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public varargs annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->annotations:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public base(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->base:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public beanify()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    return-object p0
.end method

.method public beanify(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->beanify:Z

    return-object p0
.end method

.method public cast()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    return-object p0
.end method

.method public cast(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->cast:Z

    return-object p0
.end method

.method public varargs cppNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppNames:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public cppText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public varargs cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->cppTypes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public define()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    return-object p0
.end method

.method public define(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    return-object p0
.end method

.method public enumerate()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    return-object p0
.end method

.method public enumerate(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->enumerate:Z

    return-object p0
.end method

.method public flatten()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    return-object p0
.end method

.method public flatten(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->flatten:Z

    return-object p0
.end method

.method public friendly()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    return-object p0
.end method

.method public friendly(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->friendly:Z

    return-object p0
.end method

.method public immutable()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    return-object p0
.end method

.method public immutable(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->immutable:Z

    return-object p0
.end method

.method public varargs javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->javaText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public varargs linePatterns([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->linePatterns:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public objectify()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    return-object p0
.end method

.method public objectify(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->objectify:Z

    return-object p0
.end method

.method public varargs pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public purify()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    return-object p0
.end method

.method public purify(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->purify:Z

    return-object p0
.end method

.method public skip()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    return-object p0
.end method

.method public skip(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    return-object p0
.end method

.method public skipDefaults()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    return-object p0
.end method

.method public skipDefaults(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults:Z

    return-object p0
.end method

.method public translate()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    return-object p0
.end method

.method public translate(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->translate:Z

    return-object p0
.end method

.method public upcast()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    return-object p0
.end method

.method public upcast(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->upcast:Z

    return-object p0
.end method

.method public varargs valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public virtualize()Lorg/bytedeco/javacpp/tools/Info;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    return-object p0
.end method

.method public virtualize(Z)Lorg/bytedeco/javacpp/tools/Info;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Info;->virtualize:Z

    return-object p0
.end method
