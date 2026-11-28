.class public Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "Ljava/util/concurrent/ExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "Ljava/util/concurrent/ExecutorService;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "Ljava/util/concurrent/ExecutorService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Lah/c$a;->CRASHLYTICS:Lah/c$a;

    .line 2
    .line 3
    sget-object v1, Lah/a;->a:Lah/a;

    .line 4
    .line 5
    const-string v1, "subscriberName"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lah/c$a;->PERFORMANCE:Lah/c$a;

    .line 11
    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    sget-object v1, Lah/a;->b:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v2, Lah/a$a;

    .line 27
    .line 28
    new-instance v3, LZj/c;

    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    invoke-direct {v3, v4}, LZj/c;-><init>(Z)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v2, v3}, Lah/a$a;-><init>(LZj/c;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string v1, "Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support."

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lpg/u;

    .line 5
    .line 6
    const-class v1, Log/a;

    .line 7
    .line 8
    const-class v2, Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->a:Lpg/u;

    .line 14
    .line 15
    new-instance v0, Lpg/u;

    .line 16
    .line 17
    const-class v1, Log/b;

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->b:Lpg/u;

    .line 23
    .line 24
    new-instance v0, Lpg/u;

    .line 25
    .line 26
    const-class v1, Log/c;

    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->c:Lpg/u;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final getComponents()Ljava/util/List;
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
    const-class v0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 2
    .line 3
    invoke-static {v0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "fire-cls"

    .line 8
    .line 9
    iput-object v1, v0, Lpg/a$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-class v2, Lkg/f;

    .line 12
    .line 13
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 18
    .line 19
    .line 20
    const-class v2, LQg/g;

    .line 21
    .line 22
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->a:Lpg/u;

    .line 30
    .line 31
    new-instance v3, Lpg/k;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-direct {v3, v2, v4, v5}, Lpg/k;-><init>(Lpg/u;II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v3}, Lpg/a$a;->a(Lpg/k;)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->b:Lpg/u;

    .line 42
    .line 43
    new-instance v3, Lpg/k;

    .line 44
    .line 45
    invoke-direct {v3, v2, v4, v5}, Lpg/k;-><init>(Lpg/u;II)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Lpg/a$a;->a(Lpg/k;)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lcom/google/firebase/crashlytics/CrashlyticsRegistrar;->c:Lpg/u;

    .line 52
    .line 53
    new-instance v3, Lpg/k;

    .line 54
    .line 55
    invoke-direct {v3, v2, v4, v5}, Lpg/k;-><init>(Lpg/u;II)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v3}, Lpg/a$a;->a(Lpg/k;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, Lpg/k;

    .line 62
    .line 63
    const-class v3, Lsg/a;

    .line 64
    .line 65
    const/4 v4, 0x2

    .line 66
    invoke-direct {v2, v5, v4, v3}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lpg/k;

    .line 73
    .line 74
    const-class v3, Lmg/a;

    .line 75
    .line 76
    invoke-direct {v2, v5, v4, v3}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 80
    .line 81
    .line 82
    new-instance v2, Lpg/k;

    .line 83
    .line 84
    const-class v3, LYg/a;

    .line 85
    .line 86
    invoke-direct {v2, v5, v4, v3}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 90
    .line 91
    .line 92
    new-instance v2, LG8/s;

    .line 93
    .line 94
    const/4 v3, 0x5

    .line 95
    invoke-direct {v2, p0, v3}, LG8/s;-><init>(Ljava/lang/Object;I)V

    .line 96
    .line 97
    .line 98
    iput-object v2, v0, Lpg/a$a;->f:Lpg/d;

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Lpg/a$a;->c(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Lpg/a$a;->b()Lpg/a;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    const-string v0, "19.4.1"

    .line 108
    .line 109
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    filled-new-array {p0, v0}, [Lpg/a;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method
