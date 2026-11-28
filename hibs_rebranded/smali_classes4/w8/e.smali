.class public abstract Lw8/e;
.super Lg8/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw8/e$f;,
        Lw8/e$e;,
        Lw8/e$d;,
        Lw8/e$c;,
        Lw8/e$b;,
        Lw8/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lx8/b;",
        ">",
        "Lg8/g;"
    }
.end annotation


# instance fields
.field public b:Lx8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public c:J

.field public d:Ljava/lang/Long;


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
    invoke-virtual {p0}, Lw8/e;->i()Lx8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lw8/e;->b:Lx8/b;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 8
    .line 9
    .line 10
    sget-object v0, Le8/a;->d:Le8/a;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ld8/d;->o()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lw8/e;->c:J

    .line 20
    .line 21
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Ld8/d;->o()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lw8/e;->d:Ljava/lang/Long;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    iput-object p1, p0, Lw8/e;->d:Ljava/lang/Long;

    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public abstract i()Lx8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public j()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/e;->d:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract k()Lx8/a;
.end method

.method public l()Lx8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/e;->b:Lx8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw8/e;->c:J

    .line 2
    .line 3
    return-wide v0
.end method
