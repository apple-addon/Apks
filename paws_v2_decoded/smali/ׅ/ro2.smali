.class public final Lׅ/ro2;
.super Lׅ/iy1;
.source "_"


# instance fields
.field public final A:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public final X:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public final А:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public final Х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public final х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ro2;->А:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ro2;->A:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ro2;->х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/ro2;->Х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ro2;->X:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final H(Lׅ/rp2;Ljava/lang/Thread;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ro2;->А:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Lׅ/rp2;Lׅ/rp2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ro2;->A:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final P(Lׅ/aq2;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ro2;->X:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, Lׅ/iz1;->у(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Lׅ/aq2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final Р(Lׅ/aq2;Lׅ/en2;Lׅ/en2;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ro2;->Х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, Lׅ/iz1;->у(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Lׅ/aq2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final р(Lׅ/aq2;Lׅ/rp2;Lׅ/rp2;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ro2;->х:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, Lׅ/iz1;->у(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Lׅ/aq2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
