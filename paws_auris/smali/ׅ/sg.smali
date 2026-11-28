.class public final Lׅ/sg;
.super Lׅ/yp;
.source "_"


# instance fields
.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/sg;->x:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lׅ/yp;-><init>(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public B()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/sg;->x:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/yp;->B()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/yp;->А:Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    invoke-static {v0}, Lׅ/yk;->В(Ljava/nio/ByteBuffer;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Lׅ/hh0;

    .line 20
    .line 21
    const/16 v1, 0x3ef

    .line 22
    .line 23
    const-string v2, "Received text is no valid utf8 string!"

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Lׅ/hh0;-><init>(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
