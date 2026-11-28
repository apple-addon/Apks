.class public final synthetic Lcom/apple/android/music/settings2/fragment/E;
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
    iput p2, p0, Lcom/apple/android/music/settings2/fragment/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/E;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/E;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/settings2/fragment/E;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getArguments$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    const-string v0, "intent_key_filter_by_entity"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/A;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-interface {p0}, Lo7/A;->b()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void

    .line 31
    :pswitch_0
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->s1()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
