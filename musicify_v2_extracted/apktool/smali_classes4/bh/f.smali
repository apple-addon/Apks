.class public final Lbh/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbh/f$b;
    }
.end annotation


# static fields
.field public static final c:Lbh/f$b;

.field public static final d:LN2/c;


# instance fields
.field public final a:LDg/a;

.field public final b:Lbh/b;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lbh/f$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lbh/f$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbh/f;->c:Lbh/f$b;

    .line 7
    .line 8
    sget-object v0, LZg/s;->b:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v1, LL2/b;

    .line 11
    .line 12
    sget-object v2, Lbh/f$a;->a:Lbh/f$a;

    .line 13
    .line 14
    invoke-direct {v1, v2}, LL2/b;-><init>(Loi/l;)V

    .line 15
    .line 16
    .line 17
    const/16 v2, 0xc

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {v0, v1, v3, v2}, LEg/b;->e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lbh/f;->d:LN2/c;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Lkg/f;Lei/e;Lei/e;LQg/g;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lkg/f;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lkg/f;->a:Landroid/content/Context;

    .line 5
    .line 6
    const-string v1, "firebaseApp.applicationContext"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LZg/x;->a:LZg/x;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, LZg/x;->a(Lkg/f;)LZg/b;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    new-instance p1, LDg/a;

    .line 21
    .line 22
    invoke-direct {p1, v0}, LDg/a;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lbh/b;

    .line 26
    .line 27
    new-instance v6, Lbh/d;

    .line 28
    .line 29
    invoke-direct {v6, v5, p2}, Lbh/d;-><init>(LZg/b;Lei/e;)V

    .line 30
    .line 31
    .line 32
    sget-object p2, Lbh/f;->c:Lbh/f$b;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object p2, Lbh/f$b;->a:[Lvi/l;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    aget-object p2, p2, v1

    .line 41
    .line 42
    sget-object v1, Lbh/f;->d:LN2/c;

    .line 43
    .line 44
    invoke-virtual {v1, v0, p2}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    move-object v7, p2

    .line 49
    check-cast v7, LK2/i;

    .line 50
    .line 51
    move-object v3, p3

    .line 52
    move-object v4, p4

    .line 53
    invoke-direct/range {v2 .. v7}, Lbh/b;-><init>(Lei/e;LQg/g;LZg/b;Lbh/d;LK2/i;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lbh/f;->a:LDg/a;

    .line 60
    .line 61
    iput-object v2, p0, Lbh/f;->b:Lbh/b;

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final a()D
    .locals 7

    .line 1
    iget-object v0, p0, Lbh/f;->a:LDg/a;

    .line 2
    .line 3
    iget-object v0, v0, LDg/a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Landroid/os/Bundle;

    .line 6
    .line 7
    const-string v1, "firebase_sessions_sampling_rate"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getDouble(Ljava/lang/String;)D

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    const-wide/16 v1, 0x0

    .line 26
    .line 27
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 32
    .line 33
    .line 34
    move-result-wide v5

    .line 35
    cmpg-double v0, v1, v5

    .line 36
    .line 37
    if-gtz v0, :cond_1

    .line 38
    .line 39
    cmpg-double v0, v5, v3

    .line 40
    .line 41
    if-gtz v0, :cond_1

    .line 42
    .line 43
    return-wide v5

    .line 44
    :cond_1
    iget-object p0, p0, Lbh/f;->b:Lbh/b;

    .line 45
    .line 46
    invoke-virtual {p0}, Lbh/b;->b()Lbh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    iget-object p0, p0, Lbh/h;->b:Lbh/e;

    .line 51
    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    iget-object p0, p0, Lbh/e;->b:Ljava/lang/Double;

    .line 55
    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    .line 59
    .line 60
    .line 61
    move-result-wide v5

    .line 62
    cmpg-double p0, v1, v5

    .line 63
    .line 64
    if-gtz p0, :cond_2

    .line 65
    .line 66
    cmpg-double p0, v5, v3

    .line 67
    .line 68
    if-gtz p0, :cond_2

    .line 69
    .line 70
    return-wide v5

    .line 71
    :cond_2
    return-wide v3

    .line 72
    :cond_3
    const-string p0, "sessionConfigs"

    .line 73
    .line 74
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    throw p0
.end method

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lbh/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lbh/g;

    .line 7
    .line 8
    iget v1, v0, Lbh/g;->d:I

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
    iput v1, v0, Lbh/g;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lbh/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lbh/g;-><init>(Lbh/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lbh/g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lbh/g;->d:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    iget-object p0, v0, Lbh/g;->a:Lbh/f;

    .line 52
    .line 53
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, Lbh/g;->a:Lbh/f;

    .line 61
    .line 62
    iput v4, v0, Lbh/g;->d:I

    .line 63
    .line 64
    iget-object p1, p0, Lbh/f;->a:LDg/a;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    if-ne p1, v1, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    :goto_1
    iget-object p0, p0, Lbh/f;->b:Lbh/b;

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    iput-object p1, v0, Lbh/g;->a:Lbh/f;

    .line 78
    .line 79
    iput v3, v0, Lbh/g;->d:I

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lbh/b;->d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-ne p0, v1, :cond_5

    .line 86
    .line 87
    :goto_2
    return-object v1

    .line 88
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
