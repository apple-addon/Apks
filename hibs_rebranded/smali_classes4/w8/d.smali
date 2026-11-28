.class public abstract Lw8/d;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw8/d$f;,
        Lw8/d$e;,
        Lw8/d$d;,
        Lw8/d$c;,
        Lw8/d$b;,
        Lw8/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lx8/b;",
        ">",
        "Lg8/f<",
        "Lw8/e<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final b:J

.field public final c:Ljava/lang/Long;


# direct methods
.method public constructor <init>(JLjava/lang/Long;)V
    .locals 1

    .line 1
    sget-object v0, Lw8/c;->i:Lw8/c;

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
    iput-wide p1, p0, Lw8/d;->b:J

    .line 11
    .line 12
    iput-object p3, p0, Lw8/d;->c:Ljava/lang/Long;

    .line 13
    .line 14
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
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lw8/d;->h()Lx8/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lx8/a;->a()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lw8/d;->h()Lx8/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lx8/a;->a()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ld8/e;->v()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 34
    .line 35
    .line 36
    iget-wide v0, p0, Lw8/d;->b:J

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Ld8/g;->o(J)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lw8/d;->c:Ljava/lang/Long;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ld8/e;->w(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    iget-object v0, p0, Lw8/d;->c:Ljava/lang/Long;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    invoke-virtual {p1, v0, v1}, Ld8/g;->o(J)V

    .line 56
    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public abstract h()Lx8/a;
.end method
