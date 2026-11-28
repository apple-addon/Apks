.class public final Lxb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lxb/d$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lwb/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lxb/d$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lwb/b$a$a;->a:Lwb/b$a$a;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v1, Lwb/a$a;

    .line 12
    .line 13
    invoke-direct {v1}, Lxb/d$b;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lwb/j$a;

    .line 17
    .line 18
    invoke-direct {v2}, Lxb/d$b;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lwb/y$a;

    .line 22
    .line 23
    invoke-direct {v3}, Lxb/d$b;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v4, Lwb/o$a;

    .line 27
    .line 28
    invoke-direct {v4}, Lxb/d$b;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v5, Lwb/z$a;

    .line 32
    .line 33
    invoke-direct {v5}, Lxb/d$b;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v6, Lcom/apple/android/music/storeapi/protocolactions/SetCookiesProtocolAction$Factory;

    .line 37
    .line 38
    invoke-direct {v6}, Lxb/d$b;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lwb/i$a;

    .line 42
    .line 43
    invoke-direct {v7}, Lxb/d$b;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v8, Lwb/l$a;

    .line 47
    .line 48
    invoke-direct {v8}, Lxb/d$b;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v9, Lwb/A$a;

    .line 52
    .line 53
    invoke-direct {v9}, Lxb/d$b;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v10, Lwb/k$a;

    .line 57
    .line 58
    invoke-direct {v10}, Lxb/d$b;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v11, Lwb/u$a;

    .line 62
    .line 63
    invoke-direct {v11}, Lxb/d$b;-><init>()V

    .line 64
    .line 65
    .line 66
    const/16 v12, 0xc

    .line 67
    .line 68
    new-array v12, v12, [Lxb/d$b;

    .line 69
    .line 70
    const/4 v13, 0x0

    .line 71
    aput-object v0, v12, v13

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    aput-object v1, v12, v0

    .line 75
    .line 76
    const/4 v0, 0x2

    .line 77
    aput-object v2, v12, v0

    .line 78
    .line 79
    const/4 v0, 0x3

    .line 80
    aput-object v3, v12, v0

    .line 81
    .line 82
    const/4 v0, 0x4

    .line 83
    aput-object v4, v12, v0

    .line 84
    .line 85
    const/4 v0, 0x5

    .line 86
    aput-object v5, v12, v0

    .line 87
    .line 88
    const/4 v0, 0x6

    .line 89
    aput-object v6, v12, v0

    .line 90
    .line 91
    const/4 v0, 0x7

    .line 92
    aput-object v7, v12, v0

    .line 93
    .line 94
    const/16 v0, 0x8

    .line 95
    .line 96
    aput-object v8, v12, v0

    .line 97
    .line 98
    const/16 v0, 0x9

    .line 99
    .line 100
    aput-object v9, v12, v0

    .line 101
    .line 102
    const/16 v0, 0xa

    .line 103
    .line 104
    aput-object v10, v12, v0

    .line 105
    .line 106
    const/16 v0, 0xb

    .line 107
    .line 108
    aput-object v11, v12, v0

    .line 109
    .line 110
    invoke-static {v12}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sput-object v0, Lxb/h;->a:Ljava/util/List;

    .line 115
    .line 116
    return-void
.end method

.method public static a(Ljava/util/List;Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    const-string v0, "actionFactories"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :catch_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lxb/d$b;

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {v1, p1}, Lxb/d$b;->a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Collection;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method
