.class public final Lj$/util/stream/z5;
.super Lj$/util/stream/v4;
.source "SourceFile"


# instance fields
.field public final s:Z

.field public final t:Ljava/util/Comparator;


# direct methods
.method public constructor <init>(Lj$/util/stream/x4;)V
    .locals 2

    .line 111
    sget v0, Lj$/util/stream/r6;->q:I

    sget v1, Lj$/util/stream/r6;->o:I

    or-int/2addr v0, v1

    .line 94
    invoke-direct {p0, p1, v0}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    const/4 p1, 0x1

    .line 113
    iput-boolean p1, p0, Lj$/util/stream/z5;->s:Z

    .line 357
    sget-object p1, Lj$/util/e;->INSTANCE:Lj$/util/e;

    .line 117
    iput-object p1, p0, Lj$/util/stream/z5;->t:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>(Lj$/util/stream/x4;Ljava/util/Comparator;)V
    .locals 2

    .line 126
    sget v0, Lj$/util/stream/r6;->q:I

    sget v1, Lj$/util/stream/r6;->p:I

    or-int/2addr v0, v1

    .line 94
    invoke-direct {p0, p1, v0}, Lj$/util/stream/a;-><init>(Lj$/util/stream/a;I)V

    const/4 p1, 0x0

    .line 128
    iput-boolean p1, p0, Lj$/util/stream/z5;->s:Z

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    iput-object p2, p0, Lj$/util/stream/z5;->t:Ljava/util/Comparator;

    return-void
.end method


# virtual methods
.method public final J0(Lj$/util/stream/p3;Lj$/util/Spliterator;Ljava/util/function/IntFunction;)Lj$/util/stream/z1;
    .locals 2

    .line 152
    sget-object v0, Lj$/util/stream/r6;->SORTED:Lj$/util/stream/r6;

    move-object v1, p1

    check-cast v1, Lj$/util/stream/a;

    .line 509
    iget v1, v1, Lj$/util/stream/a;->m:I

    .line 152
    invoke-virtual {v0, v1}, Lj$/util/stream/r6;->l(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lj$/util/stream/z5;->s:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 153
    invoke-virtual {p1, p2, v0, p3}, Lj$/util/stream/p3;->k0(Lj$/util/Spliterator;ZLjava/util/function/IntFunction;)Lj$/util/stream/z1;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x1

    .line 157
    invoke-virtual {p1, p2, v0, p3}, Lj$/util/stream/p3;->k0(Lj$/util/Spliterator;ZLjava/util/function/IntFunction;)Lj$/util/stream/z1;

    move-result-object p1

    invoke-interface {p1, p3}, Lj$/util/stream/z1;->l(Ljava/util/function/IntFunction;)[Ljava/lang/Object;

    move-result-object p1

    .line 160
    iget-object p2, p0, Lj$/util/stream/z5;->t:Ljava/util/Comparator;

    invoke-static {p1, p2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 148
    new-instance p2, Lj$/util/stream/d2;

    invoke-direct {p2, p1}, Lj$/util/stream/d2;-><init>([Ljava/lang/Object;)V

    return-object p2
.end method

.method public final M0(ILj$/util/stream/e5;)Lj$/util/stream/e5;
    .locals 1

    .line 219
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    sget-object v0, Lj$/util/stream/r6;->SORTED:Lj$/util/stream/r6;

    invoke-virtual {v0, p1}, Lj$/util/stream/r6;->l(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lj$/util/stream/z5;->s:Z

    if-eqz v0, :cond_0

    return-object p2

    .line 140
    :cond_0
    sget-object v0, Lj$/util/stream/r6;->SIZED:Lj$/util/stream/r6;

    invoke-virtual {v0, p1}, Lj$/util/stream/r6;->l(I)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 141
    new-instance p1, Lj$/util/stream/e6;

    iget-object v0, p0, Lj$/util/stream/z5;->t:Ljava/util/Comparator;

    .line 348
    invoke-direct {p1, p2, v0}, Lj$/util/stream/s5;-><init>(Lj$/util/stream/e5;Ljava/util/Comparator;)V

    return-object p1

    .line 143
    :cond_1
    new-instance p1, Lj$/util/stream/a6;

    iget-object v0, p0, Lj$/util/stream/z5;->t:Ljava/util/Comparator;

    .line 388
    invoke-direct {p1, p2, v0}, Lj$/util/stream/s5;-><init>(Lj$/util/stream/e5;Ljava/util/Comparator;)V

    return-object p1
.end method
