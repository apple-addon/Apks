.class public final Lׅ/o20;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/l20;


# instance fields
.field public final synthetic A:Lׅ/p20;

.field public B:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lׅ/p20;Ljava/lang/ref/WeakReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o20;->A:Lׅ/p20;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A(Lׅ/j01;ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hd;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/o20;->A:Lׅ/p20;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/p20;->B()Lׅ/hd;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lׅ/jd;->A(Lׅ/j01;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final execute(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hd;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/o20;->A:Lׅ/p20;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/p20;->B()Lׅ/hd;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/jd;->execute(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final А(Lׅ/j01;ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hd;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/o20;->A:Lׅ/p20;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/p20;->B()Lׅ/hd;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lׅ/o20;->B:Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lׅ/jd;->А(Lׅ/j01;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
