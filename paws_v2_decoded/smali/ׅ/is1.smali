.class public final synthetic Lׅ/is1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/lo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/is1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 8

    .line 1
    iget p1, p0, Lׅ/is1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    sget-object v0, Lׅ/q20;->r0:Lׅ/xx1;

    .line 18
    .line 19
    sget-object v1, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 20
    .line 21
    aget-object p2, v1, p2

    .line 22
    .line 23
    iget-object p2, v0, Lׅ/xx1;->B:[Ljava/lang/String;

    .line 24
    .line 25
    sget-object v0, Lׅ/q20;->v0:Lׅ/pt1;

    .line 26
    .line 27
    iget v0, v0, Lׅ/zf0;->А:I

    .line 28
    .line 29
    if-lez p1, :cond_0

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    array-length v1, p2

    .line 34
    mul-int/lit8 v2, p1, 0x2

    .line 35
    .line 36
    if-le v1, v2, :cond_0

    .line 37
    .line 38
    array-length v1, p2

    .line 39
    sub-int/2addr v1, v2

    .line 40
    array-length v2, p2

    .line 41
    invoke-static {p2, v1, v2}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, [Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p2}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    if-nez p1, :cond_1

    .line 52
    .line 53
    const/4 p2, 0x0

    .line 54
    invoke-static {p2}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    iget-object p2, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 58
    .line 59
    iget-object v1, p2, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 60
    .line 61
    new-instance v2, Lׅ/rf;

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-direct {v2, p1, v0, v3, p2}, Lׅ/rf;-><init>(IIILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    :goto_1
    const/4 p1, 0x1

    .line 71
    return p1

    .line 72
    :pswitch_0
    iget-object p1, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 73
    .line 74
    iget-object p2, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 75
    .line 76
    invoke-static {p2}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2}, Lׅ/v02;->х()V

    .line 81
    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    invoke-virtual {p1, p2}, Lׅ/yq1;->l(Z)V

    .line 85
    .line 86
    .line 87
    return p2

    .line 88
    :pswitch_1
    iget-object p1, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 89
    .line 90
    iget-object v0, p1, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 91
    .line 92
    new-instance v1, Lׅ/tq1;

    .line 93
    .line 94
    const/16 v2, 0xa

    .line 95
    .line 96
    invoke-direct {v1, p1, v2, p2}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :pswitch_2
    iget-object p1, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 104
    .line 105
    const/4 p2, 0x1

    .line 106
    invoke-virtual {p1, p2}, Lׅ/yq1;->l(Z)V

    .line 107
    .line 108
    .line 109
    return p2

    .line 110
    :pswitch_3
    move-object v3, p2

    .line 111
    check-cast v3, Ljava/lang/String;

    .line 112
    .line 113
    iget-object p1, p0, Lׅ/is1;->B:Lׅ/lo1;

    .line 114
    .line 115
    iget-object p2, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 116
    .line 117
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-string v1, "__ThemeManager"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lׅ/sv1;

    .line 128
    .line 129
    sget-object v1, Lׅ/q20;->H:Lׅ/fi0;

    .line 130
    .line 131
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 132
    .line 133
    sget-object v2, Lׅ/q20;->Р:Lׅ/ci0;

    .line 134
    .line 135
    iget v2, v2, Lׅ/zf0;->А:I

    .line 136
    .line 137
    const/4 v6, 0x0

    .line 138
    const/4 v7, 0x1

    .line 139
    const/4 v4, 0x1

    .line 140
    const/4 v5, 0x1

    .line 141
    invoke-virtual/range {v0 .. v7}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 142
    .line 143
    .line 144
    const/4 v0, 0x0

    .line 145
    invoke-static {v0}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    invoke-virtual {v1, v2}, Lׅ/m30;->c(Z)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    const-string v1, "__DataAPI"

    .line 159
    .line 160
    invoke-virtual {p2, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    check-cast p2, Lׅ/yq;

    .line 165
    .line 166
    iget-object v1, p2, Lׅ/yq;->А:Lׅ/e10;

    .line 167
    .line 168
    iget-object p2, p2, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 169
    .line 170
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    new-instance v2, Lׅ/r8;

    .line 175
    .line 176
    invoke-virtual {v1}, Lׅ/e10;->B()Lׅ/hd;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    new-instance v4, Lׅ/js1;

    .line 181
    .line 182
    invoke-direct {v4, p1, p2}, Lׅ/js1;-><init>(Lׅ/lo1;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 183
    .line 184
    .line 185
    invoke-direct {v2, v3, v4}, Lׅ/r8;-><init>(Lׅ/a10;Ljava/util/function/Predicate;)V

    .line 186
    .line 187
    .line 188
    new-instance p2, Lׅ/r8;

    .line 189
    .line 190
    iget-object v1, v1, Lׅ/e10;->В:Lׅ/gd;

    .line 191
    .line 192
    new-instance v3, Lׅ/rv;

    .line 193
    .line 194
    const/4 v4, 0x1

    .line 195
    invoke-direct {v3, v4, p1}, Lׅ/rv;-><init>(ILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-direct {p2, v1, v3}, Lׅ/r8;-><init>(Lׅ/a10;Ljava/util/function/Predicate;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2, p2}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2, v0}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 205
    .line 206
    .line 207
    goto/16 :goto_1

    .line 208
    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
