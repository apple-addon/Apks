.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

.field public final synthetic b:Ln7/a$a;

.field public final synthetic c:I

.field public final synthetic d:LX/d;

.field public final synthetic e:Z

.field public final synthetic f:Loi/l;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ln7/a$a;ILX/d;ZLoi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->b:Ln7/a$a;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->d:LX/d;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->f:Loi/l;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->g:I

    .line 17
    .line 18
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
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->g:I

    .line 12
    .line 13
    or-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->b:Ln7/a$a;

    .line 20
    .line 21
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->e:Z

    .line 22
    .line 23
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->f:Loi/l;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 26
    .line 27
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->c:I

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/j0;->d:LX/d;

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->s1(Ln7/a$a;ILX/d;ZLoi/l;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
