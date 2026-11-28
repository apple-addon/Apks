.class public final synthetic LX3/w;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static bridge synthetic a(Ljava/lang/String;Landroid/content/Intent;)Ljava/io/Serializable;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 2
    .line 3
    invoke-virtual {p1, p0, v0}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static bridge synthetic b(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/Choreographer;->postVsyncCallback(Landroid/view/Choreographer$VsyncCallback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
