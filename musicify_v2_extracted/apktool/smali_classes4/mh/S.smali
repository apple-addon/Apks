.class public final Lmh/S;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/view/Surface;LY0/e;LO1/c;LX0/a;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p3, LX0/a;->a:LX0/a$a;

    .line 15
    .line 16
    iget-object v2, v1, LX0/a$a;->b:LO1/n;

    .line 17
    .line 18
    invoke-static {v0}, LV0/c;->a(Landroid/graphics/Canvas;)LV0/b;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    int-to-float v4, v4

    .line 27
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    int-to-float v5, v5

    .line 32
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    int-to-long v6, v4

    .line 37
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    int-to-long v4, v4

    .line 42
    const/16 v8, 0x20

    .line 43
    .line 44
    shl-long/2addr v6, v8

    .line 45
    const-wide v8, 0xffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    and-long/2addr v4, v8

    .line 51
    or-long/2addr v4, v6

    .line 52
    iget-object v6, v1, LX0/a$a;->a:LO1/c;

    .line 53
    .line 54
    iget-object v7, v1, LX0/a$a;->b:LO1/n;

    .line 55
    .line 56
    iget-object v8, v1, LX0/a$a;->c:LV0/x;

    .line 57
    .line 58
    iget-wide v9, v1, LX0/a$a;->d:J

    .line 59
    .line 60
    iput-object p2, v1, LX0/a$a;->a:LO1/c;

    .line 61
    .line 62
    iput-object v2, v1, LX0/a$a;->b:LO1/n;

    .line 63
    .line 64
    iput-object v3, v1, LX0/a$a;->c:LV0/x;

    .line 65
    .line 66
    iput-wide v4, v1, LX0/a$a;->d:J

    .line 67
    .line 68
    invoke-virtual {v3}, LV0/b;->save()V

    .line 69
    .line 70
    .line 71
    invoke-static {p3, p1}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, LV0/b;->g()V

    .line 75
    .line 76
    .line 77
    iput-object v6, v1, LX0/a$a;->a:LO1/c;

    .line 78
    .line 79
    iput-object v7, v1, LX0/a$a;->b:LO1/n;

    .line 80
    .line 81
    iput-object v8, v1, LX0/a$a;->c:LV0/x;

    .line 82
    .line 83
    iput-wide v9, v1, LX0/a$a;->d:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    invoke-virtual {p0, v0}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method
