.class public final Lcom/apple/android/music/commerce/fragments/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/fragments/b;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/LinearLayout;

.field public final synthetic b:Landroid/widget/LinearLayout$LayoutParams;

.field public final synthetic c:Landroid/widget/LinearLayout$LayoutParams;

.field public final synthetic d:Lcom/apple/android/music/commerce/fragments/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/b;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout$LayoutParams;Landroid/widget/LinearLayout$LayoutParams;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$b;->d:Lcom/apple/android/music/commerce/fragments/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/b$b;->a:Landroid/widget/LinearLayout;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/commerce/fragments/b$b;->b:Landroid/widget/LinearLayout$LayoutParams;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/commerce/fragments/b$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/commerce/fragments/b$b;->a:Landroid/widget/LinearLayout;

    .line 5
    .line 6
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v4

    .line 10
    if-ge v2, v4, :cond_2

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 17
    .line 18
    invoke-virtual {v4}, Landroid/widget/TextView;->getLineCount()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-le v4, v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$b;->d:Lcom/apple/android/music/commerce/fragments/b;

    .line 28
    .line 29
    iget-object v4, p0, Lcom/apple/android/music/commerce/fragments/b$b;->b:Landroid/widget/LinearLayout$LayoutParams;

    .line 30
    .line 31
    invoke-virtual {v3}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_0

    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v5, 0x7f0705a5

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    float-to-int v1, v1

    .line 49
    invoke-virtual {v4, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-virtual {v4, v1, v1, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 54
    .line 55
    .line 56
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/b$b;->c:Landroid/widget/LinearLayout$LayoutParams;

    .line 57
    .line 58
    invoke-virtual {v2, v3, p0}, Lcom/apple/android/music/commerce/fragments/b;->d1(Landroid/widget/LinearLayout;Landroid/widget/LinearLayout$LayoutParams;)V

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :cond_1
    add-int/2addr v2, v0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return v0
.end method
