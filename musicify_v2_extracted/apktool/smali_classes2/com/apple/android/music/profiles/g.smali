.class public final synthetic Lcom/apple/android/music/profiles/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/profiles/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles/g;->b:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/profiles/g;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/profiles/g;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/s1;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/profiles/g;->b:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 11
    .line 12
    iget-object p2, p0, Lcom/apple/android/music/profiles/g;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-ne p3, v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/profiles/g;->c:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p1, p0, p2}, Lcom/apple/android/music/profiles/X;->onConfigureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Lcom/apple/android/music/profiles/X;->onAddToCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {p1, p2}, Lcom/apple/android/music/profiles/X;->onLogItemDurationOnScreen(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p1, p0}, Lcom/apple/android/music/profiles/X;->onRemoveFromCurrentlyVisibleIds(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :pswitch_0
    move-object v3, p1

    .line 42
    check-cast v3, Lcom/apple/android/music/s1;

    .line 43
    .line 44
    move-object v4, p2

    .line 45
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/music/profiles/g;->b:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/apple/android/music/profiles/g;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/profiles/g;->c:Ljava/lang/String;

    .line 52
    .line 53
    move v5, p3

    .line 54
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->w(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
