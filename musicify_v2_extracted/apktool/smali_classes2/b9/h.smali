.class public final synthetic Lb9/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lb9/h;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/h;->b:Ljava/lang/Object;

    check-cast p2, Lgi/i;

    iput-object p2, p0, Lb9/h;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, Lb9/h;->a:I

    iput-object p1, p0, Lb9/h;->b:Ljava/lang/Object;

    iput-object p3, p0, Lb9/h;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lb9/h;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lb9/h;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lb9/h;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lz0/t0;

    .line 12
    .line 13
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/util/Map;

    .line 18
    .line 19
    check-cast v1, LD7/p$b;

    .line 20
    .line 21
    iget-object v0, v1, LD7/p$b;->a:LD7/h;

    .line 22
    .line 23
    const-string v1, "trackStates"

    .line 24
    .line 25
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "item"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, LD7/h;->c:LD7/n;

    .line 34
    .line 35
    iget-object v0, v0, LD7/n;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, LD7/u;

    .line 42
    .line 43
    if-nez p0, :cond_0

    .line 44
    .line 45
    sget-object p0, LD7/u$b;->a:LD7/u$b;

    .line 46
    .line 47
    :cond_0
    return-object p0

    .line 48
    :pswitch_0
    sget-object p0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 49
    .line 50
    new-instance v3, Lp0/x0;

    .line 51
    .line 52
    check-cast v1, Lgi/i;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-direct {v3, v1, v4}, Lp0/x0;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 56
    .line 57
    .line 58
    check-cast v2, LNj/G;

    .line 59
    .line 60
    invoke-static {v2, v4, p0, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_1
    check-cast v2, Ljava/util/Date;

    .line 67
    .line 68
    if-eqz v2, :cond_6

    .line 69
    .line 70
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;->e:I

    .line 71
    .line 72
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;

    .line 73
    .line 74
    invoke-virtual {v1}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-eqz p0, :cond_1

    .line 79
    .line 80
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 81
    .line 82
    const-string v4, "yyyy/MM/dd"

    .line 83
    .line 84
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 85
    .line 86
    invoke-direct {v3, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const-string v4, "format(...)"

    .line 94
    .line 95
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iput-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

    .line 99
    .line 100
    :cond_1
    new-instance p0, Ljava/util/GregorianCalendar;

    .line 101
    .line 102
    invoke-direct {p0}, Ljava/util/GregorianCalendar;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v3, v2}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    invoke-virtual {v3, v0}, Ljava/util/Calendar;->get(I)I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    sub-int/2addr v4, v5

    .line 125
    const/4 v5, 0x6

    .line 126
    invoke-virtual {v2, v5}, Ljava/util/Calendar;->get(I)I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    invoke-virtual {p0, v7}, Ljava/util/GregorianCalendar;->isLeapYear(I)Z

    .line 135
    .line 136
    .line 137
    move-result v7

    .line 138
    const/4 v8, 0x2

    .line 139
    if-eqz v7, :cond_2

    .line 140
    .line 141
    invoke-virtual {v2, v8}, Ljava/util/Calendar;->get(I)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-le v2, v0, :cond_2

    .line 146
    .line 147
    add-int/lit8 v6, v6, -0x1

    .line 148
    .line 149
    :cond_2
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-virtual {v3, v0}, Ljava/util/Calendar;->get(I)I

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    invoke-virtual {p0, v5}, Ljava/util/GregorianCalendar;->isLeapYear(I)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_3

    .line 162
    .line 163
    invoke-virtual {v3, v8}, Ljava/util/Calendar;->get(I)I

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    if-le p0, v0, :cond_3

    .line 168
    .line 169
    add-int/lit8 v2, v2, -0x1

    .line 170
    .line 171
    :cond_3
    if-ge v6, v2, :cond_4

    .line 172
    .line 173
    add-int/lit8 v4, v4, -0x1

    .line 174
    .line 175
    :cond_4
    if-ltz v4, :cond_5

    .line 176
    .line 177
    invoke-virtual {v1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getMaximumChildAge()I

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-ge v4, p0, :cond_5

    .line 186
    .line 187
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    const/4 v8, 0x0

    .line 192
    const/4 v9, 0x0

    .line 193
    const v6, 0x7f0a03c7

    .line 194
    .line 195
    .line 196
    const/4 v7, 0x0

    .line 197
    const/16 v10, 0xe

    .line 198
    .line 199
    invoke-static/range {v5 .. v10}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_0

    .line 203
    :cond_5
    const p0, 0x7f1404be

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    const v2, 0x7f1404bd

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    new-instance v3, LBa/k0;

    .line 218
    .line 219
    invoke-direct {v3, v0}, LBa/k0;-><init>(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, p0, v2, v3}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 223
    .line 224
    .line 225
    :cond_6
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object p0

    .line 228
    nop

    .line 229
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
