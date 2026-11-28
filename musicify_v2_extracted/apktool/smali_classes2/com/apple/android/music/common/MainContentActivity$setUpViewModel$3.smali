.class public final Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$3;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/MainContentActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Lkc/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/MainContentActivity$setUpViewModel$3",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "Lkc/a;",
        "payload",
        "",
        "onUpdate",
        "(Lkc/a;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$3;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkc/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$3;->onUpdate(Lkc/a;)V

    return-void
.end method

.method public onUpdate(Lkc/a;)V
    .locals 6

    if-eqz p1, :cond_5

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity$setUpViewModel$3;->this$0:Lcom/apple/android/music/common/MainContentActivity;

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/MainContentActivity;->q1:Lq8/V;

    if-eqz v0, :cond_5

    .line 4
    iget-object v0, v0, Lq8/V;->X:Lq8/yf;

    iget-object v1, v0, Lq8/yf;->g0:Lcom/apple/android/music/common/views/AutosizeTextView;

    const-string v2, "headerPageTitle"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v2, "headerPageSubtitle"

    iget-object v3, v0, Lq8/yf;->e0:Lcom/apple/android/music/common/views/AutosizeTextView;

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v2, "headerPageSwitch"

    iget-object v4, v0, Lq8/yf;->f0:Landroidx/appcompat/widget/SwitchCompat;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v2, p1, Lkc/a;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v2, 0x0

    .line 9
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    const v5, 0x7f06010f

    .line 10
    invoke-virtual {p0, v5}, Landroid/content/Context;->getColor(I)I

    move-result v5

    .line 11
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 12
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 13
    iget-object v1, p1, Lkc/a;->b:Ljava/lang/String;

    .line 14
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    iget-boolean v1, p1, Lkc/a;->c:Z

    const/16 v5, 0x8

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move v1, v5

    .line 16
    :goto_0
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    iget v1, p1, Lkc/a;->d:I

    .line 18
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 19
    iget-boolean v1, p1, Lkc/a;->e:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    move v2, v5

    .line 20
    :goto_1
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 21
    iget-boolean v1, p1, Lkc/a;->f:Z

    .line 22
    invoke-virtual {v4, v1}, Landroidx/appcompat/widget/SwitchCompat;->setChecked(Z)V

    .line 23
    iget-boolean v1, p1, Lkc/a;->f:Z

    .line 24
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/MainContentActivity;->k1(Z)V

    .line 25
    :cond_2
    const-string v1, "headerPageLayout"

    iget-object v0, v0, Lq8/yf;->d0:Landroid/widget/RelativeLayout;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    if-eqz v1, :cond_4

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 27
    iget p1, p1, Lkc/a;->g:I

    .line 28
    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 30
    new-instance p1, Lcom/apple/android/music/common/d0;

    invoke-direct {p1, p0}, Lcom/apple/android/music/common/d0;-><init>(Lcom/apple/android/music/common/MainContentActivity;)V

    invoke-virtual {v4, p1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 31
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 32
    invoke-static {}, Lja/Y;->f()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const/16 v0, 0x35

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    .line 33
    :cond_3
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/v;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/v;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    .line 34
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    return-void
.end method
