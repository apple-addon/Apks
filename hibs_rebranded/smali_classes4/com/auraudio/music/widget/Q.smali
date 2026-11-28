.class public Lcom/auraudio/music/widget/Q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final w:I = 0x13

.field public static final x:I = 0x10

.field public static final y:I = 0x11


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/Activity;

.field public c:LP6/A;

.field public d:Landroid/view/View;

.field public e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public j:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public k:Landroid/widget/Button;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:I

.field public o:Landroid/widget/ImageButton;

.field public p:LP6/A;

.field public q:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

.field public r:LP6/s1;

.field public s:Ljava/io/File;

.field public t:Ljava/io/File;

.field public u:Ljava/io/File;

.field public v:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/widget/Q;->n:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->A()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic Y(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/widget/Q;->Y(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->U(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->X(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->R(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->Q(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->T(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/widget/Q;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->S(Z)V

    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/widget/Q;Landroid/widget/EditText;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/widget/Q;->Z(Landroid/widget/EditText;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->K(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->W(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->O(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->V(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->N(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->M(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->P(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/widget/Q;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->L(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/widget/Q;Landroid/widget/EditText;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/widget/Q;->f0(Landroid/widget/EditText;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 16
    .line 17
    const v1, 0x7f0d02ee

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->G()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->E()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 41
    .line 42
    invoke-virtual {v0}, LP6/A;->show()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->B(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->C()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->H()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->D()V

    .line 69
    .line 70
    .line 71
    :cond_0
    return-void
.end method

.method public final B(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1}, Landroid/view/Display;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    int-to-double v3, v3

    .line 26
    const-wide v5, 0x3feccccccccccccdL    # 0.9

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    mul-double v3, v3, v5

    .line 32
    .line 33
    double-to-int v3, v3

    .line 34
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v1}, Landroid/view/Display;->getHeight()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    int-to-double v1, v1

    .line 48
    const-wide v3, 0x3fe999999999999aL    # 0.8

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    mul-double v1, v1, v3

    .line 54
    .line 55
    double-to-int v1, v1

    .line 56
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method

.method public final C()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "icon"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/io/File;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, "/icon"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->l:Ljava/lang/String;

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, "/HiByMusic"

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->m:Ljava/lang/String;

    .line 84
    .line 85
    return-void
.end method

.method public final D()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->o:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->k:Landroid/widget/Button;

    .line 28
    .line 29
    const/16 v1, 0x44

    .line 30
    .line 31
    const/16 v2, 0x4d

    .line 32
    .line 33
    const/16 v3, 0xff

    .line 34
    .line 35
    const/16 v4, 0x12

    .line 36
    .line 37
    invoke-static {v3, v4, v1, v2}, Landroid/graphics/Color;->argb(IIII)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/widget/Q;->i0(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 45
    .line 46
    new-instance v1, Lcom/auraudio/music/widget/Q$b;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/Q$b;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final E()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/I;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/I;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/widget/J;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/J;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/widget/K;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/K;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/widget/L;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/L;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->k:Landroid/widget/Button;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/widget/M;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/M;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final F(Landroid/view/View;)V
    .locals 6

    .line 1
    const v0, 0x7f0a01e7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0a01cc

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    const v2, 0x7f0a01f3

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const v3, 0x7f0a040d

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Landroid/widget/ImageView;

    .line 40
    .line 41
    const v4, 0x7f0a040a

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Landroid/widget/ImageView;

    .line 49
    .line 50
    const v5, 0x7f0a0401

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/ImageView;

    .line 58
    .line 59
    new-instance v5, Lcom/auraudio/music/widget/Q$e;

    .line 60
    .line 61
    invoke-direct {v5, p0, v3}, Lcom/auraudio/music/widget/Q$e;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/ImageView;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Lcom/auraudio/music/widget/Q$f;

    .line 68
    .line 69
    invoke-direct {v3, p0, v4}, Lcom/auraudio/music/widget/Q$f;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/ImageView;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 73
    .line 74
    .line 75
    new-instance v3, Lcom/auraudio/music/widget/Q$g;

    .line 76
    .line 77
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/widget/Q$g;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/ImageView;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    new-instance p1, Lcom/auraudio/music/widget/E;

    .line 84
    .line 85
    invoke-direct {p1, p0}, Lcom/auraudio/music/widget/E;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    new-instance p1, Lcom/auraudio/music/widget/F;

    .line 92
    .line 93
    invoke-direct {p1, p0}, Lcom/auraudio/music/widget/F;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    new-instance p1, Lcom/auraudio/music/widget/G;

    .line 100
    .line 101
    invoke-direct {p1, p0}, Lcom/auraudio/music/widget/G;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final G()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a07d2

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/widget/N;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/N;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 21
    .line 22
    const v1, 0x7f0a094a

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f130776

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 48
    .line 49
    const v1, 0x7f0a03e9

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/ImageButton;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->o:Landroid/widget/ImageButton;

    .line 59
    .line 60
    new-instance v1, Lcom/auraudio/music/widget/O;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/O;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 69
    .line 70
    const v1, 0x7f0a09cb

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 80
    .line 81
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->t(Landroid/widget/ImageView;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 87
    .line 88
    const v1, 0x7f0a09d0

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->f:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 100
    .line 101
    const v1, 0x7f0a09d2

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 113
    .line 114
    const v1, 0x7f0a09cc

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 126
    .line 127
    const v1, 0x7f0a09cd

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 137
    .line 138
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 139
    .line 140
    const v1, 0x7f0a0120

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Landroid/widget/Button;

    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->k:Landroid/widget/Button;

    .line 150
    .line 151
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_0

    .line 156
    .line 157
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_0

    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 168
    .line 169
    const v1, 0x7f0a09ca

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 177
    .line 178
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->d:Landroid/view/View;

    .line 179
    .line 180
    const v2, 0x7f0a09d1

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 188
    .line 189
    const/4 v2, 0x0

    .line 190
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 194
    .line 195
    .line 196
    iget-object v3, p0, Lcom/auraudio/music/widget/Q;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 197
    .line 198
    const/4 v4, 0x1

    .line 199
    invoke-virtual {v3, v4, v2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->e(ZZ)V

    .line 200
    .line 201
    .line 202
    new-instance v2, Lcom/auraudio/music/widget/P;

    .line 203
    .line 204
    invoke-direct {v2, p0}, Lcom/auraudio/music/widget/P;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 208
    .line 209
    .line 210
    new-instance v0, Lcom/auraudio/music/widget/B;

    .line 211
    .line 212
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/B;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 216
    .line 217
    .line 218
    :cond_0
    return-void
.end method

.method public final H()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->z()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->x()V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/widgets/a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/widgets/a;-><init>(Landroid/app/Activity;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/a;->y()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isThirdPartyUser()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 30
    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public final I(Landroid/view/View;)V
    .locals 7

    .line 1
    const v0, 0x7f0a01e7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0a01f3

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHibyProduct()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductAP200()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    :cond_0
    const/16 v2, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    const v2, 0x7f0a040a

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Landroid/widget/ImageView;

    .line 40
    .line 41
    const v4, 0x7f0804c3

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 45
    .line 46
    .line 47
    const v3, 0x7f0a0943

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Landroid/widget/TextView;

    .line 55
    .line 56
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const v5, 0x7f130514

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    const v3, 0x7f0a040d

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Landroid/widget/ImageView;

    .line 80
    .line 81
    const v5, 0x7f0804b0

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 85
    .line 86
    .line 87
    const v4, 0x7f0a0963

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Landroid/widget/TextView;

    .line 95
    .line 96
    iget-object v5, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 97
    .line 98
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    const v6, 0x7f130513

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-eqz v4, :cond_2

    .line 117
    .line 118
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Landroid/widget/ImageView;

    .line 123
    .line 124
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Landroid/widget/ImageView;

    .line 129
    .line 130
    new-instance v2, Lcom/auraudio/music/widget/Q$i;

    .line 131
    .line 132
    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/widget/Q$i;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/ImageView;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 136
    .line 137
    .line 138
    new-instance v2, Lcom/auraudio/music/widget/Q$j;

    .line 139
    .line 140
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/widget/Q$j;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/ImageView;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 144
    .line 145
    .line 146
    :cond_2
    new-instance p1, Lcom/auraudio/music/widget/C;

    .line 147
    .line 148
    invoke-direct {p1, p0}, Lcom/auraudio/music/widget/C;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 152
    .line 153
    .line 154
    new-instance p1, Lcom/auraudio/music/widget/D;

    .line 155
    .line 156
    invoke-direct {p1, p0}, Lcom/auraudio/music/widget/D;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public final J(LP6/A;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a02bf

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/EditText;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 15
    .line 16
    const v2, 0x7f13026b

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const v3, 0x7f13077d

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v2, 0x7f0a0923

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iget-object v2, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 58
    .line 59
    iget-object v3, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 60
    .line 61
    new-instance v4, Lcom/auraudio/music/widget/Q$k;

    .line 62
    .line 63
    const/16 v5, 0x14

    .line 64
    .line 65
    invoke-direct {v4, p0, v0, v5, v1}, Lcom/auraudio/music/widget/Q$k;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/EditText;ILandroid/widget/TextView;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/widget/A;

    .line 81
    .line 82
    invoke-direct {v1, p1}, Lcom/auraudio/music/widget/A;-><init>(LP6/A;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Lcom/auraudio/music/widget/H;

    .line 89
    .line 90
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/widget/H;-><init>(Lcom/auraudio/music/widget/Q;Landroid/widget/EditText;LP6/A;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final synthetic K(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->k0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic L(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->l0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic M(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->n0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic N(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic O(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->a0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic P(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->p0(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 6
    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic Q(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->p0(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 6
    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic R(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->p0(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 6
    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic S(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic T(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic U(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->b0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic V(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->c0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic W(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->e0()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 5
    .line 6
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic X(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->d0()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 5
    .line 6
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic Z(Landroid/widget/EditText;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const p3, 0x7f13077c

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q;->o0(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public final a0()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->logout(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/auraudio/music/widget/Q$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/Q$a;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final b0()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/dingfang/bills/OrderListActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c0()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isThirdPartyUser()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->w()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lcom/auraudio/music/widget/Q;->q:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->h0()V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->q:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getPwd()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->SendRightsTransfer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 58
    .line 59
    const-class v2, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 60
    .line 61
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 65
    .line 66
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 67
    .line 68
    .line 69
    :goto_0
    return-void
.end method

.method public final d0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->isLogin()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->g0(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v0, "usericon"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->g0(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final e0()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "/HiByMusic"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->m:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 29
    .line 30
    const-string v1, "icon"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    new-instance v0, Ljava/io/File;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, "/icon"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_1

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 77
    .line 78
    .line 79
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->l:Ljava/lang/String;

    .line 84
    .line 85
    new-instance v0, Landroid/content/Intent;

    .line 86
    .line 87
    const-string v1, "android.media.action.IMAGE_CAPTURE"

    .line 88
    .line 89
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 93
    .line 94
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->isLogin()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    const-string v2, "/"

    .line 103
    .line 104
    if-eqz v1, :cond_2

    .line 105
    .line 106
    new-instance v1, Ljava/io/File;

    .line 107
    .line 108
    new-instance v3, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->m:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 122
    .line 123
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getemailname(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    const-string v4, "cache.jpg"

    .line 139
    .line 140
    invoke-direct {v1, v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iput-object v1, p0, Lcom/auraudio/music/widget/Q;->t:Ljava/io/File;

    .line 144
    .line 145
    new-instance v1, Ljava/io/File;

    .line 146
    .line 147
    new-instance v3, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->l:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-nez v2, :cond_3

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_2
    new-instance v1, Ljava/io/File;

    .line 178
    .line 179
    new-instance v3, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->m:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v4, "/usericon.jpg"

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    iput-object v1, p0, Lcom/auraudio/music/widget/Q;->t:Ljava/io/File;

    .line 202
    .line 203
    new-instance v1, Ljava/io/File;

    .line 204
    .line 205
    new-instance v3, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    iget-object v4, p0, Lcom/auraudio/music/widget/Q;->l:Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-nez v2, :cond_3

    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 232
    .line 233
    .line 234
    :cond_3
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/widget/Q;->u()Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_4

    .line 239
    .line 240
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->t:Ljava/io/File;

    .line 241
    .line 242
    invoke-virtual {p0, v1}, Lcom/auraudio/music/widget/Q;->y(Ljava/io/File;)Landroid/net/Uri;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    iput-object v1, p0, Lcom/auraudio/music/widget/Q;->v:Landroid/net/Uri;

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :catch_0
    move-exception v0

    .line 250
    goto :goto_2

    .line 251
    :cond_4
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->t:Ljava/io/File;

    .line 252
    .line 253
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    iput-object v1, p0, Lcom/auraudio/music/widget/Q;->v:Landroid/net/Uri;

    .line 258
    .line 259
    :goto_1
    const-string v1, "output"

    .line 260
    .line 261
    iget-object v2, p0, Lcom/auraudio/music/widget/Q;->v:Landroid/net/Uri;

    .line 262
    .line 263
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 264
    .line 265
    .line 266
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 267
    .line 268
    const/16 v2, 0x13

    .line 269
    .line 270
    invoke-virtual {v1, v0, v2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 271
    .line 272
    .line 273
    goto :goto_3

    .line 274
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 275
    .line 276
    .line 277
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 278
    .line 279
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 280
    .line 281
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    const v2, 0x7f130481

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    :goto_3
    return-void
.end method

.method public final f0(Landroid/widget/EditText;I)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->q0(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-le v2, p2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    if-le v0, p2, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move p2, v0

    .line 40
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-le p2, v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    :cond_2
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setSelection(I)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public g0(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "android.intent.action.PICK"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    const-string v0, "image/*"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const v1, 0x7f1305e9

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1, v0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 39
    .line 40
    const/16 v1, 0x10

    .line 41
    .line 42
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final h0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->q:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/Q$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/Q$d;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->setUserRightsTransferListener(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public i0(Landroid/view/View;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/widget/Q$c;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/widget/Q$c;-><init>(Lcom/auraudio/music/widget/Q;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public j0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final k0()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5f

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 20
    .line 21
    const v1, 0x7f0d00c8

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 28
    .line 29
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f130151

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 48
    .line 49
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->F(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 57
    .line 58
    invoke-virtual {v0}, LP6/A;->show()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final l0()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5f

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 20
    .line 21
    const v1, 0x7f0d00c8

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 28
    .line 29
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 32
    .line 33
    const v2, 0x7f13014f

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 44
    .line 45
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->I(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->p:LP6/A;

    .line 53
    .line 54
    invoke-virtual {v0}, LP6/A;->show()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final m0()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    const v1, 0x7f0d00c9

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/Q;->J(LP6/A;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LP6/A;->show()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final n0()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/widget/Q;->n:I

    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 7
    .line 8
    const-class v2, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/widget/Q$l;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/Q$l;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->update(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final p0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setSex(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "tag-n debug 3-23 change sex "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/widget/Q$h;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/Q$h;-><init>(Lcom/auraudio/music/widget/Q;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->update(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final q0(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;
        }
    .end annotation

    .line 1
    const-string v0, "[\\\\:|\"*\\[\\]<>/\uff1f?]"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final t(Landroid/widget/ImageView;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 6
    .line 7
    const/high16 v2, 0x42380000    # 46.0f

    .line 8
    .line 9
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 22
    .line 23
    const v0, 0x7f080304

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final u()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->r:LP6/s1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final w()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->r:LP6/s1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LP6/s1;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 8
    .line 9
    const v2, 0x7f140154

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/widget/Q;->r:LP6/s1;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->r:LP6/s1;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->c:LP6/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y(Ljava/io/File;)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "com.auraudio.music.fileProvider"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Landroidx/core/content/FileProvider;->h(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
