.class public final LT0/A;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final b:LT0/A;

.field public static final c:LT0/A;

.field public static final d:LT0/A;


# instance fields
.field public final a:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "LT0/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LT0/A;

    .line 2
    .line 3
    invoke-direct {v0}, LT0/A;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LT0/A;->b:LT0/A;

    .line 7
    .line 8
    new-instance v0, LT0/A;

    .line 9
    .line 10
    invoke-direct {v0}, LT0/A;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LT0/A;->c:LT0/A;

    .line 14
    .line 15
    new-instance v0, LT0/A;

    .line 16
    .line 17
    invoke-direct {v0}, LT0/A;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LT0/A;->d:LT0/A;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LB0/c;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    new-array v1, v1, [LT0/E;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LT0/A;->a:LB0/c;

    .line 15
    .line 16
    return-void
.end method

.method public static a(LT0/A;)Z
    .locals 13

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, LT0/A;->b:LT0/A;

    .line 5
    .line 6
    const-string v1, "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"

    .line 7
    .line 8
    if-eq p0, v0, :cond_10

    .line 9
    .line 10
    sget-object v0, LT0/A;->c:LT0/A;

    .line 11
    .line 12
    if-eq p0, v0, :cond_f

    .line 13
    .line 14
    iget-object p0, p0, LT0/A;->a:LB0/c;

    .line 15
    .line 16
    iget v0, p0, LB0/c;->c:I

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const-string p0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    .line 22
    .line 23
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    iget-object p0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 30
    .line 31
    move v2, v1

    .line 32
    move v3, v2

    .line 33
    :goto_0
    if-ge v2, v0, :cond_e

    .line 34
    .line 35
    aget-object v4, p0, v2

    .line 36
    .line 37
    check-cast v4, LT0/E;

    .line 38
    .line 39
    invoke-interface {v4}, Lo1/j;->g()LO0/i$c;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    iget-boolean v5, v5, LO0/i$c;->H:Z

    .line 44
    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    const-string v5, "visitChildren called on an unattached node"

    .line 48
    .line 49
    invoke-static {v5}, Ll1/a;->b(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    new-instance v5, LB0/c;

    .line 53
    .line 54
    const/16 v6, 0x10

    .line 55
    .line 56
    new-array v7, v6, [LO0/i$c;

    .line 57
    .line 58
    invoke-direct {v5, v1, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v4}, Lo1/j;->g()LO0/i$c;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    iget-object v7, v7, LO0/i$c;->f:LO0/i$c;

    .line 66
    .line 67
    if-nez v7, :cond_2

    .line 68
    .line 69
    invoke-interface {v4}, Lo1/j;->g()LO0/i$c;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v5, v4}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {v5, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_1
    iget v4, v5, LB0/c;->c:I

    .line 81
    .line 82
    if-eqz v4, :cond_d

    .line 83
    .line 84
    add-int/lit8 v4, v4, -0x1

    .line 85
    .line 86
    invoke-virtual {v5, v4}, LB0/c;->t(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    check-cast v4, LO0/i$c;

    .line 91
    .line 92
    iget v7, v4, LO0/i$c;->d:I

    .line 93
    .line 94
    and-int/lit16 v7, v7, 0x400

    .line 95
    .line 96
    if-nez v7, :cond_4

    .line 97
    .line 98
    invoke-static {v5, v4}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    :goto_2
    if-eqz v4, :cond_3

    .line 103
    .line 104
    iget v7, v4, LO0/i$c;->c:I

    .line 105
    .line 106
    and-int/lit16 v7, v7, 0x400

    .line 107
    .line 108
    if-eqz v7, :cond_c

    .line 109
    .line 110
    const/4 v7, 0x0

    .line 111
    move-object v8, v7

    .line 112
    :goto_3
    if-eqz v4, :cond_3

    .line 113
    .line 114
    instance-of v9, v4, LT0/J;

    .line 115
    .line 116
    const/4 v10, 0x1

    .line 117
    if-eqz v9, :cond_5

    .line 118
    .line 119
    check-cast v4, LT0/J;

    .line 120
    .line 121
    const/4 v9, 0x7

    .line 122
    invoke-virtual {v4, v9}, LT0/J;->v(I)Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-eqz v4, :cond_b

    .line 127
    .line 128
    move v3, v10

    .line 129
    goto :goto_6

    .line 130
    :cond_5
    iget v9, v4, LO0/i$c;->c:I

    .line 131
    .line 132
    and-int/lit16 v9, v9, 0x400

    .line 133
    .line 134
    if-eqz v9, :cond_b

    .line 135
    .line 136
    instance-of v9, v4, Lo1/m;

    .line 137
    .line 138
    if-eqz v9, :cond_b

    .line 139
    .line 140
    move-object v9, v4

    .line 141
    check-cast v9, Lo1/m;

    .line 142
    .line 143
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 144
    .line 145
    move v11, v1

    .line 146
    :goto_4
    if-eqz v9, :cond_a

    .line 147
    .line 148
    iget v12, v9, LO0/i$c;->c:I

    .line 149
    .line 150
    and-int/lit16 v12, v12, 0x400

    .line 151
    .line 152
    if-eqz v12, :cond_9

    .line 153
    .line 154
    add-int/lit8 v11, v11, 0x1

    .line 155
    .line 156
    if-ne v11, v10, :cond_6

    .line 157
    .line 158
    move-object v4, v9

    .line 159
    goto :goto_5

    .line 160
    :cond_6
    if-nez v8, :cond_7

    .line 161
    .line 162
    new-instance v8, LB0/c;

    .line 163
    .line 164
    new-array v12, v6, [LO0/i$c;

    .line 165
    .line 166
    invoke-direct {v8, v1, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_7
    if-eqz v4, :cond_8

    .line 170
    .line 171
    invoke-virtual {v8, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    move-object v4, v7

    .line 175
    :cond_8
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_9
    :goto_5
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_a
    if-ne v11, v10, :cond_b

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_b
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    goto :goto_3

    .line 189
    :cond_c
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_d
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 193
    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_e
    return v3

    .line 197
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 198
    .line 199
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p0

    .line 203
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 204
    .line 205
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p0
.end method
