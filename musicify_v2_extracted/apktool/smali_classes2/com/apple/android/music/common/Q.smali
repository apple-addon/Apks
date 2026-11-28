.class public final synthetic Lcom/apple/android/music/common/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
