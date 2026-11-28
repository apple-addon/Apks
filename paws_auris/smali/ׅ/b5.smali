.class public final Lׅ/b5;
.super Lׅ/xp0;
.source "_"


# static fields
.field private static final serialVersionUID:J = -0x110827acc929f301L


# virtual methods
.method public final B(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cx0;->B:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final А(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/cx0;->B:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object p1, v2, v3

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    aput-object p2, v2, p1

    .line 11
    .line 12
    aget-object p2, v2, p1

    .line 13
    .line 14
    instance-of v4, p2, Ljava/lang/Throwable;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    check-cast p2, Ljava/lang/Throwable;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object p2, v5

    .line 23
    :goto_0
    new-instance v4, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    const/16 v6, 0x55

    .line 26
    .line 27
    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    :goto_1
    const/16 v7, 0x23

    .line 32
    .line 33
    const-string v8, "Uncaught exception in thread {}: {}"

    .line 34
    .line 35
    if-ge v3, v1, :cond_6

    .line 36
    .line 37
    const-string v9, "{}"

    .line 38
    .line 39
    invoke-virtual {v8, v9, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 40
    .line 41
    .line 42
    move-result v9

    .line 43
    const/4 v10, -0x1

    .line 44
    if-ne v9, v10, :cond_2

    .line 45
    .line 46
    if-nez v6, :cond_1

    .line 47
    .line 48
    new-instance p1, Lׅ/d70;

    .line 49
    .line 50
    invoke-direct {p1, v8, v2, p2}, Lׅ/d70;-><init>(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v4, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    new-instance p1, Lׅ/d70;

    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {p1, v1, v2, p2}, Lׅ/d70;-><init>(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_6

    .line 72
    .line 73
    :cond_2
    if-nez v9, :cond_3

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_3
    add-int/lit8 v7, v9, -0x1

    .line 77
    .line 78
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    const/16 v11, 0x5c

    .line 83
    .line 84
    if-ne v10, v11, :cond_5

    .line 85
    .line 86
    if-lt v9, v1, :cond_4

    .line 87
    .line 88
    add-int/lit8 v10, v9, -0x2

    .line 89
    .line 90
    invoke-virtual {v8, v10}, Ljava/lang/String;->charAt(I)C

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-ne v10, v11, :cond_4

    .line 95
    .line 96
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    aget-object v6, v2, v3

    .line 104
    .line 105
    new-instance v7, Ljava/util/HashMap;

    .line 106
    .line 107
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-static {v4, v6, v7}, Lׅ/lp1;->x(Ljava/lang/StringBuffer;Ljava/lang/Object;Ljava/util/HashMap;)V

    .line 111
    .line 112
    .line 113
    :goto_2
    add-int/lit8 v9, v9, 0x2

    .line 114
    .line 115
    :goto_3
    move v6, v9

    .line 116
    goto :goto_5

    .line 117
    :cond_4
    add-int/lit8 v3, v3, -0x1

    .line 118
    .line 119
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 124
    .line 125
    .line 126
    const/16 v6, 0x7b

    .line 127
    .line 128
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 129
    .line 130
    .line 131
    add-int/lit8 v9, v9, 0x1

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_5
    :goto_4
    invoke-virtual {v8, v6, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 139
    .line 140
    .line 141
    aget-object v6, v2, v3

    .line 142
    .line 143
    new-instance v7, Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-static {v4, v6, v7}, Lׅ/lp1;->x(Ljava/lang/StringBuffer;Ljava/lang/Object;Ljava/util/HashMap;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :goto_5
    add-int/2addr v3, p1

    .line 153
    goto :goto_1

    .line 154
    :cond_6
    invoke-virtual {v8, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    if-ge v3, p1, :cond_7

    .line 162
    .line 163
    new-instance p1, Lׅ/d70;

    .line 164
    .line 165
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-direct {p1, v1, v2, p2}, Lׅ/d70;-><init>(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_7
    new-instance p1, Lׅ/d70;

    .line 174
    .line 175
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-direct {p1, p2, v2, v5}, Lׅ/d70;-><init>(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    :goto_6
    iget-object p1, p1, Lׅ/d70;->В:Ljava/lang/String;

    .line 183
    .line 184
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    return-void
.end method

.method public final В(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cx0;->B:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    return-void
.end method
