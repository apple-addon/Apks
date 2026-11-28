.class public final synthetic Lcom/apple/android/music/collection2/fragment/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:LN8/d;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Album;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/d;Lcom/apple/android/music/mediaapi/models/Album;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/f;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/f;->b:LN8/d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/f;->c:Lcom/apple/android/music/mediaapi/models/Album;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget p2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/f;->b:LN8/d;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/f;->c:Lcom/apple/android/music/mediaapi/models/Album;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/f;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1, p1, p2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->t1(LN8/d;Lcom/apple/android/music/mediaapi/models/Album;Lz0/n;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
