.class public final synthetic LZb/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LZb/n;

.field public final synthetic b:LO0/i;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LV0/y;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic h:Z

.field public final synthetic j:Z

.field public final synthetic k:Loi/p;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LZb/n;LO0/i;ILjava/util/List;LV0/y;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLoi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZb/m;->a:LZb/n;

    .line 5
    .line 6
    iput-object p2, p0, LZb/m;->b:LO0/i;

    .line 7
    .line 8
    iput p3, p0, LZb/m;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LZb/m;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LZb/m;->e:LV0/y;

    .line 13
    .line 14
    iput-object p6, p0, LZb/m;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iput-object p7, p0, LZb/m;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    iput-boolean p8, p0, LZb/m;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, LZb/m;->j:Z

    .line 21
    .line 22
    iput-object p10, p0, LZb/m;->k:Loi/p;

    .line 23
    .line 24
    iput p11, p0, LZb/m;->l:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LZb/m;->l:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    iget-object v5, p0, LZb/m;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    iget-object v6, p0, LZb/m;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    iget-boolean v8, p0, LZb/m;->j:Z

    .line 22
    .line 23
    iget-object v9, p0, LZb/m;->k:Loi/p;

    .line 24
    .line 25
    iget-object v0, p0, LZb/m;->a:LZb/n;

    .line 26
    .line 27
    iget-object v1, p0, LZb/m;->b:LO0/i;

    .line 28
    .line 29
    iget v2, p0, LZb/m;->c:I

    .line 30
    .line 31
    iget-object v3, p0, LZb/m;->d:Ljava/util/List;

    .line 32
    .line 33
    iget-object v4, p0, LZb/m;->e:LV0/y;

    .line 34
    .line 35
    iget-boolean v7, p0, LZb/m;->h:Z

    .line 36
    .line 37
    invoke-virtual/range {v0 .. v11}, LZb/n;->b(LO0/i;ILjava/util/List;LV0/y;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLoi/p;Lz0/n;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
