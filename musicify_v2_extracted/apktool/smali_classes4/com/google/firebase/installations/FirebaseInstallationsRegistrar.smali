.class public Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final LIBRARY_NAME:Ljava/lang/String; = "fire-installations"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lpg/v;)LQg/g;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->lambda$getComponents$0(Lpg/b;)LQg/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static lambda$getComponents$0(Lpg/b;)LQg/g;
    .locals 7

    .line 1
    new-instance v0, LQg/f;

    .line 2
    .line 3
    const-class v1, Lkg/f;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lkg/f;

    .line 10
    .line 11
    const-class v2, LNg/g;

    .line 12
    .line 13
    invoke-interface {p0, v2}, Lpg/b;->f(Ljava/lang/Class;)LPg/b;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Lpg/u;

    .line 18
    .line 19
    const-class v4, Log/a;

    .line 20
    .line 21
    const-class v5, Ljava/util/concurrent/ExecutorService;

    .line 22
    .line 23
    invoke-direct {v3, v4, v5}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v3}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    new-instance v4, Lpg/u;

    .line 33
    .line 34
    const-class v5, Log/b;

    .line 35
    .line 36
    const-class v6, Ljava/util/concurrent/Executor;

    .line 37
    .line 38
    invoke-direct {v4, v5, v6}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p0, v4}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/util/concurrent/Executor;

    .line 46
    .line 47
    new-instance v4, Lqg/o;

    .line 48
    .line 49
    invoke-direct {v4, p0}, Lqg/o;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {v0, v1, v2, v3, v4}, LQg/f;-><init>(Lkg/f;LPg/b;Ljava/util/concurrent/ExecutorService;Lqg/o;)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lpg/a<",
            "*>;>;"
        }
    .end annotation

    .line 1
    const-class p0, LQg/g;

    .line 2
    .line 3
    invoke-static {p0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "fire-installations"

    .line 8
    .line 9
    iput-object v0, p0, Lpg/a$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-class v1, Lkg/f;

    .line 12
    .line 13
    invoke-static {v1}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0, v1}, Lpg/a$a;->a(Lpg/k;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lpg/k;

    .line 21
    .line 22
    const-class v2, LNg/g;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-direct {v1, v3, v4, v2}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lpg/a$a;->a(Lpg/k;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lpg/u;

    .line 33
    .line 34
    const-class v2, Log/a;

    .line 35
    .line 36
    const-class v5, Ljava/util/concurrent/ExecutorService;

    .line 37
    .line 38
    invoke-direct {v1, v2, v5}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lpg/k;

    .line 42
    .line 43
    invoke-direct {v2, v1, v4, v3}, Lpg/k;-><init>(Lpg/u;II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, Lpg/u;

    .line 50
    .line 51
    const-class v2, Log/b;

    .line 52
    .line 53
    const-class v5, Ljava/util/concurrent/Executor;

    .line 54
    .line 55
    invoke-direct {v1, v2, v5}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 56
    .line 57
    .line 58
    new-instance v2, Lpg/k;

    .line 59
    .line 60
    invoke-direct {v2, v1, v4, v3}, Lpg/k;-><init>(Lpg/u;II)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 64
    .line 65
    .line 66
    new-instance v1, LA3/f;

    .line 67
    .line 68
    const/4 v2, 0x2

    .line 69
    invoke-direct {v1, v2}, LA3/f;-><init>(I)V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lpg/a$a;->f:Lpg/d;

    .line 73
    .line 74
    invoke-virtual {p0}, Lpg/a$a;->b()Lpg/a;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance v1, LF3/m;

    .line 79
    .line 80
    const/4 v2, 0x1

    .line 81
    invoke-direct {v1, v2}, LF3/m;-><init>(I)V

    .line 82
    .line 83
    .line 84
    const-class v2, LNg/f;

    .line 85
    .line 86
    invoke-static {v2}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iput v4, v2, Lpg/a$a;->e:I

    .line 91
    .line 92
    new-instance v3, LJ4/Y;

    .line 93
    .line 94
    const/16 v4, 0x9

    .line 95
    .line 96
    invoke-direct {v3, v1, v4}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    iput-object v3, v2, Lpg/a$a;->f:Lpg/d;

    .line 100
    .line 101
    invoke-virtual {v2}, Lpg/a$a;->b()Lpg/a;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v2, "18.0.0"

    .line 106
    .line 107
    invoke-static {v0, v2}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    filled-new-array {p0, v1, v0}, [Lpg/a;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
.end method
