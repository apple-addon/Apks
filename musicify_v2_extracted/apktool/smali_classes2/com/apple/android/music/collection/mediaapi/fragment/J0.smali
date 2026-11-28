.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lai/f;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->c:Lai/f;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lj8/c;Loi/a;Loi/a;I)V
    .locals 0

    .line 2
    const/4 p4, 0x1

    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->c:Lai/f;

    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->c:Lai/f;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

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
    const/4 p0, 0x1

    .line 20
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v2, Loi/a;

    .line 25
    .line 26
    check-cast v1, Loi/a;

    .line 27
    .line 28
    check-cast v0, Lj8/c;

    .line 29
    .line 30
    invoke-static {v0, v2, v1, p1, p0}, Lk8/k1;->c(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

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
    move-result v4

    .line 42
    check-cast p2, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/A1;

    .line 51
    .line 52
    move-object v7, v2

    .line 53
    check-cast v7, Loi/l;

    .line 54
    .line 55
    move-object v5, v1

    .line 56
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/collection/mediaapi/fragment/A1;-><init>(ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;Loi/l;Z)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    check-cast v0, LNj/G;

    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-static {v0, p1, p1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
