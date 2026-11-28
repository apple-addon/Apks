.class public final LHd/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LEd/h<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LHd/l;

.field public final b:Ljava/lang/String;

.field public final c:LEd/c;

.field public final d:LEd/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LEd/g<",
            "TT;[B>;"
        }
    .end annotation
.end field

.field public final e:LHd/y;


# direct methods
.method public constructor <init>(LHd/l;Ljava/lang/String;LEd/c;LEd/g;LHd/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHd/x;->a:LHd/l;

    .line 5
    .line 6
    iput-object p2, p0, LHd/x;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LHd/x;->c:LEd/c;

    .line 9
    .line 10
    iput-object p4, p0, LHd/x;->d:LEd/g;

    .line 11
    .line 12
    iput-object p5, p0, LHd/x;->e:LHd/y;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LEd/a;LEd/j;)V
    .locals 6

    .line 1
    iget-object v1, p0, LHd/x;->a:LHd/l;

    .line 2
    .line 3
    iget-object v2, p0, LHd/x;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, LHd/x;->d:LEd/g;

    .line 6
    .line 7
    if-eqz v4, :cond_2

    .line 8
    .line 9
    iget-object v5, p0, LHd/x;->c:LEd/c;

    .line 10
    .line 11
    new-instance v0, LHd/k;

    .line 12
    .line 13
    move-object v3, p1

    .line 14
    invoke-direct/range {v0 .. v5}, LHd/k;-><init>(LHd/l;Ljava/lang/String;LEd/a;LEd/g;LEd/c;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LHd/x;->e:LHd/y;

    .line 18
    .line 19
    iget-object p1, v0, LHd/k;->c:LEd/a;

    .line 20
    .line 21
    iget-object v1, p1, LEd/a;->c:LEd/e;

    .line 22
    .line 23
    iget-object v2, v0, LHd/k;->a:LHd/l;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, LHd/u;->e(LEd/e;)LHd/l;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, LHd/j$a;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v3, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v3, v2, LHd/j$a;->f:Ljava/util/HashMap;

    .line 40
    .line 41
    iget-object v3, p0, LHd/y;->a:LQd/a;

    .line 42
    .line 43
    invoke-interface {v3}, LQd/a;->b()J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iput-object v3, v2, LHd/j$a;->d:Ljava/lang/Long;

    .line 52
    .line 53
    iget-object v3, p0, LHd/y;->b:LQd/a;

    .line 54
    .line 55
    invoke-interface {v3}, LQd/a;->b()J

    .line 56
    .line 57
    .line 58
    move-result-wide v3

    .line 59
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iput-object v3, v2, LHd/j$a;->e:Ljava/lang/Long;

    .line 64
    .line 65
    iget-object v3, v0, LHd/k;->b:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    iput-object v3, v2, LHd/j$a;->a:Ljava/lang/String;

    .line 70
    .line 71
    new-instance v3, LHd/o;

    .line 72
    .line 73
    iget-object v4, p1, LEd/a;->b:Ljava/lang/Object;

    .line 74
    .line 75
    iget-object v5, v0, LHd/k;->d:LEd/g;

    .line 76
    .line 77
    invoke-interface {v5, v4}, LEd/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    check-cast v4, [B

    .line 82
    .line 83
    iget-object v0, v0, LHd/k;->e:LEd/c;

    .line 84
    .line 85
    invoke-direct {v3, v0, v4}, LHd/o;-><init>(LEd/c;[B)V

    .line 86
    .line 87
    .line 88
    iput-object v3, v2, LHd/j$a;->c:LHd/o;

    .line 89
    .line 90
    iget-object v0, p1, LEd/a;->a:Ljava/lang/Integer;

    .line 91
    .line 92
    iput-object v0, v2, LHd/j$a;->b:Ljava/lang/Integer;

    .line 93
    .line 94
    iget-object v0, p1, LEd/a;->d:LEd/b;

    .line 95
    .line 96
    if-eqz v0, :cond_0

    .line 97
    .line 98
    iget-object v0, v0, LEd/b;->a:Ljava/lang/Integer;

    .line 99
    .line 100
    if-eqz v0, :cond_0

    .line 101
    .line 102
    iput-object v0, v2, LHd/j$a;->g:Ljava/lang/Integer;

    .line 103
    .line 104
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, LHd/j$a;->b()LHd/j;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iget-object p0, p0, LHd/y;->c:LMd/e;

    .line 112
    .line 113
    invoke-interface {p0, v1, p1, p2}, LMd/e;->a(LHd/l;LHd/j;LEd/j;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 118
    .line 119
    const-string p1, "Null transportName"

    .line 120
    .line 121
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 126
    .line 127
    const-string p1, "Null transformer"

    .line 128
    .line 129
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p0
.end method
