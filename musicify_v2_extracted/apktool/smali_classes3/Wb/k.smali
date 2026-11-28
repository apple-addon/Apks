.class public final synthetic LWb/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LWb/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LWb/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LWb/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LWb/k;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LWb/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lla/d;

    .line 9
    .line 10
    iget-object v0, v0, Lla/d;->d:LBa/X;

    .line 11
    .line 12
    iget-object p0, p0, LWb/k;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, LBa/X;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, LWb/k;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Loi/l;

    .line 25
    .line 26
    iget-object p0, p0, LWb/k;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LWb/a;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
