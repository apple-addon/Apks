.class public final Lj$/util/stream/s;
.super Lj$/util/stream/v;
.source "SourceFile"


# instance fields
.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Lj$/util/stream/a;II)V
    .locals 0

    iput p3, p0, Lj$/util/stream/s;->s:I

    invoke-direct {p0, p1, p2}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    return-void
.end method


# virtual methods
.method public final M0(ILj$/util/stream/e5;)Lj$/util/stream/e5;
    .locals 1

    iget p1, p0, Lj$/util/stream/s;->s:I

    packed-switch p1, :pswitch_data_0

    .line 203
    new-instance p1, Lj$/util/stream/b1;

    .line 203
    invoke-direct {p1, p2}, Lj$/util/stream/a5;-><init>(Lj$/util/stream/e5;)V

    return-object p1

    .line 221
    :pswitch_0
    new-instance p1, Lj$/util/stream/s0;

    const/4 v0, 0x1

    .line 221
    invoke-direct {p1, v0, p2}, Lj$/util/stream/s0;-><init>(ILj$/util/stream/e5;)V

    return-object p1

    :pswitch_1
    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
