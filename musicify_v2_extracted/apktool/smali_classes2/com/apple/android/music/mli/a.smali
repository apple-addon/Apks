.class public final synthetic Lcom/apple/android/music/mli/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mli/MLIFragment;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mli/MLIFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mli/a;->a:Lcom/apple/android/music/mli/MLIFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/mli/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/a;->a:Lcom/apple/android/music/mli/MLIFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mli/MLIViewModel;->setCloseButtonWithAlert(Z)V

    .line 9
    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/mli/a;->b:Ljava/lang/String;

    .line 13
    .line 14
    if-ne p2, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2, p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->sendCloseButtonClickNotification(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2, p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->sendCloseButtonClickNotification(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method
