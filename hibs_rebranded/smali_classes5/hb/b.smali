.class public Lhb/b;
.super Lhb/t$k;
.source "SourceFile"


# direct methods
.method public constructor <init>([LLb/C;)V
    .locals 3

    .line 7
    invoke-direct {p0}, Lhb/t$k;-><init>()V

    .line 8
    array-length v0, p1

    iput v0, p0, Lhb/t$k;->a:I

    .line 9
    array-length v0, p1

    new-array v0, v0, [Lhb/t$l;

    iput-object v0, p0, Lhb/t$k;->b:[Lhb/t$l;

    const/4 v0, 0x0

    .line 10
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    .line 11
    iget-object v1, p0, Lhb/t$k;->b:[Lhb/t$l;

    new-instance v2, Lhb/t$l;

    invoke-direct {v2}, Lhb/t$l;-><init>()V

    aput-object v2, v1, v0

    .line 12
    iget-object v1, p0, Lhb/t$k;->b:[Lhb/t$l;

    aget-object v1, v1, v0

    aget-object v2, p1, v0

    iput-object v2, v1, Lhb/t$l;->a:Lgb/l$b;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>([Ldb/y;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lhb/t$k;-><init>()V

    .line 2
    array-length v0, p1

    iput v0, p0, Lhb/t$k;->a:I

    .line 3
    array-length v0, p1

    new-array v0, v0, [Lhb/t$l;

    iput-object v0, p0, Lhb/t$k;->b:[Lhb/t$l;

    const/4 v0, 0x0

    .line 4
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    .line 5
    iget-object v1, p0, Lhb/t$k;->b:[Lhb/t$l;

    new-instance v2, Lhb/t$l;

    invoke-direct {v2}, Lhb/t$l;-><init>()V

    aput-object v2, v1, v0

    .line 6
    iget-object v1, p0, Lhb/t$k;->b:[Lhb/t$l;

    aget-object v1, v1, v0

    aget-object v2, p1, v0

    const-class v3, Lgb/l$b;

    invoke-interface {v2, v3}, Ldb/y;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgb/l$b;

    iput-object v2, v1, Lhb/t$l;->a:Lgb/l$b;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
