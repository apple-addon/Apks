.class public Lo8/j;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:J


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
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LD8/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LD8/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 7
    .line 8
    .line 9
    sget-object v0, Le8/a;->d:Le8/a;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lo8/j;->b:I

    .line 19
    .line 20
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lo8/j;->c:I

    .line 25
    .line 26
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lo8/j;->d:I

    .line 31
    .line 32
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Lo8/j;->e:I

    .line 37
    .line 38
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lo8/j;->f:I

    .line 43
    .line 44
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iput v0, p0, Lo8/j;->g:I

    .line 49
    .line 50
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lo8/j;->h:I

    .line 55
    .line 56
    invoke-virtual {p1}, Ld8/d;->l()J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    iput-wide v0, p0, Lo8/j;->i:J

    .line 61
    .line 62
    return-void
.end method

.method public i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo8/j;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/j;->e:I

    .line 2
    .line 3
    return v0
.end method
