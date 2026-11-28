.class public final LRe/k2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/os/Bundle;

.field public final synthetic b:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;Landroid/os/Bundle;)V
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
    iput-object p2, p0, LRe/k2;->a:Landroid/os/Bundle;

    .line 5
    .line 6
    iput-object p1, p0, LRe/k2;->b:LRe/I1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "creation_timestamp"

    .line 4
    .line 5
    const-string v2, "app_id"

    .line 6
    .line 7
    iget-object v3, v0, LRe/k2;->b:LRe/I1;

    .line 8
    .line 9
    invoke-virtual {v3}, LRe/O;->g()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v3}, LRe/j0;->n()V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LRe/k2;->a:Landroid/os/Bundle;

    .line 16
    .line 17
    const-string v4, "name"

    .line 18
    .line 19
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    invoke-static {v9}, Lne/m;->e(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, v3, LRe/u1;->a:LRe/R0;

    .line 27
    .line 28
    invoke-virtual {v4}, LRe/R0;->i()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_0

    .line 33
    .line 34
    invoke-virtual {v3}, LRe/u1;->j()LRe/m0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "Conditional property not cleared since app measurement is disabled"

    .line 39
    .line 40
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance v5, LRe/i4;

    .line 47
    .line 48
    const-wide/16 v6, 0x0

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    const-string v10, ""

    .line 52
    .line 53
    invoke-direct/range {v5 .. v10}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    invoke-virtual {v3}, LRe/u1;->e()LRe/o4;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    const-string v3, "expired_event_name"

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    const-string v3, "expired_event_params"

    .line 70
    .line 71
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const-string v9, ""

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 78
    .line 79
    .line 80
    move-result-wide v10

    .line 81
    const/4 v12, 0x1

    .line 82
    invoke-virtual/range {v6 .. v12}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 83
    .line 84
    .line 85
    move-result-object v19
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    move-object v8, v5

    .line 87
    new-instance v5, LRe/i;

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 94
    .line 95
    .line 96
    move-result-wide v9

    .line 97
    const-string v1, "active"

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    const-string v1, "trigger_event_name"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    const-string v1, "trigger_timeout"

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v14

    .line 115
    const-string v1, "time_to_live"

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v17

    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    const-string v7, ""

    .line 124
    .line 125
    const/4 v13, 0x0

    .line 126
    invoke-direct/range {v5 .. v19}, LRe/i;-><init>(Ljava/lang/String;Ljava/lang/String;LRe/i4;JZLjava/lang/String;LRe/G;JLRe/G;JLRe/G;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, LRe/R0;->s()LRe/K2;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0, v5}, LRe/K2;->p(LRe/i;)V

    .line 134
    .line 135
    .line 136
    :catch_0
    return-void
.end method
