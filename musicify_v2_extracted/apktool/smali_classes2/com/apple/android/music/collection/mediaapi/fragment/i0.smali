.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/l;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;LO0/i;Ljava/lang/String;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->d:Loi/l;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->e:I

    .line 12
    .line 13
    or-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->d:Loi/l;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i0;->b:LO0/i;

    .line 26
    .line 27
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->v1(LO0/i;Ljava/lang/String;Loi/l;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
