.class public final LK9/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/s0;


# instance fields
.field public final a:Ljava/io/Serializable;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LK9/c;->a:Ljava/io/Serializable;

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LK9/c;->b:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LK9/c;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LRe/c4;Ljava/lang/String;LRe/h4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LK9/c;->a:Ljava/io/Serializable;

    iput-object p3, p0, LK9/c;->b:Ljava/lang/Object;

    iput-object p1, p0, LK9/c;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 3

    .line 1
    iget-object p1, p0, LK9/c;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LRe/c4;

    .line 4
    .line 5
    invoke-static {p1}, LF9/k;->f(LRe/c4;)V

    .line 6
    .line 7
    .line 8
    const/4 p5, 0x0

    .line 9
    if-nez p4, :cond_0

    .line 10
    .line 11
    :try_start_0
    new-array p4, p5, [B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    :goto_0
    iget-object v0, p0, LK9/c;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LRe/h4;

    .line 20
    .line 21
    const/16 v1, 0xc8

    .line 22
    .line 23
    iget-object p0, p0, LK9/c;->a:Ljava/io/Serializable;

    .line 24
    .line 25
    check-cast p0, Ljava/lang/String;

    .line 26
    .line 27
    if-eq p2, v1, :cond_1

    .line 28
    .line 29
    const/16 v1, 0xcc

    .line 30
    .line 31
    if-ne p2, v1, :cond_3

    .line 32
    .line 33
    :cond_1
    if-nez p3, :cond_3

    .line 34
    .line 35
    :try_start_1
    iget-object p3, p1, LRe/c4;->c:LRe/o;

    .line 36
    .line 37
    invoke-static {p3}, LRe/c4;->t(LRe/Y3;)V

    .line 38
    .line 39
    .line 40
    iget-wide v0, v0, LRe/h4;->a:J

    .line 41
    .line 42
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    invoke-virtual {p3, p4}, LRe/o;->H(Ljava/lang/Long;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, LRe/c4;->j()LRe/m0;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    iget-object p3, p3, LRe/m0;->H:LRe/o0;

    .line 54
    .line 55
    const-string p4, "Successfully uploaded batch from upload queue. appId, status"

    .line 56
    .line 57
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p3, p4, p0, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, LRe/c4;->Y()LRe/j;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    sget-object p3, LRe/I;->L0:LRe/S;

    .line 69
    .line 70
    const/4 p4, 0x0

    .line 71
    invoke-virtual {p2, p4, p3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    iget-object p2, p1, LRe/c4;->b:LRe/p0;

    .line 78
    .line 79
    invoke-static {p2}, LRe/c4;->t(LRe/Y3;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, LRe/p0;->r()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_2

    .line 87
    .line 88
    iget-object p2, p1, LRe/c4;->c:LRe/o;

    .line 89
    .line 90
    invoke-static {p2}, LRe/c4;->t(LRe/Y3;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, p0}, LRe/o;->w0(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_2

    .line 98
    .line 99
    invoke-virtual {p1, p0}, LRe/c4;->Z(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-virtual {p1}, LRe/c4;->K()V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    new-instance v1, Ljava/lang/String;

    .line 108
    .line 109
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 110
    .line 111
    invoke-direct {v1, p4, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result p4

    .line 118
    const/16 v2, 0x20

    .line 119
    .line 120
    invoke-static {v2, p4}, Ljava/lang/Math;->min(II)I

    .line 121
    .line 122
    .line 123
    move-result p4

    .line 124
    invoke-virtual {v1, p5, p4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p4

    .line 128
    invoke-virtual {p1}, LRe/c4;->j()LRe/m0;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    iget-object v1, v1, LRe/m0;->l:LRe/o0;

    .line 133
    .line 134
    const-string v2, "Network upload failed. Will retry later. appId, status, error"

    .line 135
    .line 136
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    if-nez p3, :cond_4

    .line 141
    .line 142
    move-object p3, p4

    .line 143
    :cond_4
    invoke-virtual {v1, v2, p0, p2, p3}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object p0, p1, LRe/c4;->c:LRe/o;

    .line 147
    .line 148
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 149
    .line 150
    .line 151
    iget-wide p2, v0, LRe/h4;->a:J

    .line 152
    .line 153
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p0, p2}, LRe/o;->b0(Ljava/lang/Long;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, LRe/c4;->K()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 161
    .line 162
    .line 163
    :goto_1
    iput-boolean p5, p1, LRe/c4;->W:Z

    .line 164
    .line 165
    invoke-virtual {p1}, LRe/c4;->I()V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :goto_2
    iput-boolean p5, p1, LRe/c4;->W:Z

    .line 170
    .line 171
    invoke-virtual {p1}, LRe/c4;->I()V

    .line 172
    .line 173
    .line 174
    throw p0
.end method
