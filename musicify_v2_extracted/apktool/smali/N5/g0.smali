.class public final synthetic LN5/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LN5/j0;


# direct methods
.method public synthetic constructor <init>(LN5/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/g0;->a:LN5/j0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object p0, p0, LN5/g0;->a:LN5/j0;

    .line 2
    .line 3
    iget-object v0, p0, LN5/j0;->a:LU5/z;

    .line 4
    .line 5
    iget-object v1, v0, LU5/z;->b:LM5/C$b;

    .line 6
    .line 7
    sget-object v2, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 8
    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    sget p0, LN5/p0;->a:I

    .line 12
    .line 13
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {v0}, LU5/z;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    iget-object v1, v0, LU5/z;->b:LM5/C$b;

    .line 30
    .line 31
    if-ne v1, v2, :cond_2

    .line 32
    .line 33
    iget v1, v0, LU5/z;->k:I

    .line 34
    .line 35
    if-lez v1, :cond_2

    .line 36
    .line 37
    :cond_1
    iget-object p0, p0, LN5/j0;->g:LC4/f;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 43
    .line 44
    .line 45
    move-result-wide v1

    .line 46
    invoke-virtual {v0}, LU5/z;->a()J

    .line 47
    .line 48
    .line 49
    move-result-wide v3

    .line 50
    cmp-long p0, v1, v3

    .line 51
    .line 52
    if-gez p0, :cond_2

    .line 53
    .line 54
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget v0, LN5/p0;->a:I

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 67
    .line 68
    return-object p0
.end method
