.class public Lcom/google/firebase/datatransport/TransportRegistrar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final LIBRARY_NAME:Ljava/lang/String; = "fire-transport"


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

.method public static synthetic a(Lpg/v;)LEd/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/datatransport/TransportRegistrar;->lambda$getComponents$2(Lpg/b;)LEd/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lpg/v;)LEd/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/datatransport/TransportRegistrar;->lambda$getComponents$1(Lpg/b;)LEd/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lpg/v;)LEd/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/datatransport/TransportRegistrar;->lambda$getComponents$0(Lpg/b;)LEd/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic lambda$getComponents$0(Lpg/b;)LEd/i;
    .locals 1

    .line 1
    const-class v0, Landroid/content/Context;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lpg/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p0}, LHd/y;->b(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v0, LFd/a;->f:LFd/a;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LHd/y;->c(LFd/a;)LHd/v;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private static synthetic lambda$getComponents$1(Lpg/b;)LEd/i;
    .locals 1

    .line 1
    const-class v0, Landroid/content/Context;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lpg/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p0}, LHd/y;->b(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v0, LFd/a;->f:LFd/a;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LHd/y;->c(LFd/a;)LHd/v;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private static synthetic lambda$getComponents$2(Lpg/b;)LEd/i;
    .locals 1

    .line 1
    const-class v0, Landroid/content/Context;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lpg/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p0}, LHd/y;->b(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v0, LFd/a;->e:LFd/a;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LHd/y;->c(LFd/a;)LHd/v;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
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
    const-class p0, LEd/i;

    .line 2
    .line 3
    invoke-static {p0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "fire-transport"

    .line 8
    .line 9
    iput-object v1, v0, Lpg/a$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-class v2, Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v0, v3}, Lpg/a$a;->a(Lpg/k;)V

    .line 18
    .line 19
    .line 20
    new-instance v3, LF9/g;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-direct {v3, v4}, LF9/g;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v3, v0, Lpg/a$a;->f:Lpg/d;

    .line 27
    .line 28
    invoke-virtual {v0}, Lpg/a$a;->b()Lpg/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v3, Lpg/u;

    .line 33
    .line 34
    const-class v4, LGg/a;

    .line 35
    .line 36
    invoke-direct {v3, v4, p0}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lpg/a;->b(Lpg/u;)Lpg/a$a;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v3, v4}, Lpg/a$a;->a(Lpg/k;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, LF9/h;

    .line 51
    .line 52
    const/4 v5, 0x1

    .line 53
    invoke-direct {v4, v5}, LF9/h;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iput-object v4, v3, Lpg/a$a;->f:Lpg/d;

    .line 57
    .line 58
    invoke-virtual {v3}, Lpg/a$a;->b()Lpg/a;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    new-instance v4, Lpg/u;

    .line 63
    .line 64
    const-class v5, LGg/b;

    .line 65
    .line 66
    invoke-direct {v4, v5, p0}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v4}, Lpg/a;->b(Lpg/u;)Lpg/a$a;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 78
    .line 79
    .line 80
    new-instance v2, LF9/i;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v2, p0, Lpg/a$a;->f:Lpg/d;

    .line 86
    .line 87
    invoke-virtual {p0}, Lpg/a$a;->b()Lpg/a;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const-string v2, "19.0.0"

    .line 92
    .line 93
    invoke-static {v1, v2}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    filled-new-array {v0, v3, p0, v1}, [Lpg/a;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0
.end method
