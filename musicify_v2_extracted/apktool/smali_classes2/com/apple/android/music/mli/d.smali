.class public final synthetic Lcom/apple/android/music/mli/d;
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
    iput-object p1, p0, Lcom/apple/android/music/mli/d;->a:Lcom/apple/android/music/mli/MLIFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/mli/d;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/d;->a:Lcom/apple/android/music/mli/MLIFragment;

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
    const/4 v1, 0x1

    .line 12
    invoke-static {v1}, Lja/Y;->t(Z)V

    .line 13
    .line 14
    .line 15
    const/4 v3, -0x1

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/mli/d;->b:Ljava/lang/String;

    .line 17
    .line 18
    if-ne p2, v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p2, p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->sendCloseButtonClickNotification(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p2, p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->sendCloseButtonClickNotification(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method
