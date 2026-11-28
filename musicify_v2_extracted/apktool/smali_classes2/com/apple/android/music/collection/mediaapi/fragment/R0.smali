.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:Z

.field public final synthetic c:Loi/l;

.field public final synthetic d:LNj/G;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Loi/l;

.field public final synthetic j:Loi/l;

.field public final synthetic k:Loi/l;

.field public final synthetic l:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;ZLoi/l;LNj/G;ZZILoi/l;Loi/l;Loi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->d:LNj/G;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->f:Z

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->g:I

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->k:Loi/l;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->l:Loi/a;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 10
    .line 11
    const p1, 0x30d80031

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result v12

    .line 18
    iget-object v9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->k:Loi/l;

    .line 19
    .line 20
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->l:Loi/a;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->b:Z

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->c:Loi/l;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->d:LNj/G;

    .line 29
    .line 30
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->e:Z

    .line 31
    .line 32
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->f:Z

    .line 33
    .line 34
    iget v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->g:I

    .line 35
    .line 36
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->h:Loi/l;

    .line 37
    .line 38
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/R0;->j:Loi/l;

    .line 39
    .line 40
    invoke-virtual/range {v0 .. v12}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->w1(ZLoi/l;LNj/G;ZZILoi/l;Loi/l;Loi/l;Loi/a;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
