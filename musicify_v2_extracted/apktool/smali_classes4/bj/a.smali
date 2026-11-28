.class public final Lbj/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbj/a$c;,
        Lbj/a$a;,
        Lbj/a$b;,
        Lbj/a$d;
    }
.end annotation


# static fields
.field public static final a:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/c;",
            "Lbj/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/h;",
            "Lbj/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/h;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/m;",
            "Lbj/a$c;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/m;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/p;",
            "Ljava/util/List<",
            "LYi/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final g:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/p;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/r;",
            "Ljava/util/List<",
            "LYi/a;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final i:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/b;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/b;",
            "Ljava/util/List<",
            "LYi/m;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final k:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/b;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final l:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/b;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/k;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final n:Lej/h$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/h$f<",
            "LYi/k;",
            "Ljava/util/List<",
            "LYi/m;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    sget-object v0, LYi/c;->j:LYi/c;

    .line 2
    .line 3
    sget-object v1, Lbj/a$b;->g:Lbj/a$b;

    .line 4
    .line 5
    sget-object v4, Lej/x;->MESSAGE:Lej/x;

    .line 6
    .line 7
    const-class v5, Lbj/a$b;

    .line 8
    .line 9
    const/16 v3, 0x64

    .line 10
    .line 11
    move-object v2, v1

    .line 12
    invoke-static/range {v0 .. v5}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lbj/a;->a:Lej/h$f;

    .line 17
    .line 18
    sget-object v5, LYi/h;->W:LYi/h;

    .line 19
    .line 20
    move-object v6, v4

    .line 21
    const/16 v4, 0x64

    .line 22
    .line 23
    move-object v2, v1

    .line 24
    move-object v1, v5

    .line 25
    move-object v5, v6

    .line 26
    const-class v6, Lbj/a$b;

    .line 27
    .line 28
    move-object v3, v2

    .line 29
    invoke-static/range {v1 .. v6}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v4, v5

    .line 34
    sput-object v0, Lbj/a;->b:Lej/h$f;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    sget-object v11, Lej/x;->INT32:Lej/x;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    const/16 v8, 0x65

    .line 45
    .line 46
    const-class v10, Ljava/lang/Integer;

    .line 47
    .line 48
    move-object v5, v1

    .line 49
    move-object v9, v11

    .line 50
    invoke-static/range {v5 .. v10}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sput-object v1, Lbj/a;->c:Lej/h$f;

    .line 55
    .line 56
    sget-object v2, LYi/m;->W:LYi/m;

    .line 57
    .line 58
    sget-object v3, Lbj/a$c;->k:Lbj/a$c;

    .line 59
    .line 60
    const/16 v5, 0x64

    .line 61
    .line 62
    const-class v7, Lbj/a$c;

    .line 63
    .line 64
    move-object v6, v4

    .line 65
    move-object v4, v3

    .line 66
    invoke-static/range {v2 .. v7}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    move-object v4, v6

    .line 71
    sput-object v1, Lbj/a;->d:Lej/h$f;

    .line 72
    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    const-class v12, Ljava/lang/Integer;

    .line 78
    .line 79
    const/4 v9, 0x0

    .line 80
    const/16 v10, 0x65

    .line 81
    .line 82
    move-object v7, v2

    .line 83
    invoke-static/range {v7 .. v12}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sput-object v1, Lbj/a;->e:Lej/h$f;

    .line 88
    .line 89
    sget-object v5, LYi/p;->V:LYi/p;

    .line 90
    .line 91
    sget-object v1, LYi/a;->g:LYi/a;

    .line 92
    .line 93
    const/16 v3, 0x64

    .line 94
    .line 95
    const-class v12, LYi/a;

    .line 96
    .line 97
    invoke-static {v5, v1, v3, v4, v12}, Lej/h;->b(Lej/h$d;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sput-object v6, Lbj/a;->f:Lej/h$f;

    .line 102
    .line 103
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 104
    .line 105
    sget-object v9, Lej/x;->BOOL:Lej/x;

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    const/16 v8, 0x65

    .line 109
    .line 110
    const-class v10, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-static/range {v5 .. v10}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    sput-object v5, Lbj/a;->g:Lej/h$f;

    .line 117
    .line 118
    sget-object v5, LYi/r;->y:LYi/r;

    .line 119
    .line 120
    invoke-static {v5, v1, v3, v4, v12}, Lej/h;->b(Lej/h$d;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sput-object v1, Lbj/a;->h:Lej/h$f;

    .line 125
    .line 126
    sget-object v7, LYi/b;->l0:LYi/b;

    .line 127
    .line 128
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    const-class v12, Ljava/lang/Integer;

    .line 133
    .line 134
    const/4 v9, 0x0

    .line 135
    const/16 v10, 0x65

    .line 136
    .line 137
    invoke-static/range {v7 .. v12}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sput-object v1, Lbj/a;->i:Lej/h$f;

    .line 142
    .line 143
    const/16 v1, 0x66

    .line 144
    .line 145
    const-class v3, LYi/m;

    .line 146
    .line 147
    invoke-static {v7, v2, v1, v4, v3}, Lej/h;->b(Lej/h$d;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    sput-object v5, Lbj/a;->j:Lej/h$f;

    .line 152
    .line 153
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    const-class v12, Ljava/lang/Integer;

    .line 158
    .line 159
    const/4 v9, 0x0

    .line 160
    const/16 v10, 0x67

    .line 161
    .line 162
    invoke-static/range {v7 .. v12}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    sput-object v5, Lbj/a;->k:Lej/h$f;

    .line 167
    .line 168
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    const-class v12, Ljava/lang/Integer;

    .line 173
    .line 174
    const/4 v9, 0x0

    .line 175
    const/16 v10, 0x68

    .line 176
    .line 177
    invoke-static/range {v7 .. v12}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    sput-object v5, Lbj/a;->l:Lej/h$f;

    .line 182
    .line 183
    sget-object v7, LYi/k;->l:LYi/k;

    .line 184
    .line 185
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    const-class v12, Ljava/lang/Integer;

    .line 190
    .line 191
    const/4 v9, 0x0

    .line 192
    const/16 v10, 0x65

    .line 193
    .line 194
    invoke-static/range {v7 .. v12}, Lej/h;->c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    sput-object v0, Lbj/a;->m:Lej/h$f;

    .line 199
    .line 200
    invoke-static {v7, v2, v1, v4, v3}, Lej/h;->b(Lej/h$d;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    sput-object v0, Lbj/a;->n:Lej/h$f;

    .line 205
    .line 206
    return-void
.end method
