.class public final Lcom/apple/android/music/utils/r0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/r0$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/r0;

.field public static final b:Ljava/lang/String;

.field public static final c:LUj/d;

.field public static final d:J

.field public static volatile e:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/r0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/utils/r0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/r0;->a:Lcom/apple/android/music/utils/r0;

    .line 7
    .line 8
    const-class v0, Lcom/apple/android/music/utils/r0;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/utils/r0;->b:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/music/utils/r0$a;->Stopped:Lcom/apple/android/music/utils/r0$a;

    .line 17
    .line 18
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/utils/r0$c;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 23
    .line 24
    .line 25
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v0, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/android/music/utils/r0;->c:LUj/d;

    .line 46
    .line 47
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    const/high16 v2, 0x100000

    .line 56
    .line 57
    int-to-long v2, v2

    .line 58
    div-long/2addr v0, v2

    .line 59
    sput-wide v0, Lcom/apple/android/music/utils/r0;->d:J

    .line 60
    .line 61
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

.method public static final a(Ljava/lang/String;)Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/r0;->c:LUj/d;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/utils/r0$b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/utils/r0$b;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    new-instance p0, Landroid/util/Pair;

    .line 14
    .line 15
    sget-wide v0, Lcom/apple/android/music/utils/r0;->e:J

    .line 16
    .line 17
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-wide v1, Lcom/apple/android/music/utils/r0;->d:J

    .line 22
    .line 23
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p0, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method
