.class public final Lׅ/k70;
.super Lׅ/m70;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/s2;

.field public final synthetic B:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic А:Lׅ/u2;

.field public final synthetic В:Lׅ/h90;

.field public final synthetic х:Landroidx/fragment/app/B;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/B;Lׅ/h90;Ljava/util/concurrent/atomic/AtomicReference;Lׅ/u2;Lׅ/s2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/k70;->х:Landroidx/fragment/app/B;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/k70;->В:Lׅ/h90;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/k70;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/k70;->А:Lׅ/u2;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/k70;->A:Lׅ/s2;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "fragment_"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/k70;->х:Landroidx/fragment/app/B;

    .line 9
    .line 10
    iget-object v2, v1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, "_rq#"

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v2, v1, Landroidx/fragment/app/B;->s1:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v2, p0, Lׅ/k70;->В:Lׅ/h90;

    .line 34
    .line 35
    invoke-interface {v2}, Lׅ/h90;->apply()Lׅ/b3;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, Lׅ/k70;->А:Lׅ/u2;

    .line 40
    .line 41
    iget-object v4, p0, Lׅ/k70;->A:Lׅ/s2;

    .line 42
    .line 43
    invoke-virtual {v2, v0, v1, v3, v4}, Lׅ/b3;->A(Ljava/lang/String;Lׅ/qk0;Lׅ/u2;Lׅ/s2;)Lׅ/y2;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lׅ/k70;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
