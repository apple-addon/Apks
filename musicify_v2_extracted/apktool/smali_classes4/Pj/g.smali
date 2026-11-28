.class public final LPj/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LPj/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:I

.field public static final c:I

.field public static final d:LUj/y;

.field public static final e:LUj/y;

.field public static final f:LUj/y;

.field public static final g:LUj/y;

.field public static final h:LUj/y;

.field public static final i:LUj/y;

.field public static final j:LUj/y;

.field public static final k:LUj/y;

.field public static final l:LUj/y;

.field public static final m:LUj/y;

.field public static final n:LUj/y;

.field public static final o:LUj/y;

.field public static final p:LUj/y;

.field public static final q:LUj/y;

.field public static final r:LUj/y;

.field public static final s:LUj/y;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LPj/m;

    .line 2
    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    invoke-direct/range {v0 .. v5}, LPj/m;-><init>(JLPj/m;LPj/c;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LPj/g;->a:LPj/m;

    .line 12
    .line 13
    const-string v0, "kotlinx.coroutines.bufferedChannel.segmentSize"

    .line 14
    .line 15
    const/16 v1, 0x20

    .line 16
    .line 17
    const/16 v2, 0xc

    .line 18
    .line 19
    invoke-static {v1, v2, v0}, LBh/b;->i(IILjava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, LPj/g;->b:I

    .line 24
    .line 25
    const-string v0, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations"

    .line 26
    .line 27
    const/16 v1, 0x2710

    .line 28
    .line 29
    invoke-static {v1, v2, v0}, LBh/b;->i(IILjava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, LPj/g;->c:I

    .line 34
    .line 35
    new-instance v0, LUj/y;

    .line 36
    .line 37
    const-string v1, "BUFFERED"

    .line 38
    .line 39
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sput-object v0, LPj/g;->d:LUj/y;

    .line 43
    .line 44
    new-instance v0, LUj/y;

    .line 45
    .line 46
    const-string v1, "SHOULD_BUFFER"

    .line 47
    .line 48
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sput-object v0, LPj/g;->e:LUj/y;

    .line 52
    .line 53
    new-instance v0, LUj/y;

    .line 54
    .line 55
    const-string v1, "S_RESUMING_BY_RCV"

    .line 56
    .line 57
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, LPj/g;->f:LUj/y;

    .line 61
    .line 62
    new-instance v0, LUj/y;

    .line 63
    .line 64
    const-string v1, "RESUMING_BY_EB"

    .line 65
    .line 66
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LPj/g;->g:LUj/y;

    .line 70
    .line 71
    new-instance v0, LUj/y;

    .line 72
    .line 73
    const-string v1, "POISONED"

    .line 74
    .line 75
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    sput-object v0, LPj/g;->h:LUj/y;

    .line 79
    .line 80
    new-instance v0, LUj/y;

    .line 81
    .line 82
    const-string v1, "DONE_RCV"

    .line 83
    .line 84
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sput-object v0, LPj/g;->i:LUj/y;

    .line 88
    .line 89
    new-instance v0, LUj/y;

    .line 90
    .line 91
    const-string v1, "INTERRUPTED_SEND"

    .line 92
    .line 93
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sput-object v0, LPj/g;->j:LUj/y;

    .line 97
    .line 98
    new-instance v0, LUj/y;

    .line 99
    .line 100
    const-string v1, "INTERRUPTED_RCV"

    .line 101
    .line 102
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sput-object v0, LPj/g;->k:LUj/y;

    .line 106
    .line 107
    new-instance v0, LUj/y;

    .line 108
    .line 109
    const-string v1, "CHANNEL_CLOSED"

    .line 110
    .line 111
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    sput-object v0, LPj/g;->l:LUj/y;

    .line 115
    .line 116
    new-instance v0, LUj/y;

    .line 117
    .line 118
    const-string v1, "SUSPEND"

    .line 119
    .line 120
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    sput-object v0, LPj/g;->m:LUj/y;

    .line 124
    .line 125
    new-instance v0, LUj/y;

    .line 126
    .line 127
    const-string v1, "SUSPEND_NO_WAITER"

    .line 128
    .line 129
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sput-object v0, LPj/g;->n:LUj/y;

    .line 133
    .line 134
    new-instance v0, LUj/y;

    .line 135
    .line 136
    const-string v1, "FAILED"

    .line 137
    .line 138
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sput-object v0, LPj/g;->o:LUj/y;

    .line 142
    .line 143
    new-instance v0, LUj/y;

    .line 144
    .line 145
    const-string v1, "NO_RECEIVE_RESULT"

    .line 146
    .line 147
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sput-object v0, LPj/g;->p:LUj/y;

    .line 151
    .line 152
    new-instance v0, LUj/y;

    .line 153
    .line 154
    const-string v1, "CLOSE_HANDLER_CLOSED"

    .line 155
    .line 156
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    sput-object v0, LPj/g;->q:LUj/y;

    .line 160
    .line 161
    new-instance v0, LUj/y;

    .line 162
    .line 163
    const-string v1, "CLOSE_HANDLER_INVOKED"

    .line 164
    .line 165
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    sput-object v0, LPj/g;->r:LUj/y;

    .line 169
    .line 170
    new-instance v0, LUj/y;

    .line 171
    .line 172
    const-string v1, "NO_CLOSE_CAUSE"

    .line 173
    .line 174
    invoke-direct {v0, v1}, LUj/y;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    sput-object v0, LPj/g;->s:LUj/y;

    .line 178
    .line 179
    return-void
.end method

.method public static final a(LNj/j;Ljava/lang/Object;Loi/q;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LNj/j<",
            "-TT;>;TT;",
            "Loi/q<",
            "-",
            "Ljava/lang/Throwable;",
            "-TT;-",
            "Lei/e;",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1, p2}, LNj/j;->f(Ljava/lang/Object;Loi/q;)LUj/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1}, LNj/j;->N(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method
