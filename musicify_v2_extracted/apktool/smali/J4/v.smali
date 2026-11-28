.class public final synthetic LJ4/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/v;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/v;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/v;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LJ4/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/v;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 9
    .line 10
    iget-object p0, p0, LJ4/v;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LVe/l;

    .line 13
    .line 14
    invoke-static {v0, p0}, Lcom/google/firebase/messaging/FirebaseMessaging;->e(Lcom/google/firebase/messaging/FirebaseMessaging;LVe/l;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LJ4/v;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lq8/zb;

    .line 21
    .line 22
    iget-object v1, v0, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object p0, p0, LJ4/v;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a:Ljava/lang/Integer;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->b:Ljava/lang/Integer;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a(Lq8/zb;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void

    .line 46
    :pswitch_1
    iget-object v0, p0, LJ4/v;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, LJ4/G2;

    .line 49
    .line 50
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 51
    .line 52
    iget-object p0, p0, LJ4/v;->c:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, LJ4/q2$e;

    .line 55
    .line 56
    new-instance v1, LJ4/w1;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-static {v1}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v2, 0x1

    .line 66
    const/high16 v3, -0x80000000

    .line 67
    .line 68
    invoke-virtual {v0, p0, v3, v2, v1}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :pswitch_2
    iget-object v0, p0, LJ4/v;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, LC3/o;

    .line 75
    .line 76
    iget-object p0, p0, LJ4/v;->c:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, LJ4/x$a;

    .line 79
    .line 80
    invoke-interface {v0, p0}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
