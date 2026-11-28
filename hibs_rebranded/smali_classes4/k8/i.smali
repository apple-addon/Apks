.class public Lk8/i;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:Ll8/e;

.field public c:Ll8/j;

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public h(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ll8/e;

    .line 8
    .line 9
    invoke-direct {v0}, Ll8/e;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lk8/i;->b:Ll8/e;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lk8/i;->b:Ll8/e;

    .line 20
    .line 21
    :goto_0
    new-instance v0, Ll8/j;

    .line 22
    .line 23
    invoke-direct {v0}, Ll8/j;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lk8/i;->c:Ll8/j;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 29
    .line 30
    .line 31
    sget-object v0, Le8/a;->d:Le8/a;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, Lk8/i;->d:I

    .line 41
    .line 42
    return-void
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lk8/i;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public j()Ll8/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lk8/i;->b:Ll8/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Ll8/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lk8/i;->c:Ll8/j;

    .line 2
    .line 3
    return-object v0
.end method
