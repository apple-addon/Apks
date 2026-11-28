.class public final Lj$/util/stream/t0;
.super Lj$/util/stream/g1;
.source "SourceFile"


# instance fields
.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Lj$/util/stream/a;II)V
    .locals 0

    iput p3, p0, Lj$/util/stream/t0;->s:I

    invoke-direct {p0, p1, p2}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    return-void
.end method


# virtual methods
.method public final M0(ILj$/util/stream/e5;)Lj$/util/stream/e5;
    .locals 1

    iget p1, p0, Lj$/util/stream/t0;->s:I

    packed-switch p1, :pswitch_data_0

    return-object p2

    .line 206
    :pswitch_0
    new-instance p1, Lj$/util/stream/s0;

    const/4 v0, 0x0

    .line 206
    invoke-direct {p1, v0, p2}, Lj$/util/stream/s0;-><init>(ILj$/util/stream/e5;)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
