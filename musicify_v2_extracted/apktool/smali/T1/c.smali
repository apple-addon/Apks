.class public final LT1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT1/c$b;,
        LT1/c$a;,
        LT1/c$d;,
        LT1/c$c;
    }
.end annotation


# direct methods
.method public static a(LT1/c$c;)LT1/c$d;
    .locals 3

    .line 1
    new-instance v0, LT1/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LT1/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LT1/c$d;

    .line 7
    .line 8
    invoke-direct {v1, v0}, LT1/c$d;-><init>(LT1/c$a;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, LT1/c$a;->b:LT1/c$d;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iput-object v2, v0, LT1/c$a;->a:Ljava/lang/Object;

    .line 18
    .line 19
    :try_start_0
    invoke-interface {p0, v0}, LT1/c$c;->g(LT1/c$a;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    iput-object p0, v0, LT1/c$a;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    return-object v1

    .line 28
    :catch_0
    move-exception p0

    .line 29
    iget-object v0, v1, LT1/c$d;->b:LT1/c$d$a;

    .line 30
    .line 31
    invoke-virtual {v0, p0}, LT1/b;->v(Ljava/lang/Throwable;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-object v1
.end method
