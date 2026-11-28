.class public Lcom/apple/android/music/settings/fragment/q;
.super Lcom/apple/android/music/commerce/fragments/StorePageFragment;
.source "MusicApp"


# static fields
.field public static final synthetic Q:I


# instance fields
.field public M:Lcom/apple/android/music/commerce/SettingsDetailWebViewModel;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A1()Lcom/apple/android/music/commerce/WebViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/q;->M:Lcom/apple/android/music/commerce/SettingsDetailWebViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "store"

    .line 17
    .line 18
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "factory"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "defaultCreationExtras"

    .line 27
    .line 28
    invoke-static {v1, v2, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-class v0, Lcom/apple/android/music/commerce/SettingsDetailWebViewModel;

    .line 33
    .line 34
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/apple/android/music/commerce/SettingsDetailWebViewModel;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/q;->M:Lcom/apple/android/music/commerce/SettingsDetailWebViewModel;

    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    const-string v0, "MANAGE_SUBSCRIPTION_WEBVIEW_TITLE"

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    const-string v0, "key_page_title"

    .line 21
    .line 22
    invoke-virtual {p2, v0, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p3, "key_page_icon"

    .line 26
    .line 27
    const v0, 0x7f0804f7

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    const-string p3, "content_description"

    .line 34
    .line 35
    const v0, 0x7f140231

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    const-string p3, "toolbar_visible"

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-virtual {p2, p3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->q1(Landroid/os/Bundle;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/U;

    .line 51
    .line 52
    const/4 p3, 0x2

    .line 53
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/U;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 57
    .line 58
    if-eqz p0, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, p2}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    return-object p1
.end method

.method public final onSignInCancelled()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->onSignInCancelled()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->getByLabel(Ljava/lang/String;)Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->setActionOnClick(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/q;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setCurrentUpButton(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x1()I
    .locals 0

    .line 1
    const p0, 0x7f0d03d9

    .line 2
    .line 3
    .line 4
    return p0
.end method
