.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/Q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;


# direct methods
.method public synthetic constructor <init>(Loi/l;ZLcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->a:Loi/l;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->b:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    sget-object p1, Lq7/l;->SELECT_ALL:Lq7/l;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p1, Lq7/l;->DESELECT_ALL:Lq7/l;

    .line 16
    .line 17
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->a:Loi/l;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
