.class public final LTa/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTa/s$a;
    }
.end annotation


# static fields
.field public static final a:LTa/s;

.field public static final b:Ljava/lang/String;

.field public static final c:LQj/y0;

.field public static final d:LQj/l0;

.field public static final e:Ljava/util/concurrent/ConcurrentLinkedQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedQueue<",
            "Lkotlin/Pair<",
            "LTa/g;",
            "LNj/r0;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final f:LZj/c;

.field public static final g:LQj/y0;

.field public static final h:LQj/l0;

.field public static i:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

.field public static j:LNj/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LTa/s;

    .line 2
    .line 3
    invoke-direct {v0}, LTa/s;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LTa/s;->a:LTa/s;

    .line 7
    .line 8
    const-class v0, LTa/s;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LTa/s;->b:Ljava/lang/String;

    .line 15
    .line 16
    new-instance v0, LTa/a;

    .line 17
    .line 18
    sget-object v1, LTa/g;->NONE:LTa/g;

    .line 19
    .line 20
    sget-object v2, LTa/c;->RUNNING:LTa/c;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LTa/s;->c:LQj/y0;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LTa/s;->d:LQj/l0;

    .line 36
    .line 37
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, LTa/s;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 43
    .line 44
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, LTa/s;->f:LZj/c;

    .line 49
    .line 50
    new-instance v0, LTa/a;

    .line 51
    .line 52
    sget-object v1, LTa/e;->TRACK:LTa/e;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, LTa/s;->g:LQj/y0;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, LTa/s;->h:LQj/l0;

    .line 68
    .line 69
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

