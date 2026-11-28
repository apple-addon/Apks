.class public final Lcom/apple/android/music/navigation/deeplink/E;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/navigation/deeplink/E$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/navigation/deeplink/E;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/E;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/navigation/deeplink/E;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/E;->a:Lcom/apple/android/music/navigation/deeplink/E;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/navigation/deeplink/E;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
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


# virtual methods
.method public final a(Ljava/lang/String;Landroidx/fragment/app/t;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/navigation/deeplink/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/navigation/deeplink/G;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/navigation/deeplink/G;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/navigation/deeplink/G;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/G;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/navigation/deeplink/G;-><init>(Lcom/apple/android/music/navigation/deeplink/E;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/navigation/deeplink/G;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/navigation/deeplink/G;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :try_start_1
    new-instance p0, Lcom/apple/android/music/navigation/deeplink/H;

    .line 53
    .line 54
    invoke-direct {p0, p1, p2, v3}, Lcom/apple/android/music/navigation/deeplink/H;-><init>(Ljava/lang/String;Landroidx/fragment/app/t;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    iput v2, v0, Lcom/apple/android/music/navigation/deeplink/G;->c:I

    .line 58
    .line 59
    const-wide/16 p1, 0x7530

    .line 60
    .line 61
    invoke-static {p1, p2, p0, v0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, p3, :cond_3

    .line 66
    .line 67
    return-object p3

    .line 68
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/navigation/deeplink/E$a;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 69
    .line 70
    return-object p0

    .line 71
    :catch_0
    move-exception p0

    .line 72
    throw p0

    .line 73
    :catch_1
    return-object v3
.end method
