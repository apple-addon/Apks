.class public final synthetic LJ4/i1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/io/Serializable;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, LJ4/i1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p1, p0, LJ4/i1;->b:Ljava/io/Serializable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/i1;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/o1$c;

    .line 6
    .line 7
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 8
    .line 9
    invoke-virtual {v0}, LJ4/m4;->s()Lz3/w;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, LJ4/i1;->b:Ljava/io/Serializable;

    .line 14
    .line 15
    check-cast p0, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onMediaItemTransition(Lz3/w;I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/g0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LJ4/i1;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/i1;->b:Ljava/io/Serializable;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->I(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/g0;Lcom/airbnb/epoxy/l$a;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
