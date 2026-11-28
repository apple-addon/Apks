.class public final Lׅ/qw;
.super Lׅ/di0;
.source "_"


# instance fields
.field public final K:Ljava/lang/Object;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/qw;->y:I

    .line 2
    .line 3
    invoke-direct {p0}, Lׅ/en0;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lׅ/qw;->K:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final А(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qw;->y:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/qw;->K:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/xg0;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lׅ/xg0;->А(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lׅ/qw;->K:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lׅ/pw;

    .line 17
    .line 18
    invoke-interface {p1}, Lׅ/pw;->dispose()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
