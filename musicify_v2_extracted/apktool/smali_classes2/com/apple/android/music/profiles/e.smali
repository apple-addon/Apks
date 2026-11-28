.class public final synthetic Lcom/apple/android/music/profiles/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;
.implements Lcom/airbnb/epoxy/e0;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/io/Serializable;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/r;Ljava/io/Serializable;Ljava/io/Serializable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/e;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/profiles/e;->a:Ljava/io/Serializable;

    iput-object p3, p0, Lcom/apple/android/music/profiles/e;->c:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/profiles/e;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/profiles/e;->c:Ljava/io/Serializable;

    iput-object p3, p0, Lcom/apple/android/music/profiles/e;->a:Ljava/io/Serializable;

    return-void
.end method


# virtual methods
.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/a0;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/profiles/e;->b:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/profiles/e;->c:Ljava/io/Serializable;

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/profiles/e;->a:Ljava/io/Serializable;

    .line 18
    .line 19
    move-object v1, p0

    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    move v5, p3

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->l(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    new-instance p1, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string p2, "intent_key_is_from_top_songs"

    .line 11
    .line 12
    const/4 p4, 0x1

    .line 13
    invoke-virtual {p1, p2, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/profiles/e;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p2, Lcom/apple/android/music/common/t0;

    .line 19
    .line 20
    iget-object p4, p0, Lcom/apple/android/music/profiles/e;->c:Ljava/io/Serializable;

    .line 21
    .line 22
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/profiles/e;->a:Ljava/io/Serializable;

    .line 25
    .line 26
    check-cast p0, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p2, p4, p3, p0, p1}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/L;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/profiles/e;->b:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/profiles/e;->a:Ljava/io/Serializable;

    .line 13
    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/profiles/e;->c:Ljava/io/Serializable;

    .line 18
    .line 19
    move-object v2, p0

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    move v5, p3

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->c(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
