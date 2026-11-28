.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/lang/String;Loi/l;Loi/l;Loi/l;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->e:Loi/l;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    const/16 p1, 0x6007

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->e:Loi/l;

    .line 18
    .line 19
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->f:Z

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->c:Loi/l;

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e0;->d:Loi/l;

    .line 28
    .line 29
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->t1(Ljava/lang/String;Loi/l;Loi/l;Loi/l;ZLz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