.method public static final a(LTa/s;JLgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p3, LTa/y;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p3

    .line 9
    check-cast v0, LTa/y;

    .line 10
    .line 11
    iget v1, v0, LTa/y;->d:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LTa/y;->d:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LTa/y;

    .line 24
    .line 25
    invoke-direct {v0, p0, p3}, LTa/y;-><init>(LTa/s;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p3, v0, LTa/y;->b:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LTa/y;->d:I

    .line 33
    .line 34
    sget-object v3, LTa/s;->b:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, LTa/y;->a:LTa/s;

    .line 42
    .line 43
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object p3, LTa/d;->IMMEDIATE:LTa/d;

    .line 59
    .line 60
    invoke-static {p3}, LTa/s;->j(LTa/d;)V

    .line 61
    .line 62
    .line 63
    const-string p3, "pauseBgDuringNavigation() - PAUSED background animation"

    .line 64
    .line 65
    invoke-static {v3, p3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iput-object p0, v0, LTa/y;->a:LTa/s;

    .line 69
    .line 70
    iput v4, v0, LTa/y;->d:I

    .line 71
    .line 72
    invoke-static {p1, p2, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    sget-object p1, LTa/s;->h:LQj/l0;

    .line 80
    .line 81
    iget-object p1, p1, LQj/l0;->a:LQj/j0;

    .line 82
    .line 83
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, LTa/a;

    .line 88
    .line 89
    iget-object p1, p1, LTa/a;->a:Ljava/lang/Enum;

    .line 90
    .line 91
    check-cast p1, LTa/e;

    .line 92
    .line 93
    sget-object p2, LTa/c;->RUNNING:LTa/c;

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {p1, p2}, LTa/s;->h(LTa/e;LTa/c;)V

    .line 99
    .line 100
    .line 101
    const-string p0, "pauseBgDuringNavigation() - RESUMED background animation"

    .line 102
    .line 103
    invoke-static {v3, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method

.method public static g(LNj/G;J)V
    .locals 2

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LTa/s$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p2, v1}, LTa/s$b;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static h(LTa/e;LTa/c;)V
    .locals 2

    .line 1
    sget-object v0, LTa/s;->g:LQj/y0;

    .line 2
    .line 3
    new-instance v1, LTa/a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    invoke-virtual {v0, p0, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    sget-object p0, LTa/s;->h:LQj/l0;

    .line 16
    .line 17
    iget-object p1, p0, LQj/l0;->a:LQj/j0;

    .line 18
    .line 19
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, LTa/a;

    .line 24
    .line 25
    iget-object p1, p1, LTa/a;->a:Ljava/lang/Enum;

    .line 26
    .line 27
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 28
    .line 29
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, LTa/a;

    .line 34
    .line 35
    iget-object p0, p0, LTa/a;->b:LTa/c;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v1, "startBgAnimation() - state: "

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, ", status: "

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    sget-object p1, LTa/s;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static i(LTa/g;LTa/c;)V
    .locals 2

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "status"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LTa/s;->c:LQj/y0;

    .line 12
    .line 13
    new-instance v1, LTa/a;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    invoke-virtual {v0, p0, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    sget-object p0, LTa/s;->d:LQj/l0;

    .line 26
    .line 27
    iget-object p1, p0, LQj/l0;->a:LQj/j0;

    .line 28
    .line 29
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LTa/a;

    .line 34
    .line 35
    iget-object p1, p1, LTa/a;->a:Ljava/lang/Enum;

    .line 36
    .line 37
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 38
    .line 39
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, LTa/a;

    .line 44
    .line 45
    iget-object p0, p0, LTa/a;->b:LTa/c;

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v1, "startBubbleAnimation() - state: "

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p1, ", status: "

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    sget-object p1, LTa/s;->b:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public static j(LTa/d;)V
    .locals 4

    .line 1
    sget-object v0, LTa/s;->g:LQj/y0;

    .line 2
    .line 3
    new-instance v1, LTa/a;

    .line 4
    .line 5
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, LTa/a;

    .line 10
    .line 11
    iget-object v2, v2, LTa/a;->a:Ljava/lang/Enum;

    .line 12
    .line 13
    sget-object v3, LTa/c;->STOPPED:LTa/c;

    .line 14
    .line 15
    invoke-direct {v1, v2, v3}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-virtual {v0, v2, v1}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    sget-object v0, LTa/s;->h:LQj/l0;

    .line 26
    .line 27
    iget-object v1, v0, LQj/l0;->a:LQj/j0;

    .line 28
    .line 29
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, LTa/a;

    .line 34
    .line 35
    iget-object v1, v1, LTa/a;->a:Ljava/lang/Enum;

    .line 36
    .line 37
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 38
    .line 39
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LTa/a;

    .line 44
    .line 45
    iget-object v0, v0, LTa/a;->b:LTa/c;

    .line 46
    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v3, "stopBgAnimation() - mode: "

    .line 50
    .line 51
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, ", state: "

    .line 58
    .line 59
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p0, ", status: "

    .line 66
    .line 67
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    sget-object v0, LTa/s;->b:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v0, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static k(LTa/s;LTa/e;LTa/c;)V
    .locals 3

    .line 1
    sget-object v0, LTa/d;->IMMEDIATE:LTa/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, LTa/s;->h:LQj/l0;

    .line 7
    .line 8
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 9
    .line 10
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, LTa/a;

    .line 15
    .line 16
    iget-object p0, p0, LTa/a;->a:Ljava/lang/Enum;

    .line 17
    .line 18
    check-cast p0, LTa/e;

    .line 19
    .line 20
    invoke-static {v0}, LTa/s;->j(LTa/d;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, p2}, LTa/s;->h(LTa/e;LTa/c;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "transitionBgState() - from: "

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, " to: "

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p0, ", status: "

    .line 45
    .line 46
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p0, ", mode: "

    .line 53
    .line 54
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    sget-object p1, LTa/s;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final b(LTa/g;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, LTa/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LTa/t;

    .line 7
    .line 8
    iget v1, v0, LTa/t;->f:I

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
    iput v1, v0, LTa/t;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/t;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LTa/t;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LTa/t;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LTa/t;->f:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, LTa/t;->c:LZj/c;

    .line 37
    .line 38
    iget-object p2, v0, LTa/t;->b:Ljava/util/List;

    .line 39
    .line 40
    check-cast p2, Ljava/util/List;

    .line 41
    .line 42
    iget-object p3, v0, LTa/t;->a:LTa/g;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, v0, LTa/t;->a:LTa/g;

    .line 60
    .line 61
    move-object p0, p2

    .line 62
    check-cast p0, Ljava/util/List;

    .line 63
    .line 64
    iput-object p0, v0, LTa/t;->b:Ljava/util/List;

    .line 65
    .line 66
    sget-object p0, LTa/s;->f:LZj/c;

    .line 67
    .line 68
    iput-object p0, v0, LTa/t;->c:LZj/c;

    .line 69
    .line 70
    iput v2, v0, LTa/t;->f:I

    .line 71
    .line 72
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-ne v0, p3, :cond_3

    .line 77
    .line 78
    return-object p3

    .line 79
    :cond_3
    move-object p3, p1

    .line 80
    move-object p1, p0

    .line 81
    :goto_1
    const/4 p0, 0x0

    .line 82
    :try_start_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, LNj/r0;

    .line 97
    .line 98
    sget-object v1, LTa/s;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 99
    .line 100
    new-instance v2, Lkotlin/Pair;

    .line 101
    .line 102
    invoke-direct {v2, p3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :catchall_0
    move-exception p2

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :goto_3
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    throw p2
.end method

.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LTa/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LTa/u;

    .line 7
    .line 8
    iget v1, v0, LTa/u;->d:I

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
    iput v1, v0, LTa/u;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/u;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LTa/u;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LTa/u;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LTa/u;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, LTa/u;->a:LZj/c;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, LTa/s;->f:LZj/c;

    .line 54
    .line 55
    iput-object p0, v0, LTa/u;->a:LZj/c;

    .line 56
    .line 57
    iput v2, v0, LTa/u;->d:I

    .line 58
    .line 59
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-ne v0, p1, :cond_3

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_3
    move-object p1, p0

    .line 67
    :goto_1
    const/4 p0, 0x0

    .line 68
    :try_start_0
    sget-object v0, LTa/s;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 69
    .line 70
    new-instance v1, LI/U0;

    .line 71
    .line 72
    const/4 v2, 0x1

    .line 73
    invoke-direct {v1, v2}, LI/U0;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0, v1}, Lbi/s;->J(Ljava/lang/Iterable;Loi/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    throw v0
.end method

.method public final d(LCk/h0;Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LTa/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LTa/v;

    .line 7
    .line 8
    iget v1, v0, LTa/v;->d:I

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
    iput v1, v0, LTa/v;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/v;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LTa/v;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LTa/v;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LTa/v;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, LTa/v;->a:LTa/s;

    .line 52
    .line 53
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p2, LTa/g;->CANCEL:LTa/g;

    .line 61
    .line 62
    new-instance v2, LNj/s;

    .line 63
    .line 64
    invoke-direct {v2}, LNj/s;-><init>()V

    .line 65
    .line 66
    .line 67
    sput-object v2, LTa/s;->j:LNj/s;

    .line 68
    .line 69
    sget-object v2, LTa/c;->RUNNING:LTa/c;

    .line 70
    .line 71
    invoke-static {p2, v2}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, LCk/h0;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_6

    .line 85
    .line 86
    sget-object p1, LTa/s;->j:LNj/s;

    .line 87
    .line 88
    iput-object p0, v0, LTa/v;->a:LTa/s;

    .line 89
    .line 90
    iput v4, v0, LTa/v;->d:I

    .line 91
    .line 92
    const-wide/16 v4, 0x92e

    .line 93
    .line 94
    invoke-virtual {p0, v4, v5, p1, v0}, LTa/s;->n(JLNj/s;Lgi/c;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v1, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    sget-object p1, LTa/g;->CANCEL:LTa/g;

    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    iput-object p2, v0, LTa/v;->a:LTa/s;

    .line 105
    .line 106
    iput v3, v0, LTa/v;->d:I

    .line 107
    .line 108
    invoke-virtual {p0, p1, v0}, LTa/s;->o(LTa/g;Lgi/c;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v1, :cond_5

    .line 113
    .line 114
    :goto_2
    return-object v1

    .line 115
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_6
    sget-object p0, LTa/s;->b:Ljava/lang/String;

    .line 119
    .line 120
    const-string p1, "Skipping cancel animation wait (fallback shader)"

    .line 121
    .line 122
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method

.method public final e(LSb/w1;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, LTa/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LTa/w;

    .line 7
    .line 8
    iget v1, v0, LTa/w;->d:I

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
    iput v1, v0, LTa/w;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/w;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LTa/w;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LTa/w;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LTa/w;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LTa/w;->a:LTa/s;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p2, LTa/s;->d:LQj/l0;

    .line 54
    .line 55
    iget-object p2, p2, LQj/l0;->a:LQj/j0;

    .line 56
    .line 57
    invoke-interface {p2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, LTa/a;

    .line 62
    .line 63
    iget-object p2, p2, LTa/a;->a:Ljava/lang/Enum;

    .line 64
    .line 65
    check-cast p2, LTa/g;

    .line 66
    .line 67
    sget-object v2, LTa/g;->WAIT:LTa/g;

    .line 68
    .line 69
    if-eq p2, v2, :cond_3

    .line 70
    .line 71
    sget-object v2, LTa/g;->ENTRY:LTa/g;

    .line 72
    .line 73
    if-ne p2, v2, :cond_4

    .line 74
    .line 75
    :cond_3
    sget-object p2, LTa/g;->EXIT:LTa/g;

    .line 76
    .line 77
    sget-object v2, LTa/c;->RUNNING:LTa/c;

    .line 78
    .line 79
    invoke-static {p2, v2}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 80
    .line 81
    .line 82
    sget-object p2, LTa/s;->b:Ljava/lang/String;

    .line 83
    .line 84
    const-string v2, "Exit animation started for GENERATED_TRACKS_LOADED (non-blocking)"

    .line 85
    .line 86
    invoke-static {p2, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-virtual {p1}, LSb/w1;->invoke()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_5

    .line 100
    .line 101
    iput-object p0, v0, LTa/w;->a:LTa/s;

    .line 102
    .line 103
    iput v3, v0, LTa/w;->d:I

    .line 104
    .line 105
    const-wide/16 p1, 0x1194

    .line 106
    .line 107
    invoke-static {p1, p2, v0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v1, :cond_5

    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_5
    :goto_1
    sget-object p1, LTa/e;->TRACK:LTa/e;

    .line 115
    .line 116
    sget-object p2, LTa/c;->RUNNING:LTa/c;

    .line 117
    .line 118
    invoke-static {p0, p1, p2}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method

.method public final f(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LTa/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LTa/x;

    .line 7
    .line 8
    iget v1, v0, LTa/x;->d:I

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
    iput v1, v0, LTa/x;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/x;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LTa/x;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LTa/x;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LTa/x;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LTa/x;->a:LTa/s;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, LTa/s;->d:LQj/l0;

    .line 54
    .line 55
    iget-object p1, p1, LQj/l0;->a:LQj/j0;

    .line 56
    .line 57
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, LTa/a;

    .line 62
    .line 63
    iget-object p1, p1, LTa/a;->a:Ljava/lang/Enum;

    .line 64
    .line 65
    check-cast p1, LTa/g;

    .line 66
    .line 67
    sget-object v2, LTa/g;->EXIT:LTa/g;

    .line 68
    .line 69
    sget-object v4, LTa/s;->b:Ljava/lang/String;

    .line 70
    .line 71
    if-ne p1, v2, :cond_3

    .line 72
    .line 73
    const-string p0, "handleLoadedTransition() - exit animation in progress, skipping"

    .line 74
    .line 75
    invoke-static {v4, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_3
    sget-object p1, LTa/s;->i:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 82
    .line 83
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 84
    .line 85
    if-ne p1, v2, :cond_4

    .line 86
    .line 87
    sget-object p1, LTa/g;->REFINEMENT:LTa/g;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    sget-object p1, LTa/g;->NONE:LTa/g;

    .line 91
    .line 92
    :goto_1
    sget-object v2, LTa/s;->i:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 93
    .line 94
    new-instance v5, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v6, "handleLoadedTransition() - previous: "

    .line 97
    .line 98
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v2, ", target bubble: "

    .line 105
    .line 106
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-static {v4, v2}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sget-object v2, LTa/d;->FINISH_CURRENT:LTa/d;

    .line 120
    .line 121
    iput-object p0, v0, LTa/x;->a:LTa/s;

    .line 122
    .line 123
    iput v3, v0, LTa/x;->d:I

    .line 124
    .line 125
    invoke-virtual {p0, p1, v2, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-ne p1, v1, :cond_5

    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_5
    :goto_2
    sget-object p1, LTa/e;->TRACK:LTa/e;

    .line 133
    .line 134
    sget-object v0, LTa/c;->RUNNING:LTa/c;

    .line 135
    .line 136
    invoke-static {p0, p1, v0}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method

.method public final l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    instance-of v5, v3, LTa/z;

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    move-object v5, v3

    .line 15
    check-cast v5, LTa/z;

    .line 16
    .line 17
    iget v6, v5, LTa/z;->h:I

    .line 18
    .line 19
    const/high16 v7, -0x80000000

    .line 20
    .line 21
    and-int v8, v6, v7

    .line 22
    .line 23
    if-eqz v8, :cond_0

    .line 24
    .line 25
    sub-int/2addr v6, v7

    .line 26
    iput v6, v5, LTa/z;->h:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v5, LTa/z;

    .line 30
    .line 31
    invoke-direct {v5, v0, v3}, LTa/z;-><init>(LTa/s;Lgi/c;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object v3, v5, LTa/z;->f:Ljava/lang/Object;

    .line 35
    .line 36
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 37
    .line 38
    iget v7, v5, LTa/z;->h:I

    .line 39
    .line 40
    sget-object v8, LTa/s;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v10, 0x3

    .line 44
    sget-object v11, LTa/s;->b:Ljava/lang/String;

    .line 45
    .line 46
    const/4 v12, 0x2

    .line 47
    if-eqz v7, :cond_4

    .line 48
    .line 49
    if-eq v7, v4, :cond_3

    .line 50
    .line 51
    if-eq v7, v12, :cond_2

    .line 52
    .line 53
    if-ne v7, v10, :cond_1

    .line 54
    .line 55
    iget-object v0, v5, LTa/z;->e:LZj/a;

    .line 56
    .line 57
    iget-object v1, v5, LTa/z;->d:LTa/g;

    .line 58
    .line 59
    iget-object v2, v5, LTa/z;->c:LTa/d;

    .line 60
    .line 61
    iget-object v4, v5, LTa/z;->b:LTa/g;

    .line 62
    .line 63
    iget-object v5, v5, LTa/z;->a:LTa/s;

    .line 64
    .line 65
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object v10, v0

    .line 69
    move-object v7, v1

    .line 70
    move-object v1, v4

    .line 71
    move-object v0, v5

    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    iget-object v1, v5, LTa/z;->e:LZj/a;

    .line 83
    .line 84
    iget-object v0, v5, LTa/z;->d:LTa/g;

    .line 85
    .line 86
    iget-object v2, v5, LTa/z;->c:LTa/d;

    .line 87
    .line 88
    iget-object v6, v5, LTa/z;->b:LTa/g;

    .line 89
    .line 90
    iget-object v5, v5, LTa/z;->a:LTa/s;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :catchall_0
    move-exception v0

    .line 98
    goto/16 :goto_9

    .line 99
    .line 100
    :cond_3
    iget-object v0, v5, LTa/z;->e:LZj/a;

    .line 101
    .line 102
    iget-object v1, v5, LTa/z;->d:LTa/g;

    .line 103
    .line 104
    iget-object v2, v5, LTa/z;->c:LTa/d;

    .line 105
    .line 106
    iget-object v7, v5, LTa/z;->b:LTa/g;

    .line 107
    .line 108
    iget-object v10, v5, LTa/z;->a:LTa/s;

    .line 109
    .line 110
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    move-object/from16 v16, v10

    .line 114
    .line 115
    move-object v10, v0

    .line 116
    move-object/from16 v0, v16

    .line 117
    .line 118
    move-object/from16 v16, v7

    .line 119
    .line 120
    move-object v7, v1

    .line 121
    move-object/from16 v1, v16

    .line 122
    .line 123
    goto/16 :goto_4

    .line 124
    .line 125
    :cond_4
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    sget-object v3, LTa/s;->d:LQj/l0;

    .line 129
    .line 130
    iget-object v7, v3, LQj/l0;->a:LQj/j0;

    .line 131
    .line 132
    invoke-interface {v7}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    check-cast v7, LTa/a;

    .line 137
    .line 138
    iget-object v7, v7, LTa/a;->a:Ljava/lang/Enum;

    .line 139
    .line 140
    check-cast v7, LTa/g;

    .line 141
    .line 142
    sget-object v13, LTa/s;->c:LQj/y0;

    .line 143
    .line 144
    new-instance v14, LTa/a;

    .line 145
    .line 146
    invoke-virtual {v13}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v15

    .line 150
    check-cast v15, LTa/a;

    .line 151
    .line 152
    iget-object v15, v15, LTa/a;->a:Ljava/lang/Enum;

    .line 153
    .line 154
    sget-object v10, LTa/c;->STOPPED:LTa/c;

    .line 155
    .line 156
    invoke-direct {v14, v15, v10}, LTa/a;-><init>(Ljava/lang/Enum;LTa/c;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v13, v9, v14}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    iget-object v10, v3, LQj/l0;->a:LQj/j0;

    .line 163
    .line 164
    invoke-interface {v10}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    check-cast v10, LTa/a;

    .line 169
    .line 170
    iget-object v10, v10, LTa/a;->a:Ljava/lang/Enum;

    .line 171
    .line 172
    iget-object v3, v3, LQj/l0;->a:LQj/j0;

    .line 173
    .line 174
    invoke-interface {v3}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    check-cast v3, LTa/a;

    .line 179
    .line 180
    iget-object v3, v3, LTa/a;->b:LTa/c;

    .line 181
    .line 182
    new-instance v13, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    const-string v14, "stopBubbleAnimation() - mode: "

    .line 185
    .line 186
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v14, ", state: "

    .line 193
    .line 194
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v10, ", status: "

    .line 201
    .line 202
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-static {v11, v3}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    sget-object v3, LTa/s$a;->b:[I

    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    aget v3, v3, v10

    .line 222
    .line 223
    sget-object v10, LTa/s;->f:LZj/c;

    .line 224
    .line 225
    if-eq v3, v4, :cond_8

    .line 226
    .line 227
    if-ne v3, v12, :cond_7

    .line 228
    .line 229
    iput-object v0, v5, LTa/z;->a:LTa/s;

    .line 230
    .line 231
    iput-object v1, v5, LTa/z;->b:LTa/g;

    .line 232
    .line 233
    iput-object v2, v5, LTa/z;->c:LTa/d;

    .line 234
    .line 235
    iput-object v7, v5, LTa/z;->d:LTa/g;

    .line 236
    .line 237
    iput-object v10, v5, LTa/z;->e:LZj/a;

    .line 238
    .line 239
    const/4 v3, 0x3

    .line 240
    iput v3, v5, LTa/z;->h:I

    .line 241
    .line 242
    invoke-virtual {v10, v5}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    if-ne v3, v6, :cond_5

    .line 247
    .line 248
    goto/16 :goto_6

    .line 249
    .line 250
    :cond_5
    :goto_1
    :try_start_1
    invoke-virtual {v8}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    if-eqz v4, :cond_6

    .line 259
    .line 260
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    check-cast v4, Lkotlin/Pair;

    .line 265
    .line 266
    invoke-virtual {v4}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    check-cast v5, LTa/g;

    .line 271
    .line 272
    invoke-virtual {v4}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    check-cast v4, LNj/r0;

    .line 277
    .line 278
    invoke-interface {v4, v9}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 279
    .line 280
    .line 281
    new-instance v4, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    const-string v6, "Cancelled animation for state: "

    .line 287
    .line 288
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-static {v11, v4}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    goto :goto_2

    .line 302
    :catchall_1
    move-exception v0

    .line 303
    goto :goto_3

    .line 304
    :cond_6
    invoke-virtual {v8}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 305
    .line 306
    .line 307
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 308
    .line 309
    invoke-interface {v10, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto/16 :goto_8

    .line 313
    .line 314
    :goto_3
    invoke-interface {v10, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    throw v0

    .line 318
    :cond_7
    new-instance v0, Lai/n;

    .line 319
    .line 320
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 321
    .line 322
    .line 323
    throw v0

    .line 324
    :cond_8
    iput-object v0, v5, LTa/z;->a:LTa/s;

    .line 325
    .line 326
    iput-object v1, v5, LTa/z;->b:LTa/g;

    .line 327
    .line 328
    iput-object v2, v5, LTa/z;->c:LTa/d;

    .line 329
    .line 330
    iput-object v7, v5, LTa/z;->d:LTa/g;

    .line 331
    .line 332
    iput-object v10, v5, LTa/z;->e:LZj/a;

    .line 333
    .line 334
    iput v4, v5, LTa/z;->h:I

    .line 335
    .line 336
    invoke-virtual {v10, v5}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    if-ne v3, v6, :cond_9

    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_9
    :goto_4
    :try_start_2
    new-instance v3, Ljava/util/ArrayList;

    .line 344
    .line 345
    const/16 v13, 0xa

    .line 346
    .line 347
    invoke-static {v8, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 348
    .line 349
    .line 350
    move-result v13

    .line 351
    invoke-direct {v3, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v8}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 355
    .line 356
    .line 357
    move-result-object v13

    .line 358
    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 359
    .line 360
    .line 361
    move-result v14

    .line 362
    if-eqz v14, :cond_a

    .line 363
    .line 364
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v14

    .line 368
    check-cast v14, Lkotlin/Pair;

    .line 369
    .line 370
    invoke-virtual {v14}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v14

    .line 374
    check-cast v14, LNj/r0;

    .line 375
    .line 376
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    goto :goto_5

    .line 380
    :catchall_2
    move-exception v0

    .line 381
    move-object v1, v10

    .line 382
    goto :goto_9

    .line 383
    :cond_a
    iput-object v0, v5, LTa/z;->a:LTa/s;

    .line 384
    .line 385
    iput-object v1, v5, LTa/z;->b:LTa/g;

    .line 386
    .line 387
    iput-object v2, v5, LTa/z;->c:LTa/d;

    .line 388
    .line 389
    iput-object v7, v5, LTa/z;->d:LTa/g;

    .line 390
    .line 391
    iput-object v10, v5, LTa/z;->e:LZj/a;

    .line 392
    .line 393
    iput v12, v5, LTa/z;->h:I

    .line 394
    .line 395
    invoke-static {v3, v5}, LG/b;->l(Ljava/util/Collection;Lgi/c;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 399
    if-ne v3, v6, :cond_b

    .line 400
    .line 401
    :goto_6
    return-object v6

    .line 402
    :cond_b
    move-object v5, v0

    .line 403
    move-object v6, v1

    .line 404
    move-object v0, v7

    .line 405
    move-object v1, v10

    .line 406
    :goto_7
    :try_start_3
    new-instance v3, LBa/q;

    .line 407
    .line 408
    invoke-direct {v3, v4}, LBa/q;-><init>(I)V

    .line 409
    .line 410
    .line 411
    invoke-static {v8, v3}, Lbi/s;->J(Ljava/lang/Iterable;Loi/l;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 412
    .line 413
    .line 414
    invoke-interface {v1, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    move-object v7, v0

    .line 418
    move-object v0, v5

    .line 419
    move-object v1, v6

    .line 420
    :goto_8
    sget-object v3, LTa/c;->RUNNING:LTa/c;

    .line 421
    .line 422
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    invoke-static {v1, v3}, LTa/s;->i(LTa/g;LTa/c;)V

    .line 426
    .line 427
    .line 428
    new-instance v0, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    const-string v3, "transitionBubbleState() - from: "

    .line 431
    .line 432
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    const-string v3, " to: "

    .line 439
    .line 440
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    const-string v1, ", mode: "

    .line 447
    .line 448
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    invoke-static {v11, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 462
    .line 463
    return-object v0

    .line 464
    :goto_9
    invoke-interface {v1, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    throw v0
.end method

.method public final m(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;LSb/w1;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, LTa/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LTa/A;

    .line 7
    .line 8
    iget v1, v0, LTa/A;->f:I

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
    iput v1, v0, LTa/A;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/A;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LTa/A;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LTa/A;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LTa/A;->f:I

    .line 30
    .line 31
    packed-switch v2, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :pswitch_0
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 43
    .line 44
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 45
    .line 46
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :pswitch_1
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 52
    .line 53
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 54
    .line 55
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :pswitch_2
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 61
    .line 62
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_b

    .line 66
    .line 67
    :pswitch_3
    iget-object p2, v0, LTa/A;->c:Loi/a;

    .line 68
    .line 69
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 70
    .line 71
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 72
    .line 73
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_3

    .line 77
    .line 78
    :pswitch_4
    iget-object p2, v0, LTa/A;->c:Loi/a;

    .line 79
    .line 80
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 81
    .line 82
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 83
    .line 84
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_5

    .line 88
    .line 89
    :pswitch_5
    iget-object p2, v0, LTa/A;->c:Loi/a;

    .line 90
    .line 91
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 92
    .line 93
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 94
    .line 95
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :pswitch_6
    iget-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 101
    .line 102
    iget-object p0, v0, LTa/A;->a:LTa/s;

    .line 103
    .line 104
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_a

    .line 108
    .line 109
    :pswitch_7
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget-object p3, LTa/s;->i:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 113
    .line 114
    new-instance v2, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    const-string v3, "Transitioning to edit state: "

    .line 117
    .line 118
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v3, " (from: "

    .line 125
    .line 126
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string p3, ")"

    .line 133
    .line 134
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    sget-object v2, LTa/s;->b:Ljava/lang/String;

    .line 142
    .line 143
    invoke-static {v2, p3}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object p3, LTa/s$a;->a:[I

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    aget p3, p3, v2

    .line 153
    .line 154
    packed-switch p3, :pswitch_data_1

    .line 155
    .line 156
    .line 157
    new-instance p0, Lai/n;

    .line 158
    .line 159
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 160
    .line 161
    .line 162
    throw p0

    .line 163
    :pswitch_8
    sget-object p2, LTa/g;->NONE:LTa/g;

    .line 164
    .line 165
    sget-object p3, LTa/d;->IMMEDIATE:LTa/d;

    .line 166
    .line 167
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 168
    .line 169
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 170
    .line 171
    const/16 v2, 0x8

    .line 172
    .line 173
    iput v2, v0, LTa/A;->f:I

    .line 174
    .line 175
    invoke-virtual {p0, p2, p3, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    if-ne p2, v1, :cond_1

    .line 180
    .line 181
    goto/16 :goto_9

    .line 182
    .line 183
    :cond_1
    :goto_1
    sget-object p2, LTa/d;->IMMEDIATE:LTa/d;

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    invoke-static {p2}, LTa/s;->j(LTa/d;)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_b

    .line 192
    .line 193
    :pswitch_9
    sget-object p2, LTa/g;->NONE:LTa/g;

    .line 194
    .line 195
    sget-object p3, LTa/d;->FINISH_CURRENT:LTa/d;

    .line 196
    .line 197
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 198
    .line 199
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 200
    .line 201
    const/4 v2, 0x7

    .line 202
    iput v2, v0, LTa/A;->f:I

    .line 203
    .line 204
    invoke-virtual {p0, p2, p3, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    if-ne p2, v1, :cond_2

    .line 209
    .line 210
    goto/16 :goto_9

    .line 211
    .line 212
    :cond_2
    :goto_2
    sget-object p2, LTa/e;->TRACK:LTa/e;

    .line 213
    .line 214
    sget-object p3, LTa/c;->RUNNING:LTa/c;

    .line 215
    .line 216
    invoke-static {p0, p2, p3}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_b

    .line 220
    .line 221
    :pswitch_a
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 222
    .line 223
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 224
    .line 225
    const/4 p2, 0x6

    .line 226
    iput p2, v0, LTa/A;->f:I

    .line 227
    .line 228
    invoke-virtual {p0, v0}, LTa/s;->f(Lgi/c;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    if-ne p0, v1, :cond_a

    .line 233
    .line 234
    goto/16 :goto_9

    .line 235
    .line 236
    :pswitch_b
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 237
    .line 238
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 239
    .line 240
    const/4 p3, 0x5

    .line 241
    iput p3, v0, LTa/A;->f:I

    .line 242
    .line 243
    invoke-virtual {p0, p2, v0}, LTa/s;->e(LSb/w1;Lgi/c;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    if-ne p0, v1, :cond_a

    .line 248
    .line 249
    goto/16 :goto_9

    .line 250
    .line 251
    :pswitch_c
    sget-object p3, LTa/g;->ENTRY:LTa/g;

    .line 252
    .line 253
    sget-object v2, LTa/d;->FINISH_CURRENT:LTa/d;

    .line 254
    .line 255
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 256
    .line 257
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 258
    .line 259
    iput-object p2, v0, LTa/A;->c:Loi/a;

    .line 260
    .line 261
    const/4 v3, 0x4

    .line 262
    iput v3, v0, LTa/A;->f:I

    .line 263
    .line 264
    invoke-virtual {p0, p3, v2, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p3

    .line 268
    if-ne p3, v1, :cond_3

    .line 269
    .line 270
    goto/16 :goto_9

    .line 271
    .line 272
    :cond_3
    :goto_3
    sget-object p3, LTa/e;->GENERATION:LTa/e;

    .line 273
    .line 274
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    check-cast p2, Ljava/lang/Boolean;

    .line 282
    .line 283
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 284
    .line 285
    .line 286
    move-result p2

    .line 287
    if-eqz p2, :cond_4

    .line 288
    .line 289
    sget-object p2, LTa/c;->STOPPED:LTa/c;

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_4
    sget-object p2, LTa/c;->RUNNING:LTa/c;

    .line 293
    .line 294
    :goto_4
    invoke-static {p0, p3, p2}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 295
    .line 296
    .line 297
    goto/16 :goto_b

    .line 298
    .line 299
    :pswitch_d
    sget-object p3, LTa/g;->INPUT:LTa/g;

    .line 300
    .line 301
    sget-object v2, LTa/d;->FINISH_CURRENT:LTa/d;

    .line 302
    .line 303
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 304
    .line 305
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 306
    .line 307
    iput-object p2, v0, LTa/A;->c:Loi/a;

    .line 308
    .line 309
    const/4 v3, 0x3

    .line 310
    iput v3, v0, LTa/A;->f:I

    .line 311
    .line 312
    invoke-virtual {p0, p3, v2, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object p3

    .line 316
    if-ne p3, v1, :cond_5

    .line 317
    .line 318
    goto :goto_9

    .line 319
    :cond_5
    :goto_5
    sget-object p3, LTa/e;->PRE_INPUT_INPUT:LTa/e;

    .line 320
    .line 321
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 322
    .line 323
    .line 324
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    check-cast p2, Ljava/lang/Boolean;

    .line 329
    .line 330
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 331
    .line 332
    .line 333
    move-result p2

    .line 334
    if-eqz p2, :cond_6

    .line 335
    .line 336
    sget-object p2, LTa/c;->STOPPED:LTa/c;

    .line 337
    .line 338
    goto :goto_6

    .line 339
    :cond_6
    sget-object p2, LTa/c;->RUNNING:LTa/c;

    .line 340
    .line 341
    :goto_6
    invoke-static {p0, p3, p2}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 342
    .line 343
    .line 344
    goto :goto_b

    .line 345
    :pswitch_e
    sget-object p3, LTa/g;->PRE_INPUT:LTa/g;

    .line 346
    .line 347
    sget-object v2, LTa/d;->FINISH_CURRENT:LTa/d;

    .line 348
    .line 349
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 350
    .line 351
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 352
    .line 353
    iput-object p2, v0, LTa/A;->c:Loi/a;

    .line 354
    .line 355
    const/4 v3, 0x2

    .line 356
    iput v3, v0, LTa/A;->f:I

    .line 357
    .line 358
    invoke-virtual {p0, p3, v2, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object p3

    .line 362
    if-ne p3, v1, :cond_7

    .line 363
    .line 364
    goto :goto_9

    .line 365
    :cond_7
    :goto_7
    sget-object p3, LTa/e;->PRE_INPUT_INPUT:LTa/e;

    .line 366
    .line 367
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object p2

    .line 374
    check-cast p2, Ljava/lang/Boolean;

    .line 375
    .line 376
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 377
    .line 378
    .line 379
    move-result p2

    .line 380
    if-eqz p2, :cond_8

    .line 381
    .line 382
    sget-object p2, LTa/c;->STOPPED:LTa/c;

    .line 383
    .line 384
    goto :goto_8

    .line 385
    :cond_8
    sget-object p2, LTa/c;->RUNNING:LTa/c;

    .line 386
    .line 387
    :goto_8
    invoke-static {p0, p3, p2}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 388
    .line 389
    .line 390
    goto :goto_b

    .line 391
    :pswitch_f
    sget-object p2, LTa/g;->NONE:LTa/g;

    .line 392
    .line 393
    sget-object p3, LTa/d;->IMMEDIATE:LTa/d;

    .line 394
    .line 395
    iput-object p0, v0, LTa/A;->a:LTa/s;

    .line 396
    .line 397
    iput-object p1, v0, LTa/A;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 398
    .line 399
    const/4 v2, 0x1

    .line 400
    iput v2, v0, LTa/A;->f:I

    .line 401
    .line 402
    invoke-virtual {p0, p2, p3, v0}, LTa/s;->l(LTa/g;LTa/d;Lgi/c;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    if-ne p2, v1, :cond_9

    .line 407
    .line 408
    :goto_9
    return-object v1

    .line 409
    :cond_9
    :goto_a
    sget-object p2, LTa/e;->IDLE:LTa/e;

    .line 410
    .line 411
    sget-object p3, LTa/c;->RUNNING:LTa/c;

    .line 412
    .line 413
    invoke-static {p0, p2, p3}, LTa/s;->k(LTa/s;LTa/e;LTa/c;)V

    .line 414
    .line 415
    .line 416
    :cond_a
    :goto_b
    sput-object p1, LTa/s;->i:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 417
    .line 418
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 419
    .line 420
    return-object p0

    .line 421
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public final n(JLNj/s;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p4, LTa/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LTa/B;

    .line 7
    .line 8
    iget v1, v0, LTa/B;->d:I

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
    iput v1, v0, LTa/B;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/B;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LTa/B;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LTa/B;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LTa/B;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-wide p1, v0, LTa/B;->a:J

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    if-eqz p3, :cond_5

    .line 54
    .line 55
    new-instance p0, LTa/C;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-direct {p0, p3, v1}, LTa/C;-><init>(LNj/s;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    iput-wide p1, v0, LTa/B;->a:J

    .line 62
    .line 63
    iput v2, v0, LTa/B;->d:I

    .line 64
    .line 65
    invoke-static {p1, p2, p0, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-ne p0, p4, :cond_3

    .line 70
    .line 71
    return-object p4

    .line 72
    :cond_3
    :goto_1
    check-cast p0, Lkotlin/Unit;

    .line 73
    .line 74
    sget-object p3, LTa/s;->b:Ljava/lang/String;

    .line 75
    .line 76
    if-eqz p0, :cond_4

    .line 77
    .line 78
    const-string p0, "waitForAnimationToLaunch() - animation launched"

    .line 79
    .line 80
    invoke-static {p3, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string p4, "waitForAnimationToLaunch() - TIMEOUT after "

    .line 87
    .line 88
    invoke-direct {p0, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string p1, "ms"

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-static {p3, p0}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method

.method public final o(LTa/g;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LTa/D;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LTa/D;

    .line 7
    .line 8
    iget v1, v0, LTa/D;->e:I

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
    iput v1, v0, LTa/D;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LTa/D;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LTa/D;-><init>(LTa/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LTa/D;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LTa/D;->e:I

    .line 30
    .line 31
    sget-object v2, LTa/s;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eq v1, v4, :cond_2

    .line 39
    .line 40
    if-ne v1, v3, :cond_1

    .line 41
    .line 42
    iget-object p1, v0, LTa/D;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, LZj/a;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p1, v0, LTa/D;->b:LZj/c;

    .line 63
    .line 64
    iget-object v1, v0, LTa/D;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, LTa/g;

    .line 67
    .line 68
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    move-object p0, p1

    .line 72
    move-object p1, v1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    new-instance p0, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v1, "waitForBubbleAnimations("

    .line 80
    .line 81
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v1, ") - running: "

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    sget-object v1, LTa/s;->b:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object p1, v0, LTa/D;->a:Ljava/lang/Object;

    .line 105
    .line 106
    sget-object p0, LTa/s;->f:LZj/c;

    .line 107
    .line 108
    iput-object p0, v0, LTa/D;->b:LZj/c;

    .line 109
    .line 110
    iput v4, v0, LTa/D;->e:I

    .line 111
    .line 112
    invoke-virtual {p0, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-ne v1, p2, :cond_4

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_4
    :goto_1
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_6

    .line 133
    .line 134
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    move-object v6, v4

    .line 139
    check-cast v6, Lkotlin/Pair;

    .line 140
    .line 141
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    if-ne v6, p1, :cond_5

    .line 146
    .line 147
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :catchall_1
    move-exception p1

    .line 152
    move-object v7, p1

    .line 153
    move-object p1, p0

    .line 154
    move-object p0, v7

    .line 155
    goto :goto_6

    .line 156
    :cond_6
    new-instance p1, Ljava/util/ArrayList;

    .line 157
    .line 158
    const/16 v2, 0xa

    .line 159
    .line 160
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_7

    .line 176
    .line 177
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Lkotlin/Pair;

    .line 182
    .line 183
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    check-cast v2, LNj/r0;

    .line 188
    .line 189
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_7
    iput-object p0, v0, LTa/D;->a:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v5, v0, LTa/D;->b:LZj/c;

    .line 196
    .line 197
    iput v3, v0, LTa/D;->e:I

    .line 198
    .line 199
    invoke-static {p1, v0}, LG/b;->l(Ljava/util/Collection;Lgi/c;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 203
    if-ne p1, p2, :cond_8

    .line 204
    .line 205
    :goto_4
    return-object p2

    .line 206
    :cond_8
    move-object p1, p0

    .line 207
    :goto_5
    :try_start_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 208
    .line 209
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :goto_6
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    throw p0
.end method
