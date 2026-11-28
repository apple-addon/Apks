.class public final synthetic Lcom/apple/android/music/listennow/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/g0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/listennow/f;->a:I

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/listennow/f;->b:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/f;->a:I

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/x0;

    .line 4
    .line 5
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/f;->b:Z

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->c(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->t(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
