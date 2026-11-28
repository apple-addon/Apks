.class public final synthetic Lׅ/tt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/yp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/tt1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/tt1;->B:Lׅ/yp1;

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
    iget p1, p0, Lׅ/tt1;->В:I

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
    sget-object v0, Lׅ/c40;->p0:Lׅ/dy1;

    .line 18
    .line 19
    sget-object v1, Lׅ/c40;->K:[Lkotlin/reflect/KProperty;

    .line 20
    .line 21
    aget-object p2, v1, p2

    .line 22
    .line 23
    iget-object p2, v0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 24
    .line 25
    sget-object v0, Lׅ/c40;->t0:Lׅ/av1;

    .line 26
    .line 27
    iget v0, v0, Lׅ/qg0;->А:I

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
    invoke-static {p2}, Lׅ/c40;->f([Ljava/lang/String;)V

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
    invoke-static {p2}, Lׅ/c40;->f([Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    iget-object p2, p0, Lׅ/tt1;->B:Lׅ/yp1;

    .line 58
    .line 59
    iget-object v1, p2, Lׅ/js1;->B:Landroid/os/Handler;

    .line 60
    .line 61
    new-instance v2, Lׅ/qf;

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-direct {v2, p1, v0, v3, p2}, Lׅ/qf;-><init>(IIILjava/lang/Object;)V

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
    iget-object p1, p0, Lׅ/tt1;->B:Lׅ/yp1;

    .line 73
    .line 74
    iget-object p2, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 75
    .line 76
    invoke-static {p2}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2}, Lׅ/y02;->х()V

    .line 81
    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    invoke-virtual {p1, p2}, Lׅ/js1;->i(Z)V

    .line 85
    .line 86
    .line 87
    return p2

    .line 88
    :pswitch_1
    iget-object p1, p0, Lׅ/tt1;->B:Lׅ/yp1;

    .line 89
    .line 90
    iget-object v0, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 91
    .line 92
    new-instance v1, Lׅ/us1;

    .line 93
    .line 94
    const/4 v2, 0x5

    .line 95
    invoke-direct {v1, p1, v2, p2}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_2
    iget-object p1, p0, Lׅ/tt1;->B:Lׅ/yp1;

    .line 103
    .line 104
    const/4 p2, 0x1

    .line 105
    invoke-virtual {p1, p2}, Lׅ/js1;->i(Z)V

    .line 106
    .line 107
    .line 108
    return p2

    .line 109
    :pswitch_3
    move-object v3, p2

    .line 110
    check-cast v3, Ljava/lang/String;

    .line 111
    .line 112
    iget-object p1, p0, Lׅ/tt1;->B:Lׅ/yp1;

    .line 113
    .line 114
    iget-object p2, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 115
    .line 116
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const-string v1, "__ThemeManager"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lׅ/wv1;

    .line 127
    .line 128
    sget-object v1, Lׅ/c40;->Н:Lׅ/wi0;

    .line 129
    .line 130
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 131
    .line 132
    sget-object v2, Lׅ/c40;->H:Lׅ/ti0;

    .line 133
    .line 134
    iget v2, v2, Lׅ/qg0;->А:I

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    const/4 v7, 0x1

    .line 138
    const/4 v4, 0x1

    .line 139
    const/4 v5, 0x1

    .line 140
    invoke-virtual/range {v0 .. v7}, Lׅ/wv1;->Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 141
    .line 142
    .line 143
    const/4 v0, 0x0

    .line 144
    invoke-static {v0}, Lׅ/c40;->f([Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sget-object v1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 148
    .line 149
    const/4 v2, 0x0

    .line 150
    invoke-virtual {v1, v2}, Lׅ/y40;->С(Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    const-string v1, "__DataAPI"

    .line 158
    .line 159
    invoke-virtual {p2, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    check-cast p2, Lׅ/fs;

    .line 164
    .line 165
    iget-object v1, p2, Lׅ/fs;->А:Lׅ/p20;

    .line 166
    .line 167
    iget-object p2, p2, Lׅ/fs;->В:Lcom/auris/audioplayer/rest/RestProvider;

    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/auris/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    new-instance v2, Lׅ/t8;

    .line 174
    .line 175
    invoke-virtual {v1}, Lׅ/p20;->B()Lׅ/hd;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    new-instance v4, Lׅ/ut1;

    .line 180
    .line 181
    invoke-direct {v4, p1, p2}, Lׅ/ut1;-><init>(Lׅ/yp1;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {v2, v3, v4}, Lׅ/t8;-><init>(Lׅ/l20;Ljava/util/function/Predicate;)V

    .line 185
    .line 186
    .line 187
    new-instance p2, Lׅ/t8;

    .line 188
    .line 189
    iget-object v1, v1, Lׅ/p20;->В:Lׅ/gd;

    .line 190
    .line 191
    new-instance v3, Lׅ/dx;

    .line 192
    .line 193
    const/4 v4, 0x1

    .line 194
    invoke-direct {v3, p1, v4}, Lׅ/dx;-><init>(Lcom/auris/widget/MsgBusSubscriber;I)V

    .line 195
    .line 196
    .line 197
    invoke-direct {p2, v1, v3}, Lׅ/t8;-><init>(Lׅ/l20;Ljava/util/function/Predicate;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, p2}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, v0}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 204
    .line 205
    .line 206
    goto/16 :goto_1

    .line 207
    .line 208
    nop

    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
