.class public final synthetic Lcom/apple/android/music/commerce/fragments/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroid/view/Window;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;IILandroid/view/Window;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/a;->a:Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/a;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/commerce/fragments/a;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/commerce/fragments/a;->d:Landroid/view/Window;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/commerce/fragments/a;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/a;->a:Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 32
    .line 33
    iget v1, p0, Lcom/apple/android/music/commerce/fragments/a;->b:I

    .line 34
    .line 35
    sub-int v0, v1, v0

    .line 36
    .line 37
    iget v2, p0, Lcom/apple/android/music/commerce/fragments/a;->c:I

    .line 38
    .line 39
    add-int/2addr v0, v2

    .line 40
    iget-object v3, p0, Lcom/apple/android/music/commerce/fragments/a;->d:Landroid/view/Window;

    .line 41
    .line 42
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/a;->e:I

    .line 43
    .line 44
    if-lt v0, v1, :cond_2

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 51
    .line 52
    const/4 v1, -0x1

    .line 53
    if-eq v0, v1, :cond_3

    .line 54
    .line 55
    invoke-virtual {v3, p0, v1}, Landroid/view/Window;->setLayout(II)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v3}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 64
    .line 65
    if-eq v0, v2, :cond_3

    .line 66
    .line 67
    invoke-virtual {v3, p0, v2}, Landroid/view/Window;->setLayout(II)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method
