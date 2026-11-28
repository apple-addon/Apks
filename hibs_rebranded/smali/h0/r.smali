.class public final Lh0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(ILyc/p;Lyc/l;Lyc/r;)Landroid/util/LruCache;
    .locals 1
    .param p1    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/r;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(I",
            "Lyc/p<",
            "-TK;-TV;",
            "Ljava/lang/Integer;",
            ">;",
            "Lyc/l<",
            "-TK;+TV;>;",
            "Lyc/r<",
            "-",
            "Ljava/lang/Boolean;",
            "-TK;-TV;-TV;",
            "Lac/T0;",
            ">;)",
            "Landroid/util/LruCache<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Lh0/r$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lh0/r$d;-><init>(ILyc/p;Lyc/l;Lyc/r;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic b(ILyc/p;Lyc/l;Lyc/r;ILjava/lang/Object;)Landroid/util/LruCache;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lh0/r$a;->a:Lh0/r$a;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x4

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    sget-object p2, Lh0/r$b;->a:Lh0/r$b;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x8

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    sget-object p3, Lh0/r$c;->a:Lh0/r$c;

    .line 18
    .line 19
    :cond_2
    new-instance p4, Lh0/r$d;

    .line 20
    .line 21
    invoke-direct {p4, p0, p1, p2, p3}, Lh0/r$d;-><init>(ILyc/p;Lyc/l;Lyc/r;)V

    .line 22
    .line 23
    .line 24
    return-object p4
.end method
