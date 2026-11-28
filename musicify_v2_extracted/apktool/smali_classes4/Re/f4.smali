.class public final LRe/f4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:LRe/c4;


# direct methods
.method public constructor <init>(LRe/c4;LRe/k4;)V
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
    iput-object p2, p0, LRe/f4;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p1, p0, LRe/f4;->b:LRe/c4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRe/f4;->a:LRe/k4;

    .line 2
    .line 3
    iget-object v1, v0, LRe/k4;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LRe/f4;->b:LRe/c4;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const/16 v1, 0x64

    .line 23
    .line 24
    iget-object v3, v0, LRe/k4;->W:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v3}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0, v0}, LRe/c4;->e(LRe/k4;)LRe/P;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, LRe/P;->g()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    :goto_0
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string v0, "Analytics storage consent denied. Returning null app instance id"

    .line 51
    .line 52
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    return-object p0
.end method
