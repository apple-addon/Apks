.class public abstract LO3/m;
.super LO3/h;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final c:[LO3/p;


# direct methods
.method public constructor <init>(LO3/D;LO3/p;[LO3/p;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LO3/h;-><init>(LO3/D;LO3/p;)V

    .line 2
    iput-object p3, p0, LO3/m;->c:[LO3/p;

    return-void
.end method

.method public constructor <init>(LO3/m;[LO3/p;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LO3/h;-><init>(LO3/h;)V

    .line 4
    iput-object p2, p0, LO3/m;->c:[LO3/p;

    return-void
.end method


# virtual methods
.method public abstract A(I)Ljava/lang/reflect/Type;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public final B(I)LO3/l;
    .locals 7

    .line 1
    new-instance v6, LO3/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO3/m;->E(I)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v3, p0, LO3/h;->a:LO3/D;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LO3/m;->C(I)LO3/p;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    move-object v0, v6

    .line 14
    move-object v1, p0

    .line 15
    move v5, p1

    .line 16
    invoke-direct/range {v0 .. v5}, LO3/l;-><init>(LO3/m;LG3/j;LO3/D;LO3/p;I)V

    .line 17
    .line 18
    .line 19
    return-object v6
.end method

.method public final C(I)LO3/p;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/m;->c:[LO3/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    if-ge p1, v1, :cond_0

    .line 9
    .line 10
    aget-object p1, v0, p1

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return-object p1
.end method

.method public abstract D()I
.end method

.method public abstract E(I)LG3/j;
.end method

.method public abstract F(I)Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end method

.method public G(ILO3/p;)LO3/l;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/m;->c:[LO3/p;

    .line 2
    .line 3
    aput-object p2, v0, p1

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LO3/m;->B(I)LO3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final v(ILjava/lang/annotation/Annotation;)V
    .locals 2

    .line 1
    iget-object v0, p0, LO3/m;->c:[LO3/p;

    .line 2
    .line 3
    aget-object v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LO3/p;

    .line 8
    .line 9
    invoke-direct {v0}, LO3/p;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LO3/m;->c:[LO3/p;

    .line 13
    .line 14
    aput-object v0, v1, p1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0, p2}, LO3/p;->d(Ljava/lang/annotation/Annotation;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public abstract w()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract x([Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract y(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final z()I
    .locals 1

    .line 1
    iget-object v0, p0, LO3/h;->b:LO3/p;

    .line 2
    .line 3
    invoke-virtual {v0}, LO3/p;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
