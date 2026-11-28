.class public final Lcom/apple/android/music/utils/k0;
.super LRc/f;
.source "MusicApp"


# instance fields
.field public final b:Z

.field public final c:Ljava/lang/String;

.field public final d:[B


# direct methods
.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, LRc/f;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "Dark"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v0, "Light"

    .line 10
    .line 11
    :goto_0
    const-string v1, "com.apple.android.music.utils.ImageBlurTransformation."

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/utils/k0;->c:Ljava/lang/String;

    .line 18
    .line 19
    iput-boolean p1, p0, Lcom/apple/android/music/utils/k0;->b:Z

    .line 20
    .line 21
    sget-object p1, LIc/f;->a:Ljava/nio/charset/Charset;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/utils/k0;->d:[B

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(Ljava/security/MessageDigest;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/k0;->d:[B

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(LLc/b;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    int-to-float p1, p3

    .line 2
    const/high16 p3, 0x41600000    # 14.0f

    .line 3
    .line 4
    div-float v0, p1, p3

    .line 5
    .line 6
    int-to-float p4, p4

    .line 7
    div-float p3, p4, p3

    .line 8
    .line 9
    invoke-static {p2, v0, p3}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget-boolean p0, p0, Lcom/apple/android/music/utils/k0;->b:Z

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/high16 p3, -0x1000000

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, -0x1

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/high16 p0, 0x3f000000    # 0.5f

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/high16 p0, 0x3e800000    # 0.25f

    .line 27
    .line 28
    :goto_1
    invoke-static {p2, p3, p0}, Lcom/apple/android/music/utils/l0;->a(Landroid/graphics/Bitmap;IF)V

    .line 29
    .line 30
    .line 31
    const/high16 p0, 0x40400000    # 3.0f

    .line 32
    .line 33
    invoke-static {p2, p0}, Lcom/apple/android/music/utils/l0;->b(Landroid/graphics/Bitmap;F)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 37
    .line 38
    const-string p3, "inputBitmap"

    .line 39
    .line 40
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/16 p3, 0x14

    .line 44
    .line 45
    invoke-static {p0, p2, p3}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0, p1, p4}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/utils/k0;

    .line 2
    .line 3
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/k0;->c:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/16 v0, 0x11

    .line 8
    .line 9
    invoke-static {p0, v0}, Led/l;->g(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
