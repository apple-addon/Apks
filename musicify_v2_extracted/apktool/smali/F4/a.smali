.class public final LF4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# instance fields
.field public final a:LC3/K;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LF4/a;->a:LC3/K;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/16 p4, 0x8

    .line 2
    .line 3
    add-int/2addr p3, p2

    .line 4
    iget-object p0, p0, LF4/a;->a:LC3/K;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p3}, LC3/K;->L([BI)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2}, LC3/K;->N(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {p0}, LC3/K;->a()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-lez p1, :cond_8

    .line 22
    .line 23
    invoke-virtual {p0}, LC3/K;->a()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 p2, 0x0

    .line 28
    const/4 p3, 0x1

    .line 29
    if-lt p1, p4, :cond_0

    .line 30
    .line 31
    move p1, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    move p1, p2

    .line 34
    :goto_1
    const-string v0, "Incomplete Mp4Webvtt Top Level box header found."

    .line 35
    .line 36
    invoke-static {v0, p1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, LC3/K;->m()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0}, LC3/K;->m()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const v2, 0x76747463

    .line 48
    .line 49
    .line 50
    if-ne v0, v2, :cond_7

    .line 51
    .line 52
    sub-int/2addr p1, p4

    .line 53
    const/4 v0, 0x0

    .line 54
    move-object v2, v0

    .line 55
    move-object v3, v2

    .line 56
    :cond_1
    :goto_2
    if-lez p1, :cond_4

    .line 57
    .line 58
    if-lt p1, p4, :cond_2

    .line 59
    .line 60
    move v4, p3

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    move v4, p2

    .line 63
    :goto_3
    const-string v5, "Incomplete vtt cue box header found."

    .line 64
    .line 65
    invoke-static {v5, v4}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, LC3/K;->m()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-virtual {p0}, LC3/K;->m()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    add-int/lit8 p1, p1, -0x8

    .line 77
    .line 78
    sub-int/2addr v4, p4

    .line 79
    iget-object v6, p0, LC3/K;->a:[B

    .line 80
    .line 81
    iget v7, p0, LC3/K;->b:I

    .line 82
    .line 83
    sget v8, LC3/d0;->a:I

    .line 84
    .line 85
    new-instance v8, Ljava/lang/String;

    .line 86
    .line 87
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 88
    .line 89
    invoke-direct {v8, v6, v7, v4, v9}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v4}, LC3/K;->O(I)V

    .line 93
    .line 94
    .line 95
    sub-int/2addr p1, v4

    .line 96
    const v4, 0x73747467

    .line 97
    .line 98
    .line 99
    if-ne v5, v4, :cond_3

    .line 100
    .line 101
    new-instance v3, LF4/f$d;

    .line 102
    .line 103
    invoke-direct {v3}, LF4/f$d;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-static {v8, v3}, LF4/f;->e(Ljava/lang/String;LF4/f$d;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, LF4/f$d;->a()LB3/a$a;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    goto :goto_2

    .line 114
    :cond_3
    const v4, 0x7061796c

    .line 115
    .line 116
    .line 117
    if-ne v5, v4, :cond_1

    .line 118
    .line 119
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    sget-object v4, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 124
    .line 125
    invoke-static {v0, v2, v4}, LF4/f;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Landroid/text/SpannedString;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    if-nez v2, :cond_5

    .line 131
    .line 132
    const-string v2, ""

    .line 133
    .line 134
    :cond_5
    if-eqz v3, :cond_6

    .line 135
    .line 136
    iput-object v2, v3, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 137
    .line 138
    iput-object v0, v3, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 139
    .line 140
    invoke-virtual {v3}, LB3/a$a;->a()LB3/a;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    goto :goto_4

    .line 145
    :cond_6
    sget-object p1, LF4/f;->a:Ljava/util/regex/Pattern;

    .line 146
    .line 147
    new-instance p1, LF4/f$d;

    .line 148
    .line 149
    invoke-direct {p1}, LF4/f$d;-><init>()V

    .line 150
    .line 151
    .line 152
    iput-object v2, p1, LF4/f$d;->c:Ljava/lang/CharSequence;

    .line 153
    .line 154
    invoke-virtual {p1}, LF4/f$d;->a()LB3/a$a;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, LB3/a$a;->a()LB3/a;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    :goto_4
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_7
    sub-int/2addr p1, p4

    .line 168
    invoke-virtual {p0, p1}, LC3/K;->O(I)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_8
    new-instance v0, Lw4/c;

    .line 174
    .line 175
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    invoke-direct/range {v0 .. v5}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 186
    .line 187
    .line 188
    invoke-interface {p5, v0}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    return-void
.end method
