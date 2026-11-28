.class public final Lׅ/rm1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/LinkedHashMap;

.field public final B:Lׅ/fg1;

.field public X:Z

.field public x:Z

.field public final А:Lׅ/ec0;

.field public final В:Lׅ/sm1;

.field public Х:Landroid/os/Bundle;

.field public х:Z


# direct methods
.method public constructor <init>(Lׅ/sm1;Lׅ/fg1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rm1;->В:Lׅ/sm1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/rm1;->B:Lׅ/fg1;

    .line 7
    .line 8
    new-instance p1, Lׅ/ec0;

    .line 9
    .line 10
    const/16 p2, 0xe

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lׅ/ec0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/rm1;->А:Lׅ/ec0;

    .line 16
    .line 17
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/rm1;->A:Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, Lׅ/rm1;->x:Z

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/rm1;->В:Lׅ/sm1;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/sk0;

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/sk0;->А:Lׅ/jk0;

    .line 10
    .line 11
    sget-object v2, Lׅ/jk0;->A:Lׅ/jk0;

    .line 12
    .line 13
    if-ne v1, v2, :cond_1

    .line 14
    .line 15
    iget-boolean v1, p0, Lׅ/rm1;->х:Z

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/rm1;->B:Lׅ/fg1;

    .line 20
    .line 21
    invoke-virtual {v1}, Lׅ/fg1;->invoke()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lׅ/qm1;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lׅ/qm1;-><init>(Lׅ/rm1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lׅ/kk0;->В(Lׅ/pk0;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lׅ/rm1;->х:Z

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v1, "SavedStateRegistry was already attached."

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "Restarter must be created only during owner\'s initialization stage"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method
