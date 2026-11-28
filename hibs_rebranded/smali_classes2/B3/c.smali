.class public abstract LB3/c;
.super Lx3/a;
.source "SourceFile"


# static fields
.field public static final y:[I


# instance fields
.field public final s:LA3/d;

.field public t:[I

.field public u:I

.field public v:LA3/b;

.field public w:Lcom/fasterxml/jackson/core/u;

.field public x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LA3/a;->f()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LB3/c;->y:[I

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(LA3/d;ILcom/fasterxml/jackson/core/s;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Lx3/a;-><init>(ILcom/fasterxml/jackson/core/s;)V

    .line 2
    .line 3
    .line 4
    sget-object p3, LB3/c;->y:[I

    .line 5
    .line 6
    iput-object p3, p0, LB3/c;->t:[I

    .line 7
    .line 8
    sget-object p3, LF3/e;->h:LA3/m;

    .line 9
    .line 10
    iput-object p3, p0, LB3/c;->w:Lcom/fasterxml/jackson/core/u;

    .line 11
    .line 12
    iput-object p1, p0, LB3/c;->s:LA3/d;

    .line 13
    .line 14
    sget-object p1, Lcom/fasterxml/jackson/core/i$b;->h:Lcom/fasterxml/jackson/core/i$b;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i$b;->c(I)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    const/16 p1, 0x7f

    .line 23
    .line 24
    iput p1, p0, LB3/c;->u:I

    .line 25
    .line 26
    :cond_0
    sget-object p1, Lcom/fasterxml/jackson/core/i$b;->f:Lcom/fasterxml/jackson/core/i$b;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i$b;->c(I)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    xor-int/lit8 p1, p1, 0x1

    .line 33
    .line 34
    iput-boolean p1, p0, LB3/c;->x:Z

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public A1(LA3/b;)Lcom/fasterxml/jackson/core/i;
    .locals 0

    .line 1
    iput-object p1, p0, LB3/c;->v:LA3/b;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, LB3/c;->y:[I

    .line 6
    .line 7
    iput-object p1, p0, LB3/c;->t:[I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, LA3/b;->a()[I

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LB3/c;->t:[I

    .line 15
    .line 16
    :goto_0
    return-object p0
.end method

.method public B0()I
    .locals 1

    .line 1
    iget v0, p0, LB3/c;->u:I

    .line 2
    .line 3
    return v0
.end method

.method public J1(I)Lcom/fasterxml/jackson/core/i;
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    :cond_0
    iput p1, p0, LB3/c;->u:I

    .line 5
    .line 6
    return-object p0
.end method

.method public R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;
    .locals 0

    .line 1
    iput-object p1, p0, LB3/c;->w:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public X(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lx3/a;->X(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/fasterxml/jackson/core/i$b;->f:Lcom/fasterxml/jackson/core/i$b;

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, LB3/c;->x:Z

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public a0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lx3/a;->a0(Lcom/fasterxml/jackson/core/i$b;)Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/fasterxml/jackson/core/i$b;->f:Lcom/fasterxml/jackson/core/i$b;

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, LB3/c;->x:Z

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public d0()LA3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LB3/c;->v:LA3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d4(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public k4(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lx3/a;->k4(II)V

    .line 2
    .line 3
    .line 4
    sget-object p2, Lcom/fasterxml/jackson/core/i$b;->f:Lcom/fasterxml/jackson/core/i$b;

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i$b;->c(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    xor-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    iput-boolean p1, p0, LB3/c;->x:Z

    .line 13
    .line 14
    return-void
.end method

.method public p4(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/a;->e:LB3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object p1, v1, v2

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aput-object v0, v1, p1

    .line 15
    .line 16
    const-string p1, "Can not %s, expecting field name (context: %s)"

    .line 17
    .line 18
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/i;->e(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public q4(Ljava/lang/String;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p2, v0, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p2, v0, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p2, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x5

    .line 13
    if-eq p2, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/i;->g()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, LB3/c;->p4(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, Lcom/fasterxml/jackson/core/i;->a:Lcom/fasterxml/jackson/core/t;

    .line 24
    .line 25
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/t;->b(Lcom/fasterxml/jackson/core/i;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-object p1, p0, Lcom/fasterxml/jackson/core/i;->a:Lcom/fasterxml/jackson/core/t;

    .line 30
    .line 31
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/t;->h(Lcom/fasterxml/jackson/core/i;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    iget-object p1, p0, Lcom/fasterxml/jackson/core/i;->a:Lcom/fasterxml/jackson/core/t;

    .line 36
    .line 37
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/t;->c(Lcom/fasterxml/jackson/core/i;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_4
    iget-object p1, p0, Lx3/a;->e:LB3/f;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_5

    .line 48
    .line 49
    iget-object p1, p0, Lcom/fasterxml/jackson/core/i;->a:Lcom/fasterxml/jackson/core/t;

    .line 50
    .line 51
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/t;->e(Lcom/fasterxml/jackson/core/i;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_5
    iget-object p1, p0, Lx3/a;->e:LB3/f;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_6

    .line 62
    .line 63
    iget-object p1, p0, Lcom/fasterxml/jackson/core/i;->a:Lcom/fasterxml/jackson/core/t;

    .line 64
    .line 65
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/t;->d(Lcom/fasterxml/jackson/core/i;)V

    .line 66
    .line 67
    .line 68
    :cond_6
    :goto_0
    return-void
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LF3/p;->h(Ljava/lang/Class;)Lcom/fasterxml/jackson/core/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
