.class public final synthetic Lbb/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbb/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lbb/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lbb/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lbb/g;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->h(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, Lbb/g;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/social/lightidentity/a;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/social/lightidentity/a;->d:LSb/s1;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const v0, 0x7f1409ba

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    const-string v1, "android.hardware.camera.any"

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    const/4 v1, 0x1

    .line 48
    if-ne p0, v1, :cond_0

    .line 49
    .line 50
    const p0, 0x7f030022

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const p0, 0x7f030023

    .line 55
    .line 56
    .line 57
    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p1, v0, p0}, LSb/s1;->b(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
