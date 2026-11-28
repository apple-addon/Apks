.class public final LT7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ll6/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT7/c$a;,
        LT7/c$b;
    }
.end annotation


# instance fields
.field public final a:LT7/c$a;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LT7/c;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 2
    sget-object p1, LT7/c$a;->CENTER:LT7/c$a;

    .line 3
    const-string v0, "cropType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LT7/c;->a:LT7/c$a;

    .line 6
    const-class v0, LT7/c;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "-"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LT7/c;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LT7/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Landroid/graphics/Bitmap;Lj6/g;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    iget-object v0, p2, Lj6/g;->a:Lj6/a;

    .line 2
    .line 3
    instance-of v1, v0, Lj6/a$a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lj6/a$a;

    .line 8
    .line 9
    iget v0, v0, Lj6/a$a;->a:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    iget-object p2, p2, Lj6/g;->b:Lj6/a;

    .line 17
    .line 18
    instance-of v1, p2, Lj6/a$a;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    check-cast p2, Lj6/a$a;

    .line 23
    .line 24
    iget p2, p2, Lj6/a$a;->a:I

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    :goto_1
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 32
    .line 33
    invoke-static {v0, p2, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    int-to-float v0, v0

    .line 38
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    int-to-float v2, v2

    .line 43
    div-float v2, v0, v2

    .line 44
    .line 45
    int-to-float p2, p2

    .line 46
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    int-to-float v3, v3

    .line 51
    div-float v3, p2, v3

    .line 52
    .line 53
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    int-to-float v3, v3

    .line 62
    mul-float/2addr v3, v2

    .line 63
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    int-to-float v4, v4

    .line 68
    mul-float/2addr v2, v4

    .line 69
    sub-float/2addr v0, v3

    .line 70
    const/4 v4, 0x2

    .line 71
    int-to-float v5, v4

    .line 72
    div-float/2addr v0, v5

    .line 73
    sget-object v6, LT7/c$b;->a:[I

    .line 74
    .line 75
    iget-object p0, p0, LT7/c;->a:LT7/c$a;

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    aget p0, v6, p0

    .line 82
    .line 83
    const/4 v6, 0x1

    .line 84
    if-eq p0, v6, :cond_4

    .line 85
    .line 86
    if-eq p0, v4, :cond_3

    .line 87
    .line 88
    const/4 v4, 0x3

    .line 89
    if-ne p0, v4, :cond_2

    .line 90
    .line 91
    sub-float/2addr p2, v2

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    new-instance p0, Lai/n;

    .line 94
    .line 95
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p0

    .line 99
    :cond_3
    sub-float/2addr p2, v2

    .line 100
    div-float/2addr p2, v5

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    const/4 p2, 0x0

    .line 103
    :goto_2
    new-instance p0, Landroid/graphics/RectF;

    .line 104
    .line 105
    add-float/2addr v3, v0

    .line 106
    add-float/2addr v2, p2

    .line 107
    invoke-direct {p0, v0, p2, v3, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 108
    .line 109
    .line 110
    new-instance p2, Landroid/graphics/Canvas;

    .line 111
    .line 112
    invoke-direct {p2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 113
    .line 114
    .line 115
    const/4 v0, 0x0

    .line 116
    invoke-virtual {p2, p1, v0, p0, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 117
    .line 118
    .line 119
    return-object v1
.end method
