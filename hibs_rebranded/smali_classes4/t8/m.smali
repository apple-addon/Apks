.class public Lt8/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:LD8/c$a;

.field public e:LD8/c$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt8/m;->d:LD8/c$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LD8/c;->a(Ld8/d;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lt8/m;->e:LD8/c$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LD8/c;->a(Ld8/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lt8/m;->a:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lt8/m;->b:I

    .line 12
    .line 13
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lt8/m;->c:I

    .line 18
    .line 19
    new-instance v0, LD8/c$a;

    .line 20
    .line 21
    invoke-direct {v0}, LD8/c$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lt8/m;->d:LD8/c$a;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LD8/c;->e(Ld8/d;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LD8/c$a;

    .line 30
    .line 31
    invoke-direct {v0}, LD8/c$a;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lt8/m;->e:LD8/c$a;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, LD8/c;->e(Ld8/d;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public g()LD8/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/m;->d:LD8/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lt8/m;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public i()LD8/c$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/m;->e:LD8/c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lt8/m;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lt8/m;->b:I

    .line 2
    .line 3
    return v0
.end method
