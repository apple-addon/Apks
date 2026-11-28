.class public final LRe/m1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/k4;)V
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
    iput-object p2, p0, LRe/m1;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p1, p0, LRe/m1;->b:LRe/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/m1;->b:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    const-string v1, "app_id=?"

    .line 9
    .line 10
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 11
    .line 12
    iget-object v2, v0, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v2, v0, LRe/c4;->b0:Ljava/util/ArrayList;

    .line 22
    .line 23
    iget-object v3, v0, LRe/c4;->a0:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v2, v0, LRe/c4;->c:LRe/o;

    .line 29
    .line 30
    invoke-static {v2}, LRe/c4;->t(LRe/Y3;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LRe/m1;->a:LRe/k4;

    .line 34
    .line 35
    iget-object v3, p0, LRe/k4;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3}, Lne/m;->e(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LRe/u1;->g()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, LRe/Y3;->m()V

    .line 47
    .line 48
    .line 49
    :try_start_0
    invoke-virtual {v2}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    filled-new-array {v3}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const-string v6, "apps"

    .line 58
    .line 59
    invoke-virtual {v4, v6, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    const-string v7, "events"

    .line 64
    .line 65
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    add-int/2addr v6, v7

    .line 70
    const-string v7, "events_snapshot"

    .line 71
    .line 72
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    add-int/2addr v6, v7

    .line 77
    const-string v7, "user_attributes"

    .line 78
    .line 79
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    add-int/2addr v6, v7

    .line 84
    const-string v7, "conditional_properties"

    .line 85
    .line 86
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    add-int/2addr v6, v7

    .line 91
    const-string v7, "raw_events"

    .line 92
    .line 93
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    add-int/2addr v6, v7

    .line 98
    const-string v7, "raw_events_metadata"

    .line 99
    .line 100
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    add-int/2addr v6, v7

    .line 105
    const-string v7, "queue"

    .line 106
    .line 107
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    add-int/2addr v6, v7

    .line 112
    const-string v7, "audience_filter_values"

    .line 113
    .line 114
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    add-int/2addr v6, v7

    .line 119
    const-string v7, "main_event_params"

    .line 120
    .line 121
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    add-int/2addr v6, v7

    .line 126
    const-string v7, "default_event_params"

    .line 127
    .line 128
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    add-int/2addr v6, v7

    .line 133
    const-string v7, "trigger_uris"

    .line 134
    .line 135
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    add-int/2addr v6, v7

    .line 140
    const-string v7, "upload_queue"

    .line 141
    .line 142
    invoke-virtual {v4, v7, v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    add-int/2addr v6, v1

    .line 147
    if-lez v6, :cond_1

    .line 148
    .line 149
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 154
    .line 155
    const-string v4, "Reset analytics data. app, records"

    .line 156
    .line 157
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    invoke-virtual {v1, v4, v3, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :catch_0
    move-exception v1

    .line 166
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 175
    .line 176
    const-string v4, "Error resetting analytics data. appId, error"

    .line 177
    .line 178
    invoke-virtual {v2, v4, v3, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_1
    :goto_0
    iget-boolean v1, p0, LRe/k4;->h:Z

    .line 182
    .line 183
    if-eqz v1, :cond_2

    .line 184
    .line 185
    invoke-virtual {v0, p0}, LRe/c4;->X(LRe/k4;)V

    .line 186
    .line 187
    .line 188
    :cond_2
    return-void
.end method
