.class public final Lcom/apple/android/music/utils/W;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LPj/c;

.field public static final b:LQj/c;

.field public static final c:LUj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LPj/a;->DROP_OLDEST:LPj/a;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x5

    .line 5
    invoke-static {v2, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/utils/W;->b:LQj/c;

    .line 16
    .line 17
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 22
    .line 23
    sget-object v1, LUj/q;->a:LOj/e;

    .line 24
    .line 25
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lcom/apple/android/music/utils/W;->c:LUj/d;

    .line 38
    .line 39
    return-void
.end method

.method public static a(Lcom/apple/android/music/utils/V;)V
    .locals 3

    .line 1
    const-string v0, "dialogEvent"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/apple/android/music/utils/O;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    instance-of v0, p0, Lcom/apple/android/music/utils/M;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    instance-of v0, p0, Lcom/apple/android/music/utils/Q;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    instance-of v0, p0, Lcom/apple/android/music/utils/T;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    :cond_0
    new-instance v0, LP9/a;

    .line 24
    .line 25
    sget-object v2, Lcom/apple/android/music/viewmodel/e;->MODAL_DISMISSED:Lcom/apple/android/music/viewmodel/e;

    .line 26
    .line 27
    invoke-direct {v0, v2, v1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    new-instance v0, Lcom/apple/android/music/utils/W$a;

    .line 34
    .line 35
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/utils/W$a;-><init>(Lcom/apple/android/music/utils/V;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x3

    .line 39
    sget-object v2, Lcom/apple/android/music/utils/W;->c:LUj/d;

    .line 40
    .line 41
    invoke-static {v2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    return-void
.end method
