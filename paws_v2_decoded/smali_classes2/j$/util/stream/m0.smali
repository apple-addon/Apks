.class public final Lj$/util/stream/m0;
.super Lj$/util/stream/n0;
.source "SourceFile"


# instance fields
.field public final b:Ljava/util/function/Consumer;


# direct methods
.method public constructor <init>(Ljava/util/function/Consumer;Z)V
    .locals 0

    .line 177
    invoke-direct {p0, p2}, Lj$/util/stream/n0;-><init>(Z)V

    .line 178
    iput-object p1, p0, Lj$/util/stream/m0;->b:Ljava/util/function/Consumer;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 183
    iget-object v0, p0, Lj$/util/stream/m0;->b:Ljava/util/function/Consumer;

    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method public final f(Lj$/util/stream/a;Lj$/util/Spliterator;)Ljava/lang/Object;
    .locals 1

    .line 474
    invoke-virtual {p1, p0}, Lj$/util/stream/a;->C0(Lj$/util/stream/e5;)Lj$/util/stream/e5;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Lj$/util/stream/a;->g0(Lj$/util/Spliterator;Lj$/util/stream/e5;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final bridge synthetic get()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final bridge synthetic j(Lj$/util/stream/p3;Lj$/util/Spliterator;)Ljava/lang/Object;
    .locals 0

    .line 173
    invoke-virtual {p0, p1, p2}, Lj$/util/stream/n0;->a(Lj$/util/stream/p3;Lj$/util/Spliterator;)V

    const/4 p1, 0x0

    return-object p1
.end method
