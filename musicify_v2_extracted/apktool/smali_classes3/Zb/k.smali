.class public final synthetic LZb/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILNj/G;LX/d;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LZb/k;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LZb/k;->c:Ljava/lang/Object;

    iput-object p3, p0, LZb/k;->d:Ljava/lang/Object;

    iput p1, p0, LZb/k;->b:I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Loi/p;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LZb/k;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LZb/k;->c:Ljava/lang/Object;

    iput p1, p0, LZb/k;->b:I

    iput-object p2, p0, LZb/k;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LZb/k;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LZb/k;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LZb/k;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LZb/k;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 13
    .line 14
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/y0;

    .line 15
    .line 16
    check-cast v2, LX/d;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {p0, v2, v1, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/y0;-><init>(LX/d;ILkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    check-cast v0, LNj/G;

    .line 24
    .line 25
    invoke-static {v0, v3, v3, p0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast v0, Loi/p;

    .line 36
    .line 37
    check-cast v2, Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0, p0, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
