.class public Lcom/auraudio/xqrcode/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/xqrcode/a$a;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "result_type"

.field public static final b:Ljava/lang/String; = "result_data"

.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:Ljava/lang/String; = "key_layout_id"

.field public static final f:Ljava/lang/String; = "key_is_repeated"

.field public static final g:Ljava/lang/String; = "key_scan_interval"

.field public static final h:Ljava/lang/String; = "com.xuexiang.xqrcode.ui.captureactivity"

.field public static i:J = 0x5dcL

.field public static j:Lcom/auraudio/xqrcode/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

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

.method public static A(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/xqrcode/a;->j()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/xqrcode/a;->i()V

    .line 8
    .line 9
    .line 10
    :goto_0
    return-void
.end method

.method public static a(Landroid/graphics/Bitmap;)Lcom/google/zxing/Result;
    .locals 0

    .line 1
    invoke-static {p0}, Ll7/b;->a(Landroid/graphics/Bitmap;)Lcom/google/zxing/Result;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Ll7/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroid/graphics/Bitmap;Ll7/b$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll7/b;->c(Landroid/graphics/Bitmap;Ll7/b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d(Ljava/lang/String;Ll7/b$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll7/b;->d(Ljava/lang/String;Ll7/b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ll7/c;->n(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    const/16 v0, 0x190

    .line 2
    .line 3
    invoke-static {p0, v0, v0, p1}, Ll7/c;->n(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static g(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static h(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public static i()V
    .locals 3

    .line 1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li7/d;->e()Landroid/hardware/Camera;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v2, "off"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/hardware/Camera$Parameters;->setFlashMode(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public static j()V
    .locals 5

    .line 1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li7/d;->e()Landroid/hardware/Camera;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/hardware/Camera$Parameters;->getSupportedFlashModes()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    const-string v3, "torch"

    .line 24
    .line 25
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, v3}, Landroid/hardware/Camera$Parameters;->setFlashMode(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string v3, "on"

    .line 36
    .line 37
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Landroid/hardware/Camera$Parameters;->setFlashMode(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    invoke-virtual {v0, v1}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method public static k(Ljava/lang/String;)Lcom/google/zxing/Result;
    .locals 0

    .line 1
    invoke-static {p0}, Ll7/b;->e(Ljava/lang/String;)Lcom/google/zxing/Result;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/auraudio/xqrcode/a;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static m(I)Lcom/auraudio/xqrcode/ui/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/xqrcode/ui/a;->S1(I)Lcom/auraudio/xqrcode/ui/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static n(IZJ)Lcom/auraudio/xqrcode/ui/a;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/xqrcode/ui/a;->T1(IZJ)Lcom/auraudio/xqrcode/ui/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li7/d;->e()Landroid/hardware/Camera;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/hardware/Camera$Parameters;->getFlashMode()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public static p()Lcom/auraudio/xqrcode/a$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/xqrcode/a;->j:Lcom/auraudio/xqrcode/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static q()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/xqrcode/a;->o()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-lez v2, :cond_1

    .line 13
    .line 14
    const-string v2, "torch"

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    const-string v2, "on"

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 v1, 0x1

    .line 31
    :cond_1
    return v1
.end method

.method public static r(Ljava/lang/String;)Ll7/c$a;
    .locals 0

    .line 1
    invoke-static {p0}, Ll7/c;->w(Ljava/lang/String;)Ll7/c$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static s(J)V
    .locals 0

    .line 1
    sput-wide p0, Lcom/auraudio/xqrcode/a;->i:J

    .line 2
    .line 3
    return-void
.end method

.method public static t(Lcom/auraudio/xqrcode/ui/a;I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    invoke-static {p0, p1, v0, v1, v2}, Lcom/auraudio/xqrcode/a;->u(Lcom/auraudio/xqrcode/ui/a;IZJ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static u(Lcom/auraudio/xqrcode/ui/a;IZJ)V
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "key_layout_id"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    const-string p1, "key_is_repeated"

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string p1, "key_scan_interval"

    .line 23
    .line 24
    invoke-virtual {v0, p1, p3, p4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public static v(Lcom/auraudio/xqrcode/a$a;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/xqrcode/a;->j:Lcom/auraudio/xqrcode/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public static w(Landroid/app/Activity;I)V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/xqrcode/R$style;->XQRCodeTheme:I

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->P2(Landroid/app/Activity;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static x(Landroid/app/Activity;II)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->P2(Landroid/app/Activity;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static y(Landroidx/fragment/app/Fragment;I)V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/xqrcode/R$style;->XQRCodeTheme:I

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->Q2(Landroidx/fragment/app/Fragment;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static z(Landroidx/fragment/app/Fragment;II)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/xqrcode/ui/CaptureActivity;->Q2(Landroidx/fragment/app/Fragment;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
