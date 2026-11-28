.class public final Lg7/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld7/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld7/b<",
        "Llb/b;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Landroid/content/Context;Ljava/util/LinkedHashMap;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, LCk/b0;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getApplicationContext(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1}, LCk/b0;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p2, Llb/a;->a:LCk/b0;

    .line 20
    .line 21
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    new-instance v0, Lg7/b;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lg7/b$a;->ORGANIC:Lg7/b$a;

    .line 31
    .line 32
    const-string v1, "dialogContext"

    .line 33
    .line 34
    const-string v2, "ORGANIC"

    .line 35
    .line 36
    invoke-static {v1, v2}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iput-object v1, v0, Lg7/b;->b:Ljava/util/Map;

    .line 41
    .line 42
    iput-object v0, p2, Llb/a;->b:Lg7/b;

    .line 43
    .line 44
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p2, Llb/a;->c:Lcom/apple/android/music/metrics/f;

    .line 53
    .line 54
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    new-instance v0, Lmb/b;

    .line 59
    .line 60
    invoke-direct {v0}, Lmb/b;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v0, p2, Llb/a;->d:Lmb/b;

    .line 64
    .line 65
    new-instance p2, Lg7/d;

    .line 66
    .line 67
    invoke-direct {p2, p1}, Lg7/d;-><init>(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lee/j;

    .line 71
    .line 72
    invoke-direct {v0, p0, p1}, Lee/j;-><init>(Lg7/e;Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    sput-object p2, LP8/a;->d:Lg7/d;

    .line 76
    .line 77
    sput-object v0, LP8/a;->e:Lee/j;

    .line 78
    .line 79
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method
