.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lai/f;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lz0/T;LH0/h;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->e:Lai/f;

    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lq7/k;ILoi/a;I)V
    .locals 0

    .line 2
    const/4 p5, 0x0

    iput p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->d:Ljava/lang/Object;

    iput p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->b:I

    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->e:Lai/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->e:Lai/f;

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->a:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lz0/n;

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->b:I

    .line 20
    .line 21
    or-int/lit8 p0, p0, 0x1

    .line 22
    .line 23
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    check-cast v2, LH0/h;

    .line 28
    .line 29
    check-cast v1, LO0/i;

    .line 30
    .line 31
    check-cast v0, Lz0/T;

    .line 32
    .line 33
    invoke-static {v1, v0, v2, p1, p0}, Li0/g;->a(LO0/i;Lz0/T;LH0/h;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    move-object v4, p1

    .line 40
    check-cast v4, Lz0/n;

    .line 41
    .line 42
    check-cast p2, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 48
    .line 49
    const/16 p1, 0x181

    .line 50
    .line 51
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    check-cast v0, Lq7/k;

    .line 56
    .line 57
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;->b:I

    .line 58
    .line 59
    move-object v3, v2

    .line 60
    check-cast v3, Loi/a;

    .line 61
    .line 62
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 63
    .line 64
    move-object v2, v1

    .line 65
    move-object v1, v0

    .line 66
    move-object v0, v2

    .line 67
    move v2, p0

    .line 68
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->t1(Lq7/k;ILoi/a;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
