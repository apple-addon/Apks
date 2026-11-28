.class public final Lcom/apple/android/music/common/activity/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/p;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance p1, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;->SETTINGS_DIAGNOSTICS:Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 7
    .line 8
    const-string v1, "dialog_overlay"

    .line 9
    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/activity/p;->a:Lcom/apple/android/music/common/MainContentActivity;

    .line 14
    .line 15
    invoke-static {}, LM9/i;->a()LM9/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const-class v0, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 23
    .line 24
    invoke-static {p1, v1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;->getFragmentForRequestCode(Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;)Landroidx/fragment/app/o;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, LM9/q;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v1, v2}, LM9/q;-><init>(Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v0, p1, v1}, LM9/i;->b(Landroid/content/Context;Landroidx/fragment/app/o;Landroid/os/Bundle;LM9/q;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
