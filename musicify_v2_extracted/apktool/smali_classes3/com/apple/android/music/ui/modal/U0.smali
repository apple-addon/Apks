.class public final Lcom/apple/android/music/ui/modal/U0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/ui/modal/U0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/U0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/ui/modal/U0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/U0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lp1/r0;

    .line 9
    .line 10
    iget-object p0, p0, Lp1/r0;->b:Lp1/t0;

    .line 11
    .line 12
    invoke-virtual {p0}, Lp1/t0;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/U0;->b:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lp1/a1;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
