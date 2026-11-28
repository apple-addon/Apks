.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/t1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LNj/G;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;LNj/G;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->b:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/u1;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->d:Loi/l;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->c:LNj/G;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/t1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 20
    .line 21
    invoke-direct {v1, v3, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/u1;-><init>(LNj/G;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/l;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/c0;->a(Landroidx/fragment/app/o;ILoi/a;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
