.class public final synthetic Lcom/apple/android/music/commerce/fragments/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/L;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/L;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/L;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lg0/b;

    .line 9
    .line 10
    iget-object p0, v0, Lg0/b;->h:Landroid/view/ActionMode;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/ActionMode;->finish()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 19
    .line 20
    sget p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->p(Z)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->getRemoveButtonForUrl(Ljava/lang/String;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    const/4 v2, 0x2

    .line 48
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->u1(ILandroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->getCreateButtonForUrl(Ljava/lang/String;)Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->u1(ILandroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 67
    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    const/16 v0, 0x8

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    return-void

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
