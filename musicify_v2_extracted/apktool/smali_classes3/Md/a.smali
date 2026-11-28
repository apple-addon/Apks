.class public final synthetic LMd/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LMd/c;

.field public final synthetic b:LHd/l;

.field public final synthetic c:LEd/j;

.field public final synthetic d:LHd/j;


# direct methods
.method public synthetic constructor <init>(LMd/c;LHd/l;LEd/j;LHd/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMd/a;->a:LMd/c;

    .line 5
    .line 6
    iput-object p2, p0, LMd/a;->b:LHd/l;

    .line 7
    .line 8
    iput-object p3, p0, LMd/a;->c:LEd/j;

    .line 9
    .line 10
    iput-object p4, p0, LMd/a;->d:LHd/j;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LMd/a;->b:LHd/l;

    .line 2
    .line 3
    iget-object v1, v0, LHd/l;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LMd/a;->c:LEd/j;

    .line 6
    .line 7
    iget-object v3, p0, LMd/a;->d:LHd/j;

    .line 8
    .line 9
    iget-object p0, p0, LMd/a;->a:LMd/c;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v4, LMd/c;->f:Ljava/util/logging/Logger;

    .line 15
    .line 16
    const-string v5, "Transport backend \'"

    .line 17
    .line 18
    :try_start_0
    iget-object v6, p0, LMd/c;->c:LId/e;

    .line 19
    .line 20
    invoke-interface {v6, v1}, LId/e;->v(Ljava/lang/String;)LId/m;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    if-nez v6, :cond_0

    .line 25
    .line 26
    new-instance p0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, "\' is not registered"

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v4, p0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v2, v0}, LEd/j;->b(Ljava/lang/Exception;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catch_0
    move-exception p0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-interface {v6, v3}, LId/m;->a(LHd/j;)LHd/j;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object v3, p0, LMd/c;->e:LPd/b;

    .line 62
    .line 63
    new-instance v5, LMd/b;

    .line 64
    .line 65
    invoke-direct {v5, p0, v0, v1}, LMd/b;-><init>(LMd/c;LHd/l;LHd/p;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v3, v5}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x0

    .line 72
    invoke-interface {v2, p0}, LEd/j;->b(Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v1, "Error scheduling event "

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v4, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2, p0}, LEd/j;->b(Ljava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
