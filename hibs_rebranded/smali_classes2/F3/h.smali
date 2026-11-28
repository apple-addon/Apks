.class public LF3/h;
.super Lcom/fasterxml/jackson/core/i;
.source "SourceFile"


# instance fields
.field public b:Lcom/fasterxml/jackson/core/i;

.field public c:Z


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LF3/h;-><init>(Lcom/fasterxml/jackson/core/i;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/i;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/i;-><init>()V

    .line 4
    iput-object p1, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 5
    iput-boolean p2, p0, LF3/h;->c:Z

    return-void
.end method


# virtual methods
.method public A1(LA3/b;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->A1(LA3/b;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public B0()I
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->B0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->C()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->C3(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, LF3/h;->n3()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p0}, LF3/h;->i0()Lcom/fasterxml/jackson/core/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0, p0, p1}, Lcom/fasterxml/jackson/core/s;->q(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/i;->j(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public F3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->F3(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public G1(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->G1(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public G3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->G3(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public H(Lcom/fasterxml/jackson/core/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->H(Lcom/fasterxml/jackson/core/l;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0, p1}, Lcom/fasterxml/jackson/core/i;->H(Lcom/fasterxml/jackson/core/l;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public H1(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public H3(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->H3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public I0()I
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->I0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I1(I)Lcom/fasterxml/jackson/core/i;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->I1(I)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public I3(C)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J(Lcom/fasterxml/jackson/core/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0, p1}, Lcom/fasterxml/jackson/core/i;->J(Lcom/fasterxml/jackson/core/l;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public J1(I)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->J1(I)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public J3(Lcom/fasterxml/jackson/core/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->J3(Lcom/fasterxml/jackson/core/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K3(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->K3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L3(Ljava/lang/String;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->L3(Ljava/lang/String;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public M3([CII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->M3([CII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public N0()Lcom/fasterxml/jackson/core/o;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->N0()Lcom/fasterxml/jackson/core/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public N3([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->N3([BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public P0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->P0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public P2(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->P2(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public P3(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->P3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Q3(Ljava/lang/String;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->Q3(Ljava/lang/String;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public R3([CII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->R3([CII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public S0()Lcom/fasterxml/jackson/core/t;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->S0()Lcom/fasterxml/jackson/core/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public S3()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->S3()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public T3(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->T3(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public U3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->U3(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public V1(Lcom/fasterxml/jackson/core/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->V1(Lcom/fasterxml/jackson/core/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public V3(Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->V3(Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public W1()Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->W1()Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public W3()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->W3()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->X(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public X3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->X3(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y0()Lcom/fasterxml/jackson/core/d;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->Y0()Lcom/fasterxml/jackson/core/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Y3(Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->Y3(Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Z3(Lcom/fasterxml/jackson/core/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->Z3(Lcom/fasterxml/jackson/core/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->a0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public a3(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->a3(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a4(Ljava/io/Reader;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->a4(Ljava/io/Reader;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b4(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c1(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->c1(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c4([CII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->c4([CII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d0()LA3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->d0()LA3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e3()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->e3()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e4(Lcom/fasterxml/jackson/core/A;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->e4(Lcom/fasterxml/jackson/core/A;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, LF3/h;->n3()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p0}, LF3/h;->i0()Lcom/fasterxml/jackson/core/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0, p0, p1}, Lcom/fasterxml/jackson/core/s;->g(Lcom/fasterxml/jackson/core/i;Lcom/fasterxml/jackson/core/A;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v0, "No ObjectCodec defined"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public f4(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->f4(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->flush()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->i0()Lcom/fasterxml/jackson/core/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i3()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->i3()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i4([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->i4([BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isClosed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->isClosed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j2([DII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->j2([DII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j4()Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k2([III)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->k2([III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k3(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->k3(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l3(Lcom/fasterxml/jackson/core/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(Lcom/fasterxml/jackson/core/d;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->m(Lcom/fasterxml/jackson/core/d;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m3(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n3()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->p0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p3(D)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->p3(D)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q1(II)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->q1(II)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public q3(F)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->q3(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r3(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->r3(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s2([JII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->s2([JII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s3(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->s3(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public t0()I
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->t0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t3(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->t3(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->u()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u3(Ljava/math/BigDecimal;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->u3(Ljava/math/BigDecimal;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v2(Lcom/fasterxml/jackson/core/a;Ljava/io/InputStream;I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/i;->v2(Lcom/fasterxml/jackson/core/a;Ljava/io/InputStream;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public v3(Ljava/math/BigInteger;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->v3(Ljava/math/BigInteger;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i;->version()Lcom/fasterxml/jackson/core/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w3(S)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/i;->w3(S)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y1(II)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/fasterxml/jackson/core/i;->y1(II)Lcom/fasterxml/jackson/core/i;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public z2(Lcom/fasterxml/jackson/core/a;[BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/h;->b:Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/fasterxml/jackson/core/i;->z2(Lcom/fasterxml/jackson/core/a;[BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
