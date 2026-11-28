.class public final synthetic Lcom/apple/android/music/collection2/fragment/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/collection2/fragment/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/e;->d:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/e;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget p0, p0, Lcom/apple/android/music/collection2/fragment/e;->a:I

    .line 9
    .line 10
    check-cast p1, Lz0/n;

    .line 11
    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    check-cast v1, Loi/a;

    .line 27
    .line 28
    check-cast v0, LO0/i$a;

    .line 29
    .line 30
    invoke-static {v0, v2, v1, p1, p0}, Lk8/f2;->a(LO0/i$a;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    check-cast v2, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 43
    .line 44
    check-cast v1, Loi/l;

    .line 45
    .line 46
    invoke-static {v0, v2, v1, p1, p0}, Lk8/W0;->b(Ljava/lang/String;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;Loi/l;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_1
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 53
    .line 54
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    check-cast v2, LN8/d;

    .line 59
    .line 60
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 61
    .line 62
    check-cast v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 63
    .line 64
    invoke-virtual {v0, v2, v1, p1, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->t1(LN8/d;Lcom/apple/android/music/mediaapi/models/Album;Lz0/n;I)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
