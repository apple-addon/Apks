.class public final Lj$/util/stream/e8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;
.implements Lj$/util/Spliterator;


# instance fields
.field public final a:Lj$/util/Spliterator;

.field public final b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public c:Z

.field public d:I

.field public final e:Ljava/util/function/Predicate;

.field public f:Ljava/lang/Object;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Lj$/util/Spliterator;Lj$/util/stream/e8;I)V
    .locals 0

    iput p3, p0, Lj$/util/stream/e8;->g:I

    .line 678
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p3, 0x1

    .line 668
    iput-boolean p3, p0, Lj$/util/stream/e8;->c:Z

    .line 679
    iput-object p1, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    .line 680
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 681
    iget-object p1, p2, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p1, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 729
    iget-object p1, p2, Lj$/util/stream/e8;->e:Ljava/util/function/Predicate;

    iput-object p1, p0, Lj$/util/stream/e8;->e:Ljava/util/function/Predicate;

    return-void
.end method

.method public constructor <init>(Lj$/util/Spliterator;Ljava/util/function/Predicate;I)V
    .locals 0

    iput p3, p0, Lj$/util/stream/e8;->g:I

    .line 672
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p3, 0x1

    .line 668
    iput-boolean p3, p0, Lj$/util/stream/e8;->c:Z

    .line 673
    iput-object p1, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    .line 675
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 724
    iput-object p2, p0, Lj$/util/stream/e8;->e:Ljava/util/function/Predicate;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 713
    iget v0, p0, Lj$/util/stream/e8;->d:I

    if-nez v0, :cond_1

    iget-object v0, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 734
    iget v0, p0, Lj$/util/stream/e8;->d:I

    add-int/lit8 v0, v0, 0x1

    and-int/lit8 v0, v0, 0x3f

    iput v0, p0, Lj$/util/stream/e8;->d:I

    .line 735
    iput-object p1, p0, Lj$/util/stream/e8;->f:Ljava/lang/Object;

    return-void
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 0
    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->d(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Lj$/util/concurrent/s;

    move-result-object p1

    return-object p1
.end method

.method public final b()Lj$/util/Spliterator;
    .locals 3

    .line 708
    iget-object v0, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    invoke-interface {v0}, Lj$/util/Spliterator;->trySplit()Lj$/util/Spliterator;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 709
    iget v1, p0, Lj$/util/stream/e8;->g:I

    packed-switch v1, :pswitch_data_0

    .line 776
    new-instance v1, Lj$/util/stream/e8;

    const/4 v2, 0x1

    .line 744
    invoke-direct {v1, v0, p0, v2}, Lj$/util/stream/e8;-><init>(Lj$/util/Spliterator;Lj$/util/stream/e8;I)V

    goto :goto_0

    .line 818
    :pswitch_0
    new-instance v1, Lj$/util/stream/e8;

    const/4 v2, 0x0

    .line 786
    invoke-direct {v1, v0, p0, v2}, Lj$/util/stream/e8;-><init>(Lj$/util/Spliterator;Lj$/util/stream/e8;I)V

    :goto_0
    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final characteristics()I
    .locals 1

    .line 692
    iget-object v0, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    invoke-interface {v0}, Lj$/util/Spliterator;->characteristics()I

    move-result v0

    and-int/lit16 v0, v0, -0x4041

    return v0
.end method

.method public final estimateSize()J
    .locals 2

    .line 686
    iget-object v0, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    invoke-interface {v0}, Lj$/util/Spliterator;->estimateSize()J

    move-result-wide v0

    return-wide v0
.end method

.method public forEachRemaining(Ljava/util/function/Consumer;)V
    .locals 1

    .line 326
    :cond_0
    invoke-interface {p0, p1}, Lj$/util/Spliterator;->tryAdvance(Ljava/util/function/Consumer;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void
.end method

.method public final getComparator()Ljava/util/Comparator;
    .locals 1

    .line 702
    iget-object v0, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    invoke-interface {v0}, Lj$/util/Spliterator;->getComparator()Ljava/util/Comparator;

    move-result-object v0

    return-object v0
.end method

.method public final getExactSizeIfKnown()J
    .locals 2

    .line 697
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final synthetic hasCharacteristics(I)Z
    .locals 0

    .line 0
    invoke-static {p0, p1}, Lj$/com/android/tools/r8/a;->s(Lj$/util/Spliterator;I)Z

    move-result p1

    return p1
.end method

.method public final tryAdvance(Ljava/util/function/Consumer;)Z
    .locals 6

    iget v0, p0, Lj$/util/stream/e8;->g:I

    packed-switch v0, :pswitch_data_0

    .line 750
    iget-boolean v0, p0, Lj$/util/stream/e8;->c:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 751
    invoke-virtual {p0}, Lj$/util/stream/e8;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    .line 752
    invoke-interface {v0, p0}, Lj$/util/Spliterator;->tryAdvance(Ljava/util/function/Consumer;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj$/util/stream/e8;->e:Ljava/util/function/Predicate;

    iget-object v2, p0, Lj$/util/stream/e8;->f:Ljava/lang/Object;

    .line 753
    invoke-interface {v0, v2}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 754
    iget-object v0, p0, Lj$/util/stream/e8;->f:Ljava/lang/Object;

    invoke-interface {p1, v0}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :cond_1
    const/4 p1, 0x0

    .line 759
    iput-boolean p1, p0, Lj$/util/stream/e8;->c:Z

    if-nez v0, :cond_2

    .line 763
    iget-object v0, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_2
    const/4 v1, 0x0

    :goto_0
    return v1

    .line 791
    :pswitch_0
    iget-boolean v0, p0, Lj$/util/stream/e8;->c:Z

    iget-object v1, p0, Lj$/util/stream/e8;->a:Lj$/util/Spliterator;

    if-eqz v0, :cond_5

    const/4 v0, 0x0

    .line 792
    iput-boolean v0, p0, Lj$/util/stream/e8;->c:Z

    .line 795
    :goto_1
    invoke-interface {v1, p0}, Lj$/util/Spliterator;->tryAdvance(Ljava/util/function/Consumer;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    .line 796
    invoke-virtual {p0}, Lj$/util/stream/e8;->a()Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, p0, Lj$/util/stream/e8;->e:Ljava/util/function/Predicate;

    iget-object v5, p0, Lj$/util/stream/e8;->f:Ljava/lang/Object;

    .line 797
    invoke-interface {v4, v5}, Ljava/util/function/Predicate;->test(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    if-eqz v2, :cond_6

    if-eqz v0, :cond_4

    .line 806
    iget-object v0, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 807
    :cond_4
    iget-object v0, p0, Lj$/util/stream/e8;->f:Ljava/lang/Object;

    invoke-interface {p1, v0}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    goto :goto_2

    .line 812
    :cond_5
    invoke-interface {v1, p1}, Lj$/util/Spliterator;->tryAdvance(Ljava/util/function/Consumer;)Z

    move-result v2

    :cond_6
    :goto_2
    return v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public trySplit()Lj$/util/Spliterator;
    .locals 1

    iget v0, p0, Lj$/util/stream/e8;->g:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lj$/util/stream/e8;->b()Lj$/util/Spliterator;

    move-result-object v0

    return-object v0

    .line 771
    :pswitch_0
    iget-object v0, p0, Lj$/util/stream/e8;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lj$/util/stream/e8;->b()Lj$/util/Spliterator;

    move-result-object v0

    :goto_0
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
