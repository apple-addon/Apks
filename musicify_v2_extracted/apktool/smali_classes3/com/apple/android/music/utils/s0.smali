.class public final Lcom/apple/android/music/utils/s0;
.super LRc/f;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# static fields
.field public static final d:F


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/content/res/Configuration;->densityDpi:I

    .line 16
    .line 17
    const/16 v1, 0x1a4

    .line 18
    .line 19
    if-lt v0, v1, :cond_0

    .line 20
    .line 21
    const/high16 v0, 0x42000000    # 32.0f

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/high16 v0, 0x41400000    # 12.0f

    .line 25
    .line 26
    :goto_0
    sput v0, Lcom/apple/android/music/utils/s0;->d:F

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, LRc/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "com.apple.android.music.utils.s0"

    .line 5
    .line 6
    const-string v1, "."

    .line 7
    .line 8
    invoke-static {v0, v1}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const-string p1, "Dark"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string p1, "Light"

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/utils/s0;->b:Ljava/lang/String;

    .line 27
    .line 28
    sget-object v0, LIc/f;->a:Ljava/nio/charset/Charset;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/utils/s0;->c:[B

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final b(Ljava/security/MessageDigest;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/s0;->c:[B

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(LLc/b;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    int-to-float p0, p3

    .line 2
    sget p1, Lcom/apple/android/music/utils/s0;->d:F

    .line 3
    .line 4
    div-float p3, p0, p1

    .line 5
    .line 6
    int-to-float p4, p4

    .line 7
    div-float p1, p4, p1

    .line 8
    .line 9
    invoke-static {p2, p3, p1}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, -0x1

    .line 14
    const p3, 0x3f666666    # 0.9f

    .line 15
    .line 16
    .line 17
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/utils/l0;->a(Landroid/graphics/Bitmap;IF)V

    .line 18
    .line 19
    .line 20
    const/high16 p2, 0x40400000    # 3.0f

    .line 21
    .line 22
    invoke-static {p1, p2}, Lcom/apple/android/music/utils/l0;->b(Landroid/graphics/Bitmap;F)V

    .line 23
    .line 24
    .line 25
    sget-object p2, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 26
    .line 27
    const-string p3, "inputBitmap"

    .line 28
    .line 29
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/16 p3, 0x19

    .line 33
    .line 34
    invoke-static {p2, p1, p3}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {p2, p0, p4}, Lcom/apple/android/music/utils/l0;->d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/utils/s0;

    .line 2
    .line 3
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/s0;->b:Ljava/lang/String;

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
