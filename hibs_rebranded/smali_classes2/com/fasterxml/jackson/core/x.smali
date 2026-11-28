.class public abstract Lcom/fasterxml/jackson/core/x;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F:",
        "Lcom/fasterxml/jackson/core/f;",
        "B:",
        "Lcom/fasterxml/jackson/core/x<",
        "TF;TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final f:I

.field public static final g:I

.field public static final h:I


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:LA3/e;

.field public e:LA3/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/f$a;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, Lcom/fasterxml/jackson/core/x;->f:I

    .line 6
    .line 7
    invoke-static {}, Lcom/fasterxml/jackson/core/l$a;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sput v0, Lcom/fasterxml/jackson/core/x;->g:I

    .line 12
    .line 13
    invoke-static {}, Lcom/fasterxml/jackson/core/i$b;->a()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, Lcom/fasterxml/jackson/core/x;->h:I

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Lcom/fasterxml/jackson/core/x;->f:I

    iput v0, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 3
    sget v0, Lcom/fasterxml/jackson/core/x;->g:I

    iput v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 4
    sget v0, Lcom/fasterxml/jackson/core/x;->h:I

    iput v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/fasterxml/jackson/core/x;->d:LA3/e;

    .line 6
    iput-object v0, p0, Lcom/fasterxml/jackson/core/x;->e:LA3/k;

    return-void
.end method

.method public constructor <init>(III)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 10
    iput p2, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 11
    iput p3, p0, Lcom/fasterxml/jackson/core/x;->c:I

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;)V
    .locals 2

    .line 7
    iget v0, p1, Lcom/fasterxml/jackson/core/f;->c:I

    iget v1, p1, Lcom/fasterxml/jackson/core/f;->d:I

    iget p1, p1, Lcom/fasterxml/jackson/core/f;->e:I

    invoke-direct {p0, v0, v1, p1}, Lcom/fasterxml/jackson/core/x;-><init>(III)V

    return-void
.end method


# virtual methods
.method public A(Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public varargs B(Lcom/fasterxml/jackson/core/v;[Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            "[",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 13
    .line 14
    array-length p1, p2

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p1, :cond_0

    .line 17
    .line 18
    aget-object v1, p2, v0

    .line 19
    .line 20
    iget v2, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    or-int/2addr v1, v2

    .line 31
    iput v1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public C(Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public varargs D(Lcom/fasterxml/jackson/core/w;[Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            "[",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 13
    .line 14
    array-length p1, p2

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p1, :cond_0

    .line 17
    .line 18
    aget-object v1, p2, v0

    .line 19
    .line 20
    iget v2, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    or-int/2addr v1, v2

    .line 31
    iput v1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public E()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public F()LA3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/x;->d:LA3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public G(LA3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA3/e;",
            ")TB;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/x;->d:LA3/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public H()LA3/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/x;->e:LA3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public I(LA3/k;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA3/k;",
            ")TB;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/x;->e:LA3/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public J()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public K()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TB;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Feature "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "#"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, " not supported for non-JSON backend"

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public b(Lcom/fasterxml/jackson/core/i$b;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 10
    .line 11
    return-void
.end method

.method public c(Lcom/fasterxml/jackson/core/l$a;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 10
    .line 11
    return-void
.end method

.method public d(Lcom/fasterxml/jackson/core/i$b;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 9
    .line 10
    return-void
.end method

.method public e(Lcom/fasterxml/jackson/core/l$a;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 9
    .line 10
    return-void
.end method

.method public final f()Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public abstract g()Lcom/fasterxml/jackson/core/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TF;"
        }
    .end annotation
.end method

.method public h(LB3/e;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/e;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(LB3/g;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/g;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Lcom/fasterxml/jackson/core/f$a;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/f$a;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->z(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->q(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/x;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public k(Lcom/fasterxml/jackson/core/v;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->A(Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->r(Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public l(Lcom/fasterxml/jackson/core/w;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            "Z)TB;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->C(Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->t(Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public m(LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/e;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs n(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/e;",
            "[",
            "LB3/e;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o(LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/g;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs p(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/g;",
            "[",
            "LB3/g;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public q(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/f$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public r(Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v0

    .line 13
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs s(Lcom/fasterxml/jackson/core/v;[Lcom/fasterxml/jackson/core/v;)Lcom/fasterxml/jackson/core/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/v;",
            "[",
            "Lcom/fasterxml/jackson/core/v;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v0

    .line 13
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 14
    .line 15
    array-length p1, p2

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-ge v0, p1, :cond_0

    .line 18
    .line 19
    aget-object v1, p2, v0

    .line 20
    .line 21
    iget v2, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/v;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    not-int v1, v1

    .line 32
    and-int/2addr v1, v2

    .line 33
    iput v1, p0, Lcom/fasterxml/jackson/core/x;->b:I

    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public t(Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v0

    .line 13
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs u(Lcom/fasterxml/jackson/core/w;[Lcom/fasterxml/jackson/core/w;)Lcom/fasterxml/jackson/core/x;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/w;",
            "[",
            "Lcom/fasterxml/jackson/core/w;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, v0

    .line 13
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 14
    .line 15
    array-length p1, p2

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-ge v0, p1, :cond_0

    .line 18
    .line 19
    aget-object v1, p2, v0

    .line 20
    .line 21
    iget v2, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/w;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    not-int v1, v1

    .line 32
    and-int/2addr v1, v2

    .line 33
    iput v1, p0, Lcom/fasterxml/jackson/core/x;->c:I

    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public v(LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/e;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs w(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/e;",
            "[",
            "LB3/e;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/g;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs y(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB3/g;",
            "[",
            "LB3/g;",
            ")TB;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->a(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/x;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(Lcom/fasterxml/jackson/core/f$a;)Lcom/fasterxml/jackson/core/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/f$a;",
            ")TB;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/fasterxml/jackson/core/x;->a:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/x;->f()Lcom/fasterxml/jackson/core/x;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
