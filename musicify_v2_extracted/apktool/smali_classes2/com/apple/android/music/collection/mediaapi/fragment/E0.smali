.class public final Lcom/apple/android/music/collection/mediaapi/fragment/E0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lp1/Q;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E0;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/D0;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Landroidx/fragment/app/o;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
