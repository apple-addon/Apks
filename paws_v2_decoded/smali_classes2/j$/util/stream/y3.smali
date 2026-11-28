.class public final Lj$/util/stream/y3;
.super Lj$/util/stream/p3;
.source "SourceFile"


# instance fields
.field public final synthetic h:Ljava/util/function/DoubleBinaryOperator;

.field public final synthetic i:D


# direct methods
.method public constructor <init>(Lj$/util/stream/s6;Ljava/util/function/DoubleBinaryOperator;D)V
    .locals 0

    .line 899
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 658
    iput-object p2, p0, Lj$/util/stream/y3;->h:Ljava/util/function/DoubleBinaryOperator;

    iput-wide p3, p0, Lj$/util/stream/y3;->i:D

    return-void
.end method


# virtual methods
.method public final A0()Lj$/util/stream/k4;
    .locals 4

    .line 661
    new-instance v0, Lj$/util/stream/t3;

    iget-wide v1, p0, Lj$/util/stream/y3;->i:D

    iget-object v3, p0, Lj$/util/stream/y3;->h:Ljava/util/function/DoubleBinaryOperator;

    invoke-direct {v0, v1, v2, v3}, Lj$/util/stream/t3;-><init>(DLjava/util/function/DoubleBinaryOperator;)V

    return-object v0
.end method
