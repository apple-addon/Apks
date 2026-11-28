.class public final Lׅ/zw;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public A:Lׅ/ax;

.field public final B:Lׅ/bx;

.field public X:Lׅ/ax;


# direct methods
.method public constructor <init>(Lׅ/bx;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zw;->B:Lׅ/bx;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/zw;->A:Lׅ/ax;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ax;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/zw;->B:Lׅ/bx;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lׅ/ax;-><init>(Lׅ/bx;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/zw;->A:Lׅ/ax;

    .line 13
    .line 14
    new-instance v0, Lׅ/ax;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Lׅ/ax;-><init>(Lׅ/bx;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lׅ/zw;->X:Lׅ/ax;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/zw;->A:Lׅ/ax;

    .line 22
    .line 23
    iget-boolean v1, v0, Lׅ/ax;->X:Z

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    iput v3, v0, Lׅ/ax;->A:I

    .line 30
    .line 31
    iput-boolean v2, v0, Lׅ/ax;->X:Z

    .line 32
    .line 33
    iget-object v1, p0, Lׅ/zw;->X:Lׅ/ax;

    .line 34
    .line 35
    iput-boolean v3, v1, Lׅ/ax;->X:Z

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    iget-object v1, p0, Lׅ/zw;->X:Lׅ/ax;

    .line 39
    .line 40
    iput v3, v1, Lׅ/ax;->A:I

    .line 41
    .line 42
    iput-boolean v2, v1, Lׅ/ax;->X:Z

    .line 43
    .line 44
    iput-boolean v3, v0, Lׅ/ax;->X:Z

    .line 45
    .line 46
    return-object v1
.end method
