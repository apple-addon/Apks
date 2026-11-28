.class public final LRe/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/e1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, LRe/e1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LRe/e1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-wide p5, p0, LRe/e1;->d:J

    .line 11
    .line 12
    iput-object p1, p0, LRe/e1;->e:LRe/V0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LRe/e1;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LRe/e1;->e:LRe/V0;

    .line 4
    .line 5
    iget-object v2, p0, LRe/e1;->a:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v2, :cond_1

    .line 8
    .line 9
    iget-object p0, v1, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LRe/c4;->i0:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iput-object v0, p0, LRe/c4;->i0:Ljava/lang/String;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, LRe/c4;->h0:LRe/D2;

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance v3, LRe/D2;

    .line 36
    .line 37
    iget-object v4, p0, LRe/e1;->c:Ljava/lang/String;

    .line 38
    .line 39
    iget-wide v5, p0, LRe/e1;->d:J

    .line 40
    .line 41
    invoke-direct {v3, v4, v2, v5, v6}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 42
    .line 43
    .line 44
    iget-object p0, v1, LRe/V0;->f:LRe/c4;

    .line 45
    .line 46
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, LRe/c4;->i0:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_2
    iput-object v0, p0, LRe/c4;->i0:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v3, p0, LRe/c4;->h0:LRe/D2;

    .line 63
    .line 64
    return-void
.end method
