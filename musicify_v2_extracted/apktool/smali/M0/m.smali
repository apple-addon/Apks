.class public final synthetic LM0/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LM0/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LM0/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LM0/m;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LM0/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 7
    .line 8
    iget-object v0, p0, LM0/m;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 11
    .line 12
    iget-object p0, p0, LM0/m;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroidx/lifecycle/H;

    .line 15
    .line 16
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->i(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    iget-object v0, p0, LM0/m;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Loi/l;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LM0/m;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Loi/l;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
