.class public final Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J=\u0010\u0008\u001a0\u0012,\u0012*\u0012\u000e\u0008\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\u0008\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;",
        "Lcom/google/firebase/components/ComponentRegistrar;",
        "<init>",
        "()V",
        "",
        "Lpg/a;",
        "",
        "kotlin.jvm.PlatformType",
        "getComponents",
        "()Ljava/util/List;",
        "Companion",
        "a",
        "com.google.firebase-firebase-sessions"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;

.field private static final LIBRARY_NAME:Ljava/lang/String; = "fire-sessions"

.field private static final backgroundDispatcher:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "LNj/C;",
            ">;"
        }
    .end annotation
.end field

.field private static final blockingDispatcher:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "LNj/C;",
            ">;"
        }
    .end annotation
.end field

.field private static final firebaseApp:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "Lkg/f;",
            ">;"
        }
    .end annotation
.end field

.field private static final firebaseInstallationsApi:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "LQg/g;",
            ">;"
        }
    .end annotation
.end field

.field private static final sessionLifecycleServiceBinder:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "LZg/I;",
            ">;"
        }
    .end annotation
.end field

.field private static final sessionsSettings:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "Lbh/f;",
            ">;"
        }
    .end annotation
.end field

.field private static final transportFactory:Lpg/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lpg/u<",
            "LEd/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->Companion:Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;

    .line 7
    .line 8
    const-class v0, Lkg/f;

    .line 9
    .line 10
    invoke-static {v0}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 15
    .line 16
    const-class v0, LQg/g;

    .line 17
    .line 18
    invoke-static {v0}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lpg/u;

    .line 23
    .line 24
    new-instance v0, Lpg/u;

    .line 25
    .line 26
    const-class v1, Log/a;

    .line 27
    .line 28
    const-class v2, LNj/C;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 34
    .line 35
    new-instance v0, Lpg/u;

    .line 36
    .line 37
    const-class v1, Log/b;

    .line 38
    .line 39
    invoke-direct {v0, v1, v2}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lpg/u;

    .line 43
    .line 44
    const-class v0, LEd/i;

    .line 45
    .line 46
    invoke-static {v0}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lpg/u;

    .line 51
    .line 52
    const-class v0, Lbh/f;

    .line 53
    .line 54
    invoke-static {v0}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lpg/u;

    .line 59
    .line 60
    const-class v0, LZg/I;

    .line 61
    .line 62
    invoke-static {v0}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lpg/u;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lpg/v;)LZg/t;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$4(Lpg/b;)LZg/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lpg/v;)LZg/I;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$5(Lpg/b;)LZg/I;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lpg/v;)Lbh/f;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$3(Lpg/b;)Lbh/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lpg/v;)LZg/y;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$2(Lpg/b;)LZg/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lpg/v;)LZg/C;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$1(Lpg/b;)LZg/C;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lpg/v;)LZg/l;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$0(Lpg/b;)LZg/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getComponents$lambda$0(Lpg/b;)LZg/l;
    .locals 5

    .line 1
    new-instance v0, LZg/l;

    .line 2
    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v1, Lkg/f;

    .line 15
    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lpg/u;

    .line 17
    .line 18
    invoke-interface {p0, v2}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[sessionsSettings]"

    .line 23
    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v2, Lbh/f;

    .line 28
    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 30
    .line 31
    invoke-interface {p0, v3}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[backgroundDispatcher]"

    .line 36
    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v3, Lei/e;

    .line 41
    .line 42
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lpg/u;

    .line 43
    .line 44
    invoke-interface {p0, v4}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v4, "container[sessionLifecycleServiceBinder]"

    .line 49
    .line 50
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p0, LZg/I;

    .line 54
    .line 55
    invoke-direct {v0, v1, v2, v3, p0}, LZg/l;-><init>(Lkg/f;Lbh/f;Lei/e;LZg/I;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method private static final getComponents$lambda$1(Lpg/b;)LZg/C;
    .locals 1

    .line 1
    new-instance p0, LZg/C;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, LZg/C;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method private static final getComponents$lambda$2(Lpg/b;)LZg/y;
    .locals 7

    .line 1
    new-instance v0, LZg/z;

    .line 2
    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v1, Lkg/f;

    .line 15
    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lpg/u;

    .line 17
    .line 18
    invoke-interface {p0, v2}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[firebaseInstallationsApi]"

    .line 23
    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v2, LQg/g;

    .line 28
    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lpg/u;

    .line 30
    .line 31
    invoke-interface {p0, v3}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[sessionsSettings]"

    .line 36
    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v3, Lbh/f;

    .line 41
    .line 42
    new-instance v4, LJ4/n2;

    .line 43
    .line 44
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lpg/u;

    .line 45
    .line 46
    invoke-interface {p0, v5}, Lpg/b;->d(Lpg/u;)LPg/b;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const-string v6, "container.getProvider(transportFactory)"

    .line 51
    .line 52
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {v4, v5}, LJ4/n2;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 59
    .line 60
    invoke-interface {p0, v5}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string v5, "container[backgroundDispatcher]"

    .line 65
    .line 66
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    move-object v5, p0

    .line 70
    check-cast v5, Lei/e;

    .line 71
    .line 72
    invoke-direct/range {v0 .. v5}, LZg/z;-><init>(Lkg/f;LQg/g;Lbh/f;LJ4/n2;Lei/e;)V

    .line 73
    .line 74
    .line 75
    return-object v0
.end method

.method private static final getComponents$lambda$3(Lpg/b;)Lbh/f;
    .locals 5

    .line 1
    new-instance v0, Lbh/f;

    .line 2
    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v1, Lkg/f;

    .line 15
    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lpg/u;

    .line 17
    .line 18
    invoke-interface {p0, v2}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[blockingDispatcher]"

    .line 23
    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v2, Lei/e;

    .line 28
    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 30
    .line 31
    invoke-interface {p0, v3}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[backgroundDispatcher]"

    .line 36
    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v3, Lei/e;

    .line 41
    .line 42
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lpg/u;

    .line 43
    .line 44
    invoke-interface {p0, v4}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    const-string v4, "container[firebaseInstallationsApi]"

    .line 49
    .line 50
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p0, LQg/g;

    .line 54
    .line 55
    invoke-direct {v0, v1, v2, v3, p0}, Lbh/f;-><init>(Lkg/f;Lei/e;Lei/e;LQg/g;)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method private static final getComponents$lambda$4(Lpg/b;)LZg/t;
    .locals 3

    .line 1
    new-instance v0, LZg/u;

    .line 2
    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lkg/f;

    .line 10
    .line 11
    invoke-virtual {v1}, Lkg/f;->a()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v1, Lkg/f;->a:Landroid/content/Context;

    .line 15
    .line 16
    const-string v2, "container[firebaseApp].applicationContext"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 22
    .line 23
    invoke-interface {p0, v2}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v2, "container[backgroundDispatcher]"

    .line 28
    .line 29
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, Lei/e;

    .line 33
    .line 34
    invoke-direct {v0, v1, p0}, LZg/u;-><init>(Landroid/content/Context;Lei/e;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method private static final getComponents$lambda$5(Lpg/b;)LZg/I;
    .locals 2

    .line 1
    new-instance v0, LZg/J;

    .line 2
    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lpg/b;->e(Lpg/u;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "container[firebaseApp]"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast p0, Lkg/f;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LZg/J;-><init>(Lkg/f;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lpg/a<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-class p0, LZg/l;

    .line 2
    .line 3
    invoke-static {p0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "fire-sessions"

    .line 8
    .line 9
    iput-object v0, p0, Lpg/a$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lpg/u;

    .line 12
    .line 13
    invoke-static {v1}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lpg/u;

    .line 21
    .line 22
    invoke-static {v2}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0, v3}, Lpg/a$a;->a(Lpg/k;)V

    .line 27
    .line 28
    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lpg/u;

    .line 30
    .line 31
    invoke-static {v3}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {p0, v4}, Lpg/a$a;->a(Lpg/k;)V

    .line 36
    .line 37
    .line 38
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lpg/u;

    .line 39
    .line 40
    invoke-static {v4}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {p0, v4}, Lpg/a$a;->a(Lpg/k;)V

    .line 45
    .line 46
    .line 47
    new-instance v4, LF9/b;

    .line 48
    .line 49
    const/4 v5, 0x6

    .line 50
    invoke-direct {v4, v5}, LF9/b;-><init>(I)V

    .line 51
    .line 52
    .line 53
    iput-object v4, p0, Lpg/a$a;->f:Lpg/d;

    .line 54
    .line 55
    const/4 v4, 0x2

    .line 56
    invoke-virtual {p0, v4}, Lpg/a$a;->c(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lpg/a$a;->b()Lpg/a;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const-class p0, LZg/C;

    .line 64
    .line 65
    invoke-static {p0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string v4, "session-generator"

    .line 70
    .line 71
    iput-object v4, p0, Lpg/a$a;->a:Ljava/lang/String;

    .line 72
    .line 73
    new-instance v4, LF9/c;

    .line 74
    .line 75
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, Lpg/a$a;->f:Lpg/d;

    .line 79
    .line 80
    invoke-virtual {p0}, Lpg/a$a;->b()Lpg/a;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const-class p0, LZg/y;

    .line 85
    .line 86
    invoke-static {p0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const-string v4, "session-publisher"

    .line 91
    .line 92
    iput-object v4, p0, Lpg/a$a;->a:Ljava/lang/String;

    .line 93
    .line 94
    new-instance v4, Lpg/k;

    .line 95
    .line 96
    const/4 v7, 0x1

    .line 97
    const/4 v8, 0x0

    .line 98
    invoke-direct {v4, v1, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v4}, Lpg/a$a;->a(Lpg/k;)V

    .line 102
    .line 103
    .line 104
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lpg/u;

    .line 105
    .line 106
    invoke-static {v4}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-virtual {p0, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 111
    .line 112
    .line 113
    new-instance v9, Lpg/k;

    .line 114
    .line 115
    invoke-direct {v9, v2, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 119
    .line 120
    .line 121
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lpg/u;

    .line 122
    .line 123
    new-instance v9, Lpg/k;

    .line 124
    .line 125
    invoke-direct {v9, v2, v7, v7}, Lpg/k;-><init>(Lpg/u;II)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 129
    .line 130
    .line 131
    new-instance v2, Lpg/k;

    .line 132
    .line 133
    invoke-direct {v2, v3, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 137
    .line 138
    .line 139
    new-instance v2, LF9/d;

    .line 140
    .line 141
    const/4 v9, 0x5

    .line 142
    invoke-direct {v2, v9}, LF9/d;-><init>(I)V

    .line 143
    .line 144
    .line 145
    iput-object v2, p0, Lpg/a$a;->f:Lpg/d;

    .line 146
    .line 147
    invoke-virtual {p0}, Lpg/a$a;->b()Lpg/a;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-class v2, Lbh/f;

    .line 152
    .line 153
    invoke-static {v2}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    const-string v9, "sessions-settings"

    .line 158
    .line 159
    iput-object v9, v2, Lpg/a$a;->a:Ljava/lang/String;

    .line 160
    .line 161
    new-instance v9, Lpg/k;

    .line 162
    .line 163
    invoke-direct {v9, v1, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 167
    .line 168
    .line 169
    sget-object v9, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lpg/u;

    .line 170
    .line 171
    invoke-static {v9}, Lpg/k;->b(Lpg/u;)Lpg/k;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    invoke-virtual {v2, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 176
    .line 177
    .line 178
    new-instance v9, Lpg/k;

    .line 179
    .line 180
    invoke-direct {v9, v3, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 184
    .line 185
    .line 186
    new-instance v9, Lpg/k;

    .line 187
    .line 188
    invoke-direct {v9, v4, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 192
    .line 193
    .line 194
    new-instance v4, LF9/e;

    .line 195
    .line 196
    const/4 v9, 0x2

    .line 197
    invoke-direct {v4, v9}, LF9/e;-><init>(I)V

    .line 198
    .line 199
    .line 200
    iput-object v4, v2, Lpg/a$a;->f:Lpg/d;

    .line 201
    .line 202
    invoke-virtual {v2}, Lpg/a$a;->b()Lpg/a;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const-class v4, LZg/t;

    .line 207
    .line 208
    invoke-static {v4}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    const-string v9, "sessions-datastore"

    .line 213
    .line 214
    iput-object v9, v4, Lpg/a$a;->a:Ljava/lang/String;

    .line 215
    .line 216
    new-instance v9, Lpg/k;

    .line 217
    .line 218
    invoke-direct {v9, v1, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v4, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 222
    .line 223
    .line 224
    new-instance v9, Lpg/k;

    .line 225
    .line 226
    invoke-direct {v9, v3, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v9}, Lpg/a$a;->a(Lpg/k;)V

    .line 230
    .line 231
    .line 232
    new-instance v3, LF9/f;

    .line 233
    .line 234
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 235
    .line 236
    .line 237
    iput-object v3, v4, Lpg/a$a;->f:Lpg/d;

    .line 238
    .line 239
    invoke-virtual {v4}, Lpg/a$a;->b()Lpg/a;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    const-class v3, LZg/I;

    .line 244
    .line 245
    invoke-static {v3}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    const-string v4, "sessions-service-binder"

    .line 250
    .line 251
    iput-object v4, v3, Lpg/a$a;->a:Ljava/lang/String;

    .line 252
    .line 253
    new-instance v4, Lpg/k;

    .line 254
    .line 255
    invoke-direct {v4, v1, v7, v8}, Lpg/k;-><init>(Lpg/u;II)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3, v4}, Lpg/a$a;->a(Lpg/k;)V

    .line 259
    .line 260
    .line 261
    new-instance v1, LF9/g;

    .line 262
    .line 263
    const/4 v4, 0x7

    .line 264
    invoke-direct {v1, v4}, LF9/g;-><init>(I)V

    .line 265
    .line 266
    .line 267
    iput-object v1, v3, Lpg/a$a;->f:Lpg/d;

    .line 268
    .line 269
    invoke-virtual {v3}, Lpg/a$a;->b()Lpg/a;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    const-string v1, "2.0.9"

    .line 274
    .line 275
    invoke-static {v0, v1}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    move-object v7, p0

    .line 280
    move-object v8, v2

    .line 281
    filled-new-array/range {v5 .. v11}, [Lpg/a;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    return-object p0
.end method
