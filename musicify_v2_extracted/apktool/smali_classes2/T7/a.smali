.class public final LT7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ll6/c;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LT7/a;->a:I

    .line 5
    .line 6
    const-class v0, LT7/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v0, "-"

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, "-0.75-2.0"

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, LT7/a;->b:Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LT7/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Landroid/graphics/Bitmap;Lj6/g;)Landroid/graphics/Bitmap;
    .locals 2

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
    iget p0, p0, LT7/a;->a:I

    .line 32
    .line 33
    const/16 v1, 0x1a4

    .line 34
    .line 35
    if-lt p0, v1, :cond_2

    .line 36
    .line 37
    const/high16 p0, 0x42000000    # 32.0f

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/high16 p0, 0x41400000    # 12.0f

    .line 41
    .line 42
    :goto_2
    int-to-float v0, v0

    .line 43
    div-float v1, v0, p0

    .line 44
    .line 45
    int-to-float p2, p2

    .line 46
    div-float p0, p2, p0

    .line 47
    .line 48
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const/4 p1, -0x1

    .line 53
    const/high16 v1, 0x3f400000    # 0.75f

    .line 54
    .line 55
    invoke-static {p0, p1, v1}, Lcom/apple/android/music/utils/l0;->a(Landroid/graphics/Bitmap;IF)V

    .line 56
    .line 57
    .line 58
    const/high16 p1, 0x40000000    # 2.0f

    .line 59
    .line 60
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/l0;->b(Landroid/graphics/Bitmap;F)V

    .line 61
    .line 62
    .line 63
    sget-object p1, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 64
    .line 65
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const/16 v1, 0x19

    .line 69
    .line 70
    invoke-static {p1, p0, v1}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1, v0, p2}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 82
    .line 83
    .line 84
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-object p2
.end method
