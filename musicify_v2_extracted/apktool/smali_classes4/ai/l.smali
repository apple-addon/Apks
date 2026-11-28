.class public Lai/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lai/l$a;
    }
.end annotation


# direct methods
.method public static a(Lai/m;Loi/a;)Lai/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lai/m;",
            "Loi/a<",
            "+TT;>;)",
            "Lai/k<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "initializer"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lai/l$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, v0, p0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p0, v0, :cond_2

    .line 21
    .line 22
    sget-object v0, Lai/B;->a:Lai/B;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq p0, v1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    if-ne p0, v1, :cond_0

    .line 29
    .line 30
    new-instance p0, Lai/F;

    .line 31
    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lai/F;->a:Loi/a;

    .line 36
    .line 37
    iput-object v0, p0, Lai/F;->b:Ljava/lang/Object;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    new-instance p0, Lai/n;

    .line 41
    .line 42
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_1
    new-instance p0, Lai/s;

    .line 47
    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lai/s;->a:Loi/a;

    .line 52
    .line 53
    iput-object v0, p0, Lai/s;->b:Ljava/lang/Object;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_2
    new-instance p0, Lai/t;

    .line 57
    .line 58
    invoke-direct {p0, p1}, Lai/t;-><init>(Loi/a;)V

    .line 59
    .line 60
    .line 61
    return-object p0
.end method

.method public static b(Loi/a;)Lai/t;
    .locals 1

    .line 1
    const-string v0, "initializer"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lai/t;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lai/t;-><init>(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
