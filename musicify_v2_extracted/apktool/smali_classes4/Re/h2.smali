.class public final LRe/h2;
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
    iput-object p2, p0, LRe/h2;->a:Landroid/os/Bundle;

    .line 5
    .line 6
    iput-object p1, p0, LRe/h2;->b:LRe/I1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "app_id"

    .line 4
    .line 5
    iget-object v2, v0, LRe/h2;->b:LRe/I1;

    .line 6
    .line 7
    invoke-virtual {v2}, LRe/O;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2}, LRe/j0;->n()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, LRe/h2;->a:Landroid/os/Bundle;

    .line 14
    .line 15
    const-string v3, "name"

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    const-string v3, "origin"

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v12

    .line 27
    invoke-static {v8}, Lne/m;->e(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v12}, Lne/m;->e(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v3, "value"

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-static {v4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v10, v2, LRe/u1;->a:LRe/R0;

    .line 43
    .line 44
    invoke-virtual {v10}, LRe/R0;->i()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_0

    .line 49
    .line 50
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "Conditional property not set since app measurement is disabled"

    .line 55
    .line 56
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    new-instance v4, LRe/i4;

    .line 63
    .line 64
    const-string v5, "triggered_timestamp"

    .line 65
    .line 66
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v5

    .line 70
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    move-object v9, v12

    .line 75
    invoke-direct/range {v4 .. v9}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :try_start_0
    invoke-virtual {v2}, LRe/u1;->e()LRe/o4;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    const-string v3, "triggered_event_name"

    .line 86
    .line 87
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const-string v5, "triggered_event_params"

    .line 92
    .line 93
    invoke-virtual {v0, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    const-wide/16 v13, 0x0

    .line 98
    .line 99
    const/4 v15, 0x1

    .line 100
    move-object/from16 v24, v10

    .line 101
    .line 102
    move-object v10, v3

    .line 103
    move-object/from16 v3, v24

    .line 104
    .line 105
    invoke-virtual/range {v9 .. v15}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 106
    .line 107
    .line 108
    move-result-object v20

    .line 109
    invoke-virtual {v2}, LRe/u1;->e()LRe/o4;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    const-string v5, "timed_out_event_name"

    .line 117
    .line 118
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    const-string v5, "timed_out_event_params"

    .line 123
    .line 124
    invoke-virtual {v0, v5}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    const-wide/16 v13, 0x0

    .line 129
    .line 130
    const/4 v15, 0x1

    .line 131
    invoke-virtual/range {v9 .. v15}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 132
    .line 133
    .line 134
    move-result-object v17

    .line 135
    invoke-virtual {v2}, LRe/u1;->e()LRe/o4;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    const-string v2, "expired_event_name"

    .line 143
    .line 144
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    const-string v2, "expired_event_params"

    .line 149
    .line 150
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 151
    .line 152
    .line 153
    move-result-object v11

    .line 154
    const-wide/16 v13, 0x0

    .line 155
    .line 156
    const/4 v15, 0x1

    .line 157
    invoke-virtual/range {v9 .. v15}, LRe/o4;->r(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;JZ)LRe/G;

    .line 158
    .line 159
    .line 160
    move-result-object v23
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 161
    new-instance v9, LRe/i;

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    const-string v1, "creation_timestamp"

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 170
    .line 171
    .line 172
    move-result-wide v13

    .line 173
    const-string v1, "trigger_event_name"

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v16

    .line 179
    const-string v1, "trigger_timeout"

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 182
    .line 183
    .line 184
    move-result-wide v18

    .line 185
    const-string v1, "time_to_live"

    .line 186
    .line 187
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 188
    .line 189
    .line 190
    move-result-wide v21

    .line 191
    const/4 v15, 0x0

    .line 192
    move-object v11, v12

    .line 193
    move-object v12, v4

    .line 194
    invoke-direct/range {v9 .. v23}, LRe/i;-><init>(Ljava/lang/String;Ljava/lang/String;LRe/i4;JZLjava/lang/String;LRe/G;JLRe/G;JLRe/G;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v3}, LRe/R0;->s()LRe/K2;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v0, v9}, LRe/K2;->p(LRe/i;)V

    .line 202
    .line 203
    .line 204
    :catch_0
    return-void
.end method
