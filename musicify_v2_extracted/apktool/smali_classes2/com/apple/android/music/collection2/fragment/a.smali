.class public final synthetic Lcom/apple/android/music/collection2/fragment/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/fragment/a;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/a;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/collection2/fragment/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/a;->b:Lcom/apple/android/music/common/fragment/a;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/a;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/a;->b:Lcom/apple/android/music/common/fragment/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/a;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/collection2/fragment/a;->a:I

    .line 8
    .line 9
    check-cast p1, Lz0/n;

    .line 10
    .line 11
    check-cast p2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    packed-switch p0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v2, LO4/H;

    .line 25
    .line 26
    check-cast v1, LF7/p;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 29
    .line 30
    invoke-virtual {v0, v2, v1, p1, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->h1(LO4/H;LF7/p;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 37
    .line 38
    const/4 p0, 0x7

    .line 39
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    check-cast v2, Lmh/w;

    .line 44
    .line 45
    check-cast v1, LRb/d;

    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 48
    .line 49
    invoke-virtual {v0, v2, v1, p1, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->x1(Lmh/w;LRb/d;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
