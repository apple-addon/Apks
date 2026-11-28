.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->c:Loi/l;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;I)V
    .locals 0

    .line 2
    const/4 p4, 0x1

    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->c:Loi/l;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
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
    const/4 p2, 0x1

    .line 18
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->c:Loi/l;

    .line 23
    .line 24
    check-cast p0, LU5/x;

    .line 25
    .line 26
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 27
    .line 28
    check-cast v0, LQ7/e;

    .line 29
    .line 30
    invoke-static {v0, p0, v1, p1, p2}, Lcom/apple/android/music/library3/v0;->e(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    check-cast p2, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/z1;

    .line 51
    .line 52
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;->c:Loi/l;

    .line 53
    .line 54
    move-object v4, v1

    .line 55
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/collection/mediaapi/fragment/z1;-><init>(ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;Loi/l;Z)V

    .line 59
    .line 60
    .line 61
    const/4 p0, 0x3

    .line 62
    check-cast v0, LNj/G;

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-static {v0, p1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
