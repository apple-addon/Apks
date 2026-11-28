.class public Lw8/a;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lw8/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:LD8/d$b;

.field public final c:LD8/d$b;

.field public final d:I

.field public final e:LD8/d$b;

.field public final f:I

.field public final g:I


# direct methods
.method public constructor <init>(LD8/d$b;LD8/d$b;ILD8/d$b;II)V
    .locals 1

    .line 1
    sget-object v0, Lw8/c;->I:Lw8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw8/c;->b()S

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lw8/a;->b:LD8/d$b;

    .line 11
    .line 12
    iput-object p2, p0, Lw8/a;->c:LD8/d$b;

    .line 13
    .line 14
    iput-object p4, p0, Lw8/a;->e:LD8/d$b;

    .line 15
    .line 16
    iput p3, p0, Lw8/a;->d:I

    .line 17
    .line 18
    iput p5, p0, Lw8/a;->f:I

    .line 19
    .line 20
    iput p6, p0, Lw8/a;->g:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/a;->b:LD8/d$b;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/e;->w(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lw8/a;->b:LD8/d$b;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 12
    .line 13
    .line 14
    sget-object v0, Le8/a;->d:Le8/a;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lw8/a;->c:LD8/d$b;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 22
    .line 23
    .line 24
    sget-object v0, Le8/a;->d:Le8/a;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 27
    .line 28
    .line 29
    iget v1, p0, Lw8/a;->d:I

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Ld8/g;->n(I)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lw8/a;->e:LD8/d$b;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 40
    .line 41
    .line 42
    iget v0, p0, Lw8/a;->f:I

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 45
    .line 46
    .line 47
    iget v0, p0, Lw8/a;->g:I

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/a;->h()Lw8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lw8/b;
    .locals 1

    .line 1
    new-instance v0, Lw8/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lw8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
