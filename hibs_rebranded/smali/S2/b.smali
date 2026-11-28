.class public final LS2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ2/i;

.field public final b:LP2/c;

.field public final c:LM2/a;

.field public final d:Landroid/os/Handler;

.field public e:LS2/a;


# direct methods
.method public constructor <init>(LQ2/i;LP2/c;LM2/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LS2/b;->d:Landroid/os/Handler;

    .line 14
    .line 15
    iput-object p1, p0, LS2/b;->a:LQ2/i;

    .line 16
    .line 17
    iput-object p2, p0, LS2/b;->b:LP2/c;

    .line 18
    .line 19
    iput-object p3, p0, LS2/b;->c:LM2/a;

    .line 20
    .line 21
    return-void
.end method

.method public static b(LS2/d;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, LS2/d;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LS2/d;->b()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, LS2/d;->a()Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, v1, p0}, Lk3/i;->e(IILandroid/graphics/Bitmap$Config;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method


# virtual methods
.method public a([LS2/d;)LS2/c;
    .locals 7

    .line 1
    iget-object v0, p0, LS2/b;->a:LQ2/i;

    .line 2
    .line 3
    invoke-interface {v0}, LQ2/i;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LS2/b;->a:LQ2/i;

    .line 8
    .line 9
    invoke-interface {v1}, LQ2/i;->b()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    iget-object v1, p0, LS2/b;->b:LP2/c;

    .line 15
    .line 16
    invoke-interface {v1}, LP2/c;->c()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v0, v1

    .line 21
    array-length v1, p1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    :goto_0
    if-ge v3, v1, :cond_0

    .line 26
    .line 27
    aget-object v5, p1, v3

    .line 28
    .line 29
    invoke-virtual {v5}, LS2/d;->c()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    add-int/2addr v4, v5

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    int-to-float v0, v0

    .line 38
    int-to-float v1, v4

    .line 39
    div-float/2addr v0, v1

    .line 40
    new-instance v1, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    array-length v3, p1

    .line 46
    :goto_1
    if-ge v2, v3, :cond_1

    .line 47
    .line 48
    aget-object v4, p1, v2

    .line 49
    .line 50
    invoke-virtual {v4}, LS2/d;->c()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    int-to-float v5, v5

    .line 55
    mul-float v5, v5, v0

    .line 56
    .line 57
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    invoke-static {v4}, LS2/b;->b(LS2/d;)I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    div-int/2addr v5, v6

    .line 66
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-interface {v1, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    new-instance p1, LS2/c;

    .line 77
    .line 78
    invoke-direct {p1, v1}, LS2/c;-><init>(Ljava/util/Map;)V

    .line 79
    .line 80
    .line 81
    return-object p1
.end method

.method public varargs c([LS2/d$a;)V
    .locals 5

    .line 1
    iget-object v0, p0, LS2/b;->e:LS2/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LS2/a;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    array-length v0, p1

    .line 9
    new-array v0, v0, [LS2/d;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    array-length v2, p1

    .line 13
    if-ge v1, v2, :cond_4

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    invoke-virtual {v2}, LS2/d$a;->b()Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-nez v3, :cond_3

    .line 22
    .line 23
    iget-object v3, p0, LS2/b;->c:LM2/a;

    .line 24
    .line 25
    sget-object v4, LM2/a;->a:LM2/a;

    .line 26
    .line 27
    if-eq v3, v4, :cond_2

    .line 28
    .line 29
    sget-object v4, LM2/a;->b:LM2/a;

    .line 30
    .line 31
    if-ne v3, v4, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    sget-object v3, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 38
    .line 39
    :goto_2
    invoke-virtual {v2, v3}, LS2/d$a;->c(Landroid/graphics/Bitmap$Config;)LS2/d$a;

    .line 40
    .line 41
    .line 42
    :cond_3
    invoke-virtual {v2}, LS2/d$a;->a()LS2/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    aput-object v2, v0, v1

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_4
    invoke-virtual {p0, v0}, LS2/b;->a([LS2/d;)LS2/c;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v0, LS2/a;

    .line 56
    .line 57
    iget-object v1, p0, LS2/b;->b:LP2/c;

    .line 58
    .line 59
    iget-object v2, p0, LS2/b;->a:LQ2/i;

    .line 60
    .line 61
    invoke-direct {v0, v1, v2, p1}, LS2/a;-><init>(LP2/c;LQ2/i;LS2/c;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, LS2/b;->e:LS2/a;

    .line 65
    .line 66
    iget-object p1, p0, LS2/b;->d:Landroid/os/Handler;

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method
