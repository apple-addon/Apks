.class public LP6/J;
.super Landroid/app/Dialog;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/view/Window;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/J;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/J;->b(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setContentView(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LP6/J;->b:Landroid/view/Window;

    .line 13
    .line 14
    const v0, 0x7f06040f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LP6/J;->b:Landroid/view/Window;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, LP6/J;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-float v0, v0

    .line 33
    const v1, 0x3f7851ec    # 0.97f

    .line 34
    .line 35
    .line 36
    iput v1, p1, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 37
    .line 38
    const v1, 0x3f333333    # 0.7f

    .line 39
    .line 40
    .line 41
    iput v1, p1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 42
    .line 43
    float-to-int v0, v0

    .line 44
    iput v0, p1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 45
    .line 46
    iget-object p1, p0, LP6/J;->b:Landroid/view/Window;

    .line 47
    .line 48
    const/4 v0, 0x4

    .line 49
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public c(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LP6/J;->b:Landroid/view/Window;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 12
    .line 13
    return-void
.end method

.method public d(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/J;->b:Landroid/view/Window;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
