.class public final synthetic Lcom/apple/android/music/common/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/common/MainActivity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/common/MainActivity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/S;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/S;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/S;->c:Lcom/apple/android/music/common/MainActivity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/S;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/common/S;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 12

    .line 1
    sget v0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/S;->a:Ljava/lang/String;

    .line 7
    .line 8
    :goto_0
    move-object v8, v1

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/S;->b:Ljava/lang/String;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :goto_1
    if-ne p2, v0, :cond_1

    .line 14
    .line 15
    const-string v1, "ok"

    .line 16
    .line 17
    :goto_2
    move-object v10, v1

    .line 18
    goto :goto_3

    .line 19
    :cond_1
    const-string v1, "dismiss"

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :goto_3
    iget-object v2, p0, Lcom/apple/android/music/common/S;->c:Lcom/apple/android/music/common/MainActivity;

    .line 23
    .line 24
    if-ne p2, v0, :cond_2

    .line 25
    .line 26
    iget-object p2, v2, Lcom/apple/android/music/common/MainActivity;->g1:Landroidx/lifecycle/d0;

    .line 27
    .line 28
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 35
    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-static {p2}, Lja/Y;->t(Z)V

    .line 39
    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_2
    if-eqz p1, :cond_3

    .line 48
    .line 49
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_4
    const-string p1, "OK"

    .line 53
    .line 54
    const-string p2, "Cancel"

    .line 55
    .line 56
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    iget-object v5, p0, Lcom/apple/android/music/common/S;->d:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v6, p0, Lcom/apple/android/music/common/S;->e:Ljava/lang/String;

    .line 63
    .line 64
    const-string v3, "UnmatchedConfirmation"

    .line 65
    .line 66
    const-string v4, "OkCancel"

    .line 67
    .line 68
    const/4 v9, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    invoke-static/range {v2 .. v11}, Lcom/apple/android/music/metrics/b;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
