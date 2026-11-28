.class public final Lׅ/vb1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokhttp3/Callback;
.implements Lׅ/d40;
.implements Lׅ/bp1;
.implements Lׅ/sn1;
.implements Lkotlin/Lazy;
.implements Lׅ/mz0;
.implements Lׅ/wz0;
.implements Lׅ/ed1;
.implements Lׅ/be2;


# static fields
.field public static x:Ljava/lang/String;

.field public static y:Lׅ/ip1;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public X:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, Lׅ/vb1;->B:I

    packed-switch p1, :pswitch_data_0

    .line 15
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 17
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    .line 18
    :pswitch_1
    sget-object p1, Lׅ/ga0;->A:Lׅ/ga0;

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 20
    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    .line 21
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    .line 22
    invoke-static {p1}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    new-instance p1, Ljava/util/WeakHashMap;

    .line 23
    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    .line 24
    invoke-static {p1}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    .line 25
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    new-instance p1, Lׅ/lv1;

    const/4 v0, 0x0

    .line 27
    invoke-direct {p1, v0}, Lׅ/lv1;-><init>(I)V

    .line 28
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 29
    new-instance p1, Lׅ/ao0;

    invoke-direct {p1}, Lׅ/ao0;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/vb1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    iput p2, p0, Lׅ/vb1;->B:I

    packed-switch p2, :pswitch_data_0

    .line 32
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Lcom/auris/widget/app/BasePowerWidgetApplication;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lcom/auris/audioplayer/Application;->F:[Ljava/lang/String;

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    const/4 p2, 0x0

    .line 35
    aget-object p1, p1, p2

    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1

    .line 36
    :pswitch_1
    const-string p2, "context"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 38
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 39
    new-instance p1, Lׅ/r22;

    const/4 p2, 0x2

    invoke-direct {p1, p2, p0}, Lׅ/r22;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    .line 40
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 42
    new-instance p1, Lׅ/rb;

    const/16 p2, 0xd

    invoke-direct {p1, p2}, Lׅ/rb;-><init>(I)V

    invoke-static {p1}, Lׅ/c62;->В(Lkotlin/jvm/functions/Function0;)Lׅ/vb1;

    move-result-object p1

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public synthetic constructor <init>(Landroid/content/Context;IZ)V
    .locals 0

    .line 2
    iput p2, p0, Lׅ/vb1;->B:I

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/e72;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, Lׅ/vb1;->B:I

    .line 8
    new-instance v0, Lׅ/e4;

    invoke-direct {v0, p1, p2}, Lׅ/e4;-><init>(Landroid/content/Context;Lׅ/e72;)V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p2, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/viewpager/widget/ViewPager;)V
    .locals 1

    const/16 v0, 0x11

    iput v0, p0, Lׅ/vb1;->B:I

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 50
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/common/images/WebImage;)V
    .locals 1

    const/16 v0, 0x1b

    iput v0, p0, Lׅ/vb1;->B:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p1, Lcom/google/android/gms/common/images/WebImage;->A:Landroid/net/Uri;

    .line 7
    :goto_0
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 3
    iput p2, p0, Lׅ/vb1;->B:I

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 4
    iput p3, p0, Lׅ/vb1;->B:I

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/ic1;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, Lׅ/vb1;->B:I

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 45
    new-instance p1, Lׅ/o01;

    .line 46
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 47
    iput v0, p1, Lׅ/o01;->В:I

    .line 48
    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/rm1;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/vb1;->B:I

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 14
    new-instance v0, Lׅ/pm1;

    invoke-direct {v0, p1}, Lׅ/pm1;-><init>(Lׅ/rm1;)V

    iput-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/О;)V
    .locals 1

    const/16 v0, 0xc

    iput v0, p0, Lׅ/vb1;->B:I

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 31
    new-instance p1, Lׅ/fg1;

    const/16 v0, 0x9

    invoke-direct {p1, v0, p0}, Lׅ/fg1;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    return-void
.end method

.method public static C(Lׅ/vb1;)Ljava/lang/String;
    .locals 11

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "com.google.android.gms.cast.CATEGORY_CAST"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, "/"

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v4, "[A-F0-9]+"

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string p0, "Invalid application ID: "

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :cond_1
    :goto_0
    iget-object p0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Ljava/util/Collection;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x1

    .line 55
    if-eqz p0, :cond_e

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-nez v5, :cond_d

    .line 62
    .line 63
    if-nez v1, :cond_2

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 v5, 0x1

    .line 68
    :goto_1
    if-nez v1, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const/4 v6, 0x1

    .line 81
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_c

    .line 86
    .line 87
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v7}, Lׅ/xj;->B(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    if-nez v6, :cond_4

    .line 97
    .line 98
    const-string v6, ","

    .line 99
    .line 100
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_4
    sget-object v6, Lׅ/xj;->В:Ljava/util/regex/Pattern;

    .line 104
    .line 105
    invoke-virtual {v6, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_5

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_5
    new-instance v6, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 123
    .line 124
    .line 125
    const/4 v8, 0x0

    .line 126
    :goto_3
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    if-ge v8, v9, :cond_b

    .line 131
    .line 132
    invoke-virtual {v7, v8}, Ljava/lang/String;->charAt(I)C

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    const/16 v10, 0x41

    .line 137
    .line 138
    if-lt v9, v10, :cond_6

    .line 139
    .line 140
    const/16 v10, 0x5a

    .line 141
    .line 142
    if-le v9, v10, :cond_a

    .line 143
    .line 144
    :cond_6
    const/16 v10, 0x61

    .line 145
    .line 146
    if-lt v9, v10, :cond_7

    .line 147
    .line 148
    const/16 v10, 0x7a

    .line 149
    .line 150
    if-le v9, v10, :cond_a

    .line 151
    .line 152
    :cond_7
    const/16 v10, 0x30

    .line 153
    .line 154
    if-lt v9, v10, :cond_8

    .line 155
    .line 156
    const/16 v10, 0x39

    .line 157
    .line 158
    if-le v9, v10, :cond_a

    .line 159
    .line 160
    :cond_8
    const/16 v10, 0x5f

    .line 161
    .line 162
    if-eq v9, v10, :cond_a

    .line 163
    .line 164
    const/16 v10, 0x2d

    .line 165
    .line 166
    if-ne v9, v10, :cond_9

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_9
    const/16 v10, 0x2e

    .line 170
    .line 171
    if-eq v9, v10, :cond_a

    .line 172
    .line 173
    const/16 v10, 0x3a

    .line 174
    .line 175
    if-eq v9, v10, :cond_a

    .line 176
    .line 177
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    new-array v10, v4, [Ljava/lang/Object;

    .line 182
    .line 183
    aput-object v9, v10, v3

    .line 184
    .line 185
    const-string v9, "%%%04x"

    .line 186
    .line 187
    invoke-static {v9, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_a
    :goto_4
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_b
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    :goto_6
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    goto/16 :goto_2

    .line 210
    .line 211
    :cond_c
    move v3, v5

    .line 212
    goto :goto_7

    .line 213
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 214
    .line 215
    const-string v0, "Must specify at least one namespace"

    .line 216
    .line 217
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p0

    .line 221
    :cond_e
    if-nez v1, :cond_f

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_f
    const/4 v3, 0x1

    .line 225
    :goto_7
    if-eq v4, v3, :cond_10

    .line 226
    .line 227
    if-nez p0, :cond_10

    .line 228
    .line 229
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    :cond_10
    if-nez p0, :cond_11

    .line 233
    .line 234
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    :cond_11
    const-string p0, "//ALLOW_IPV6"

    .line 238
    .line 239
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0
.end method

.method public static x(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, p2, v0}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p1, p2}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_1
    return-object p0
.end method

.method public static К(Landroid/content/res/Resources;ILjava/util/ArrayList;Ljava/lang/String;Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/io/File;ZIILׅ/di;)V
    .locals 13

    .line 1
    move-object/from16 v9, p10

    .line 2
    .line 3
    const-string v10, "SkinDiscovery"

    .line 4
    .line 5
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 6
    .line 7
    .line 8
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    :goto_0
    :try_start_1
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 v11, 0x1

    .line 14
    if-eq p1, v11, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "skin"

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    const-string v12, " app="

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    :try_start_2
    new-instance v0, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 35
    .line 36
    move/from16 p1, p8

    .line 37
    .line 38
    invoke-direct {v0, p1}, Lcom/auris/audioplayer/plugin/SkinInfo;-><init>(I)V

    .line 39
    .line 40
    .line 41
    move-object v4, p0

    .line 42
    move-object/from16 v5, p3

    .line 43
    .line 44
    move-object/from16 v1, p4

    .line 45
    .line 46
    move-object/from16 v2, p5

    .line 47
    .line 48
    move-object/from16 v6, p6

    .line 49
    .line 50
    move/from16 v7, p7

    .line 51
    .line 52
    move/from16 v8, p9

    .line 53
    .line 54
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/plugin/SkinInfo;->х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Ljava/lang/String;Ljava/io/File;ZI)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    if-nez v9, :cond_1

    .line 61
    .line 62
    iput v11, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->р:I

    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    iput-object p0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 66
    .line 67
    iput-boolean v11, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->О:Z

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget p0, v9, Lׅ/di;->В:I

    .line 71
    .line 72
    iput p0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->р:I

    .line 73
    .line 74
    iget-object p0, v9, Lׅ/di;->А:Ljava/io/Serializable;

    .line 75
    .line 76
    check-cast p0, Ljava/lang/String;

    .line 77
    .line 78
    iput-object p0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 79
    .line 80
    iget-boolean p0, v9, Lׅ/di;->B:Z

    .line 81
    .line 82
    iput-boolean p0, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->О:Z

    .line 83
    .line 84
    :goto_1
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_0
    move-exception v0

    .line 89
    move-object p0, v0

    .line 90
    goto :goto_3

    .line 91
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string p1, "findAPKPluginsForXml bad <skin> definition at "

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-interface {v3}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {v10, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    .line 120
    .line 121
    :goto_2
    :try_start_3
    invoke-interface {v3}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catchall_1
    move-exception v0

    .line 126
    move-object p0, v0

    .line 127
    goto :goto_5

    .line 128
    :cond_3
    move-object/from16 v5, p3

    .line 129
    .line 130
    :try_start_4
    new-instance p0, Ljava/lang/RuntimeException;

    .line 131
    .line 132
    new-instance p2, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v0, "parseIncluded expeced <skin> found="

    .line 138
    .line 139
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string p1, " at "

    .line 146
    .line 147
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-interface {v3}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 171
    :goto_3
    if-eqz v3, :cond_4

    .line 172
    .line 173
    :try_start_5
    invoke-interface {v3}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :catchall_2
    move-exception v0

    .line 178
    move-object p1, v0

    .line 179
    :try_start_6
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    :cond_4
    :goto_4
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 183
    :goto_5
    const-string p1, ""

    .line 184
    .line 185
    invoke-static {v10, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 186
    .line 187
    .line 188
    return-void
.end method


# virtual methods
.method public A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V
    .locals 19

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    const-string v11, ""

    .line 4
    .line 5
    move-object/from16 v12, p0

    .line 6
    .line 7
    iget-object v0, v12, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, v2, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v13, 0x1

    .line 18
    const/4 v14, 0x0

    .line 19
    if-ne v2, v1, :cond_0

    .line 20
    .line 21
    const/4 v7, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v7, 0x0

    .line 24
    :goto_0
    const-string v15, "SkinDiscovery"

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-nez v7, :cond_3

    .line 28
    .line 29
    new-instance v4, Ljava/io/File;

    .line 30
    .line 31
    iget-object v5, v2, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/io/File;->isFile()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/io/File;->canRead()Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v6, v4

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v1, "findAPKPluginsForXml can\'t read publicSourceDir="

    .line 54
    .line 55
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v1, " for packageName="

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v15, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    move-object v6, v1

    .line 78
    :goto_2
    :try_start_0
    invoke-virtual/range {p1 .. p2}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_b

    .line 82
    move/from16 v5, p4

    .line 83
    .line 84
    :try_start_1
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 85
    .line 86
    .line 87
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_9

    .line 88
    :goto_3
    :try_start_2
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    const/4 v9, 0x2

    .line 93
    if-eq v8, v13, :cond_4

    .line 94
    .line 95
    if-eq v8, v9, :cond_4

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_4
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    const-string v10, "skins"

    .line 103
    .line 104
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 108
    const-string v13, " at "

    .line 109
    .line 110
    const-string v9, " app="

    .line 111
    .line 112
    if-eqz v10, :cond_16

    .line 113
    .line 114
    if-eqz v7, :cond_5

    .line 115
    .line 116
    const v8, 0x7fffffff

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_5
    :try_start_3
    const-string v8, "targetBuild"

    .line 121
    .line 122
    invoke-interface {v5, v1, v8, v14}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 123
    .line 124
    .line 125
    move-result v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    .line 126
    :goto_4
    if-nez v7, :cond_6

    .line 127
    .line 128
    :try_start_4
    const-string v10, "verification"

    .line 129
    .line 130
    invoke-interface {v5, v1, v10, v14}, Landroid/util/AttributeSet;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 131
    .line 132
    .line 133
    move-result v10
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 134
    if-eqz v10, :cond_6

    .line 135
    .line 136
    const/4 v10, 0x1

    .line 137
    goto :goto_5

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    move-object v2, v0

    .line 140
    move-object v1, v5

    .line 141
    move-object/from16 v17, v11

    .line 142
    .line 143
    goto/16 :goto_16

    .line 144
    .line 145
    :cond_6
    const/4 v10, 0x0

    .line 146
    :goto_5
    if-eqz v7, :cond_7

    .line 147
    .line 148
    move-object v10, v1

    .line 149
    goto :goto_7

    .line 150
    :cond_7
    :try_start_5
    invoke-static {v0, v3}, Lׅ/qa0;->X(Landroid/content/Context;Ljava/lang/String;)Lׅ/vb1;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-nez v0, :cond_8

    .line 155
    .line 156
    new-instance v0, Lׅ/di;

    .line 157
    .line 158
    const/4 v10, 0x2

    .line 159
    invoke-direct {v0, v1, v10, v14}, Lׅ/di;-><init>(Ljava/lang/String;IZ)V

    .line 160
    .line 161
    .line 162
    goto :goto_6

    .line 163
    :cond_8
    invoke-static {v3, v0}, Lׅ/u31;->В(Ljava/lang/String;Lׅ/vb1;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    sget-object v14, Lׅ/qa0;->B:Lׅ/qa0;

    .line 168
    .line 169
    invoke-virtual {v14, v3, v10, v0, v1}, Lׅ/qa0;->В(Ljava/lang/String;ZLׅ/vb1;Z)I

    .line 170
    .line 171
    .line 172
    move-result v10

    .line 173
    new-instance v14, Lׅ/di;

    .line 174
    .line 175
    iget-object v0, v0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v0, Ljava/lang/String;

    .line 178
    .line 179
    invoke-direct {v14, v0, v10, v1}, Lׅ/di;-><init>(Ljava/lang/String;IZ)V

    .line 180
    .line 181
    .line 182
    move-object v0, v14

    .line 183
    :goto_6
    move-object v10, v0

    .line 184
    :goto_7
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 185
    .line 186
    .line 187
    move-result v14

    .line 188
    :goto_8
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 189
    .line 190
    .line 191
    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 192
    const/4 v1, 0x1

    .line 193
    if-eq v0, v1, :cond_9

    .line 194
    .line 195
    const/4 v1, 0x3

    .line 196
    if-ne v0, v1, :cond_a

    .line 197
    .line 198
    :try_start_6
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 199
    .line 200
    .line 201
    move-result v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 202
    if-le v1, v14, :cond_9

    .line 203
    .line 204
    const/4 v1, 0x3

    .line 205
    goto :goto_9

    .line 206
    :cond_9
    move-object v1, v5

    .line 207
    move-object/from16 v17, v11

    .line 208
    .line 209
    goto/16 :goto_13

    .line 210
    .line 211
    :cond_a
    :goto_9
    if-eq v0, v1, :cond_15

    .line 212
    .line 213
    const/4 v1, 0x4

    .line 214
    if-ne v0, v1, :cond_b

    .line 215
    .line 216
    goto :goto_8

    .line 217
    :cond_b
    :try_start_7
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 222
    .line 223
    .line 224
    move-result v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 225
    const v2, 0x35e57d

    .line 226
    .line 227
    .line 228
    if-eq v1, v2, :cond_f

    .line 229
    .line 230
    const v2, 0x73c954a8

    .line 231
    .line 232
    .line 233
    if-eq v1, v2, :cond_c

    .line 234
    .line 235
    move-object/from16 v2, p3

    .line 236
    .line 237
    move-object v1, v5

    .line 238
    move-object v12, v9

    .line 239
    move-object/from16 v17, v11

    .line 240
    .line 241
    const/4 v11, 0x0

    .line 242
    const/16 v18, 0x0

    .line 243
    .line 244
    move v9, v8

    .line 245
    goto/16 :goto_f

    .line 246
    .line 247
    :cond_c
    :try_start_8
    const-string v1, "include"

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_e

    .line 254
    .line 255
    const-string v0, "file"

    .line 256
    .line 257
    const/4 v1, 0x0

    .line 258
    const/4 v2, 0x0

    .line 259
    invoke-interface {v5, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeResourceValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 260
    .line 261
    .line 262
    move-result v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 263
    if-eqz v0, :cond_d

    .line 264
    .line 265
    move-object/from16 v2, p3

    .line 266
    .line 267
    move-object/from16 v16, v5

    .line 268
    .line 269
    move-object v12, v9

    .line 270
    move-object/from16 v17, v11

    .line 271
    .line 272
    const/16 v18, 0x0

    .line 273
    .line 274
    move-object/from16 v5, p2

    .line 275
    .line 276
    move/from16 v9, p5

    .line 277
    .line 278
    move-object v11, v1

    .line 279
    move v1, v0

    .line 280
    move-object v0, v4

    .line 281
    move-object/from16 v4, p1

    .line 282
    .line 283
    :try_start_9
    invoke-static/range {v0 .. v10}, Lׅ/vb1;->К(Landroid/content/res/Resources;ILjava/util/ArrayList;Ljava/lang/String;Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/io/File;ZIILׅ/di;)V

    .line 284
    .line 285
    .line 286
    move-object v4, v0

    .line 287
    move v9, v8

    .line 288
    :goto_a
    move-object/from16 v2, p3

    .line 289
    .line 290
    move-object/from16 v1, v16

    .line 291
    .line 292
    goto/16 :goto_10

    .line 293
    .line 294
    :catchall_1
    move-exception v0

    .line 295
    :goto_b
    move-object v2, v0

    .line 296
    move-object/from16 v1, v16

    .line 297
    .line 298
    goto/16 :goto_16

    .line 299
    .line 300
    :cond_d
    move-object/from16 v16, v5

    .line 301
    .line 302
    move-object v12, v9

    .line 303
    move-object/from16 v17, v11

    .line 304
    .line 305
    const/16 v18, 0x0

    .line 306
    .line 307
    move-object v11, v1

    .line 308
    move v9, v8

    .line 309
    new-instance v0, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    const-string v1, "findAPKPluginsForXml bad include at "

    .line 315
    .line 316
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-interface/range {v16 .. v16}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 337
    .line 338
    .line 339
    goto :goto_a

    .line 340
    :catchall_2
    move-exception v0

    .line 341
    move-object/from16 v16, v5

    .line 342
    .line 343
    move-object/from16 v17, v11

    .line 344
    .line 345
    goto :goto_b

    .line 346
    :cond_e
    move-object v12, v9

    .line 347
    move-object/from16 v17, v11

    .line 348
    .line 349
    const/4 v11, 0x0

    .line 350
    const/16 v18, 0x0

    .line 351
    .line 352
    move v9, v8

    .line 353
    move-object/from16 v2, p3

    .line 354
    .line 355
    move-object v1, v5

    .line 356
    goto/16 :goto_f

    .line 357
    .line 358
    :cond_f
    move-object/from16 v16, v5

    .line 359
    .line 360
    move-object v12, v9

    .line 361
    move-object/from16 v17, v11

    .line 362
    .line 363
    const/4 v11, 0x0

    .line 364
    const/16 v18, 0x0

    .line 365
    .line 366
    move v9, v8

    .line 367
    :try_start_a
    const-string v1, "skin"

    .line 368
    .line 369
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v1

    .line 373
    if-eqz v1, :cond_12

    .line 374
    .line 375
    new-instance v0, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 376
    .line 377
    invoke-direct {v0, v9}, Lcom/auris/audioplayer/plugin/SkinInfo;-><init>(I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 378
    .line 379
    .line 380
    move-object/from16 v1, p1

    .line 381
    .line 382
    move-object/from16 v2, p2

    .line 383
    .line 384
    move/from16 v8, p5

    .line 385
    .line 386
    move-object v5, v3

    .line 387
    move-object/from16 v3, v16

    .line 388
    .line 389
    :try_start_b
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/plugin/SkinInfo;->х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Landroid/content/res/XmlResourceParser;Landroid/content/res/Resources;Ljava/lang/String;Ljava/io/File;ZI)Z

    .line 390
    .line 391
    .line 392
    move-result v16
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 393
    move-object v1, v3

    .line 394
    move-object v3, v5

    .line 395
    if-eqz v16, :cond_11

    .line 396
    .line 397
    if-nez v10, :cond_10

    .line 398
    .line 399
    const/4 v2, 0x1

    .line 400
    :try_start_c
    iput v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->р:I

    .line 401
    .line 402
    iput-object v11, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 403
    .line 404
    iput-boolean v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->О:Z

    .line 405
    .line 406
    :goto_c
    move-object/from16 v2, p3

    .line 407
    .line 408
    goto :goto_d

    .line 409
    :cond_10
    iget v2, v10, Lׅ/di;->В:I

    .line 410
    .line 411
    iput v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->р:I

    .line 412
    .line 413
    iget-object v2, v10, Lׅ/di;->А:Ljava/io/Serializable;

    .line 414
    .line 415
    check-cast v2, Ljava/lang/String;

    .line 416
    .line 417
    iput-object v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 418
    .line 419
    iget-boolean v2, v10, Lׅ/di;->B:Z

    .line 420
    .line 421
    iput-boolean v2, v0, Lcom/auris/audioplayer/plugin/SkinInfo;->О:Z

    .line 422
    .line 423
    goto :goto_c

    .line 424
    :goto_d
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    goto :goto_10

    .line 428
    :catchall_3
    move-exception v0

    .line 429
    :goto_e
    move-object v2, v0

    .line 430
    goto/16 :goto_16

    .line 431
    .line 432
    :cond_11
    move-object/from16 v2, p3

    .line 433
    .line 434
    new-instance v0, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 437
    .line 438
    .line 439
    const-string v5, "findAPKPluginsForXml bad <skin> definition at "

    .line 440
    .line 441
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 462
    .line 463
    .line 464
    goto :goto_10

    .line 465
    :catchall_4
    move-exception v0

    .line 466
    move-object v1, v3

    .line 467
    goto :goto_e

    .line 468
    :catchall_5
    move-exception v0

    .line 469
    move-object/from16 v1, v16

    .line 470
    .line 471
    goto :goto_e

    .line 472
    :cond_12
    move-object/from16 v2, p3

    .line 473
    .line 474
    move-object/from16 v1, v16

    .line 475
    .line 476
    :goto_f
    new-instance v5, Ljava/lang/StringBuilder;

    .line 477
    .line 478
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 479
    .line 480
    .line 481
    const-string v8, "findAPKPluginsForXml bad tag="

    .line 482
    .line 483
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 510
    .line 511
    .line 512
    :goto_10
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-ne v0, v14, :cond_14

    .line 517
    .line 518
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    :cond_13
    :goto_11
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 523
    .line 524
    .line 525
    move-result v5

    .line 526
    const/4 v8, 0x1

    .line 527
    if-eq v5, v8, :cond_14

    .line 528
    .line 529
    const/4 v8, 0x3

    .line 530
    if-ne v5, v8, :cond_13

    .line 531
    .line 532
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 533
    .line 534
    .line 535
    move-result v5
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 536
    if-le v5, v0, :cond_14

    .line 537
    .line 538
    goto :goto_11

    .line 539
    :cond_14
    move-object/from16 v2, p2

    .line 540
    .line 541
    move-object v5, v1

    .line 542
    move v8, v9

    .line 543
    move-object v9, v12

    .line 544
    move-object/from16 v11, v17

    .line 545
    .line 546
    :goto_12
    move-object/from16 v12, p0

    .line 547
    .line 548
    goto/16 :goto_8

    .line 549
    .line 550
    :catchall_6
    move-exception v0

    .line 551
    move-object v1, v5

    .line 552
    move-object/from16 v17, v11

    .line 553
    .line 554
    goto :goto_e

    .line 555
    :cond_15
    move-object/from16 v2, p3

    .line 556
    .line 557
    move-object v12, v9

    .line 558
    move-object/from16 v17, v11

    .line 559
    .line 560
    const/16 v18, 0x0

    .line 561
    .line 562
    move-object/from16 v2, p2

    .line 563
    .line 564
    goto :goto_12

    .line 565
    :goto_13
    :try_start_d
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 566
    .line 567
    .line 568
    return-void

    .line 569
    :catchall_7
    move-exception v0

    .line 570
    :goto_14
    move-object/from16 v1, v17

    .line 571
    .line 572
    goto :goto_19

    .line 573
    :catch_0
    move-exception v0

    .line 574
    :goto_15
    move-object/from16 v1, v17

    .line 575
    .line 576
    goto :goto_18

    .line 577
    :cond_16
    move-object v1, v5

    .line 578
    move-object v12, v9

    .line 579
    move-object/from16 v17, v11

    .line 580
    .line 581
    :try_start_e
    new-instance v0, Ljava/lang/RuntimeException;

    .line 582
    .line 583
    new-instance v2, Ljava/lang/StringBuilder;

    .line 584
    .line 585
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 586
    .line 587
    .line 588
    const-string v4, "findAPKPluginsForXml XML document must start with <skins> tag, found="

    .line 589
    .line 590
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-interface {v1}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v4

    .line 603
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 620
    :goto_16
    if-eqz v1, :cond_17

    .line 621
    .line 622
    :try_start_f
    invoke-interface {v1}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 623
    .line 624
    .line 625
    goto :goto_17

    .line 626
    :catchall_8
    move-exception v0

    .line 627
    :try_start_10
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 628
    .line 629
    .line 630
    :cond_17
    :goto_17
    throw v2
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 631
    :catchall_9
    move-exception v0

    .line 632
    move-object/from16 v17, v11

    .line 633
    .line 634
    goto :goto_14

    .line 635
    :catch_1
    move-exception v0

    .line 636
    move-object/from16 v17, v11

    .line 637
    .line 638
    goto :goto_15

    .line 639
    :goto_18
    :try_start_11
    invoke-static {v15, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 640
    .line 641
    .line 642
    goto :goto_1a

    .line 643
    :catchall_a
    move-exception v0

    .line 644
    goto :goto_19

    .line 645
    :catchall_b
    move-exception v0

    .line 646
    move-object v1, v11

    .line 647
    :goto_19
    invoke-static {v15, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 648
    .line 649
    .line 650
    :goto_1a
    return-void
.end method

.method public B(Lׅ/sc1;Lׅ/jg0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/lv1;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lׅ/z72;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lׅ/z72;->В()Lׅ/z72;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object p2, v1, Lׅ/z72;->А:Lׅ/jg0;

    .line 21
    .line 22
    iget p1, v1, Lׅ/z72;->В:I

    .line 23
    .line 24
    or-int/lit8 p1, p1, 0x8

    .line 25
    .line 26
    iput p1, v1, Lׅ/z72;->В:I

    .line 27
    .line 28
    return-void
.end method

.method public F(IZZ)V
    .locals 8

    .line 1
    iget p3, p0, Lׅ/vb1;->B:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/zn1;

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Lׅ/qz1;

    .line 11
    .line 12
    const/4 p3, 0x1

    .line 13
    invoke-direct {v1, p2, p3}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p2, Lׅ/yn1;

    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    move-object v0, p2

    .line 22
    check-cast v0, Lׅ/do1;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move v2, p1

    .line 29
    invoke-virtual/range {v0 .. v7}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    iget-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Landroid/app/ActionBar;

    .line 36
    .line 37
    if-nez p2, :cond_0

    .line 38
    .line 39
    iget-object p2, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p2, Landroid/widget/ListView;

    .line 42
    .line 43
    if-eqz p2, :cond_0

    .line 44
    .line 45
    const/16 p3, 0x8

    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/app/ActionBar;->getHeight()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p1, p2}, Landroid/app/ActionBar;->setHideOffset(I)V

    .line 55
    .line 56
    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-virtual {p1, p2}, Landroid/app/ActionBar;->setElevation(F)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public H(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/rm1;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v2, v1, [Lkotlin/Pair;

    .line 7
    .line 8
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, [Lkotlin/Pair;

    .line 13
    .line 14
    invoke-static {v1}, Lׅ/u31;->x([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, v0, Lׅ/rm1;->Х:Landroid/os/Bundle;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v2, v0, Lׅ/rm1;->А:Lׅ/ec0;

    .line 26
    .line 27
    monitor-enter v2

    .line 28
    :try_start_0
    iget-object v0, v0, Lׅ/rm1;->A:Ljava/util/LinkedHashMap;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/String;

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lׅ/om1;

    .line 61
    .line 62
    invoke-interface {v3}, Lׅ/om1;->В()Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const-string v5, "key"

    .line 67
    .line 68
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    monitor-exit v2

    .line 78
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_2

    .line 83
    .line 84
    const-string v0, "androidx.lifecycle.BundlableSavedStateRegistry.key"

    .line 85
    .line 86
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    return-void

    .line 90
    :goto_1
    monitor-exit v2

    .line 91
    throw p1
.end method

.method public K()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/rm1;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/rm1;->В()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public O(Landroid/content/Context;Lׅ/y5;)I
    .locals 5

    .line 1
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p2}, Lׅ/y5;->В()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0, p2}, Lׅ/vb1;->о(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Landroid/util/SparseIntArray;

    .line 22
    .line 23
    monitor-enter v0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    :try_start_0
    invoke-virtual {v0}, Landroid/util/SparseIntArray;->size()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-ge v3, v4, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-le v4, p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Landroid/util/SparseIntArray;->get(I)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, -0x1

    .line 51
    :goto_1
    if-ne v2, v1, :cond_3

    .line 52
    .line 53
    iget-object v1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Lׅ/ga0;

    .line 56
    .line 57
    invoke-virtual {v1, p1, p2}, Lׅ/ha0;->B(Landroid/content/Context;I)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    :cond_3
    invoke-virtual {v0, p2, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 62
    .line 63
    .line 64
    monitor-exit v0

    .line 65
    return v2

    .line 66
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    throw p1
.end method

.method public P(Lׅ/sc1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/lv1;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lׅ/z72;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v0, p1, Lׅ/z72;->В:I

    .line 15
    .line 16
    and-int/lit8 v0, v0, -0x2

    .line 17
    .line 18
    iput v0, p1, Lׅ/z72;->В:I

    .line 19
    .line 20
    return-void
.end method

.method public X(Landroid/view/View;Lׅ/fb2;)Lׅ/fb2;
    .locals 10

    .line 1
    iget v0, p0, Lׅ/vb1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/lw0;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/pu;

    .line 13
    .line 14
    iget v2, v1, Lׅ/pu;->В:I

    .line 15
    .line 16
    iget v3, v1, Lׅ/pu;->B:I

    .line 17
    .line 18
    iget v1, v1, Lׅ/pu;->А:I

    .line 19
    .line 20
    iget-boolean v4, v0, Lׅ/lw0;->A:Z

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/lw0;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 25
    .line 26
    invoke-virtual {p2}, Lׅ/fb2;->A()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    iput v5, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->О:I

    .line 31
    .line 32
    invoke-static {p1}, Lׅ/g12;->х(Landroid/view/View;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    iget-boolean v9, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->H:Z

    .line 49
    .line 50
    if-eqz v9, :cond_0

    .line 51
    .line 52
    invoke-virtual {p2}, Lׅ/fb2;->В()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    iput v6, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->p:I

    .line 57
    .line 58
    add-int/2addr v6, v1

    .line 59
    :cond_0
    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Р:Z

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    if-eqz v5, :cond_1

    .line 64
    .line 65
    move v1, v3

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move v1, v2

    .line 68
    :goto_0
    invoke-virtual {p2}, Lׅ/fb2;->B()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    add-int/2addr v7, v1

    .line 73
    :cond_2
    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->P:Z

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    if-eqz v5, :cond_3

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move v2, v3

    .line 81
    :goto_1
    invoke-virtual {p2}, Lׅ/fb2;->А()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int v8, v1, v2

    .line 86
    .line 87
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-virtual {p1, v7, v1, v8, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 92
    .line 93
    .line 94
    if-eqz v4, :cond_5

    .line 95
    .line 96
    iget-object p1, p2, Lׅ/fb2;->В:Lׅ/eb2;

    .line 97
    .line 98
    invoke-virtual {p1}, Lׅ/eb2;->Х()Lׅ/ag0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iget p1, p1, Lׅ/ag0;->A:I

    .line 103
    .line 104
    iput p1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K:I

    .line 105
    .line 106
    :cond_5
    if-nez v9, :cond_6

    .line 107
    .line 108
    if-eqz v4, :cond_7

    .line 109
    .line 110
    :cond_6
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->k()V

    .line 111
    .line 112
    .line 113
    :cond_7
    return-object p2

    .line 114
    :pswitch_0
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 117
    .line 118
    invoke-static {p1, p2}, Lׅ/t72;->H(Landroid/view/View;Lׅ/fb2;)Lׅ/fb2;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p2, p1, Lׅ/fb2;->В:Lׅ/eb2;

    .line 123
    .line 124
    invoke-virtual {p2}, Lׅ/eb2;->y()Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    if-eqz p2, :cond_8

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_8
    iget-object p2, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast p2, Landroid/graphics/Rect;

    .line 134
    .line 135
    invoke-virtual {p1}, Lׅ/fb2;->B()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    iput v1, p2, Landroid/graphics/Rect;->left:I

    .line 140
    .line 141
    invoke-virtual {p1}, Lׅ/fb2;->A()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    iput v1, p2, Landroid/graphics/Rect;->top:I

    .line 146
    .line 147
    invoke-virtual {p1}, Lׅ/fb2;->А()I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    iput v1, p2, Landroid/graphics/Rect;->right:I

    .line 152
    .line 153
    invoke-virtual {p1}, Lׅ/fb2;->В()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    iput v1, p2, Landroid/graphics/Rect;->bottom:I

    .line 158
    .line 159
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    const/4 v2, 0x0

    .line 164
    :goto_2
    if-ge v2, v1, :cond_9

    .line 165
    .line 166
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-static {v3, p1}, Lׅ/t72;->А(Landroid/view/View;Lׅ/fb2;)Lׅ/fb2;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v3}, Lׅ/fb2;->B()I

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    iget v5, p2, Landroid/graphics/Rect;->left:I

    .line 179
    .line 180
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    iput v4, p2, Landroid/graphics/Rect;->left:I

    .line 185
    .line 186
    invoke-virtual {v3}, Lׅ/fb2;->A()I

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    iget v5, p2, Landroid/graphics/Rect;->top:I

    .line 191
    .line 192
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    iput v4, p2, Landroid/graphics/Rect;->top:I

    .line 197
    .line 198
    invoke-virtual {v3}, Lׅ/fb2;->А()I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    iget v5, p2, Landroid/graphics/Rect;->right:I

    .line 203
    .line 204
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    iput v4, p2, Landroid/graphics/Rect;->right:I

    .line 209
    .line 210
    invoke-virtual {v3}, Lׅ/fb2;->В()I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    iget v4, p2, Landroid/graphics/Rect;->bottom:I

    .line 215
    .line 216
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    iput v3, p2, Landroid/graphics/Rect;->bottom:I

    .line 221
    .line 222
    add-int/lit8 v2, v2, 0x1

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_9
    iget v0, p2, Landroid/graphics/Rect;->left:I

    .line 226
    .line 227
    iget v1, p2, Landroid/graphics/Rect;->top:I

    .line 228
    .line 229
    iget v2, p2, Landroid/graphics/Rect;->right:I

    .line 230
    .line 231
    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    .line 232
    .line 233
    invoke-virtual {p1, v0, v1, v2, p2}, Lׅ/fb2;->х(IIII)Lׅ/fb2;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    :goto_3
    return-object p1

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_0
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ui2;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    check-cast p1, Lׅ/ew2;

    .line 10
    .line 11
    check-cast p2, Lׅ/xz1;

    .line 12
    .line 13
    sget-object v2, Lׅ/ui2;->h:Lׅ/sn0;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/ui2;->Н()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "Not connected to device"

    .line 20
    .line 21
    invoke-static {v3, v2}, Lׅ/uh;->Р(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 25
    .line 26
    sget-object v2, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 27
    .line 28
    new-instance v2, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x1

    .line 32
    const/4 v5, -0x1

    .line 33
    invoke-direct {v2, v5, v5, v3, v4}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lׅ/df2;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/google/android/gms/common/api/ApiMetadata;->у(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v3, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v3, v2}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x5

    .line 57
    invoke-virtual {p1, v1, v3}, Lׅ/vc2;->h0(ILandroid/os/Parcel;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, v0, Lׅ/ui2;->О:Ljava/lang/Object;

    .line 61
    .line 62
    monitor-enter p1

    .line 63
    :try_start_0
    iget-object v1, v0, Lׅ/ui2;->P:Lׅ/xz1;

    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    const/16 v2, 0x7d1

    .line 71
    .line 72
    invoke-direct {v0, v2, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, v0, Lcom/google/android/gms/common/api/Status;->X:Landroid/app/PendingIntent;

    .line 76
    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    new-instance v1, Lׅ/ud1;

    .line 80
    .line 81
    invoke-direct {v1, v0}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    new-instance v1, Lׅ/a6;

    .line 86
    .line 87
    invoke-direct {v1, v0}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 88
    .line 89
    .line 90
    :goto_0
    invoke-virtual {p2, v1}, Lׅ/xz1;->В(Ljava/lang/Exception;)V

    .line 91
    .line 92
    .line 93
    monitor-exit p1

    .line 94
    return-void

    .line 95
    :catchall_0
    move-exception p2

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    iput-object p2, v0, Lׅ/ui2;->P:Lׅ/xz1;

    .line 98
    .line 99
    monitor-exit p1

    .line 100
    return-void

    .line 101
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    throw p2
.end method

.method public get()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v1, Lׅ/kc0;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lׅ/sc0;

    .line 7
    .line 8
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/q91;

    .line 14
    .line 15
    invoke-interface {v0}, Lׅ/q91;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v3, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v5, v3

    .line 22
    check-cast v5, Lׅ/q91;

    .line 23
    .line 24
    move-object v3, v0

    .line 25
    new-instance v0, Lׅ/zl1;

    .line 26
    .line 27
    move-object v4, v3

    .line 28
    check-cast v4, Lׅ/io1;

    .line 29
    .line 30
    sget-object v3, Lׅ/gb;->Х:Lׅ/gb;

    .line 31
    .line 32
    invoke-direct/range {v0 .. v5}, Lׅ/zl1;-><init>(Lׅ/om;Lׅ/om;Lׅ/gb;Lׅ/io1;Lׅ/q91;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 22
    .line 23
    iput-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 24
    .line 25
    :cond_1
    return-object v0
.end method

.method public o(ZLcom/google/android/gms/common/api/Status;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/Map;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 13
    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Map;

    .line 16
    .line 17
    monitor-enter v2

    .line 18
    :try_start_1
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 21
    .line 22
    .line 23
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/util/Map$Entry;

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_0

    .line 57
    .line 58
    :cond_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 63
    .line 64
    invoke-virtual {v2, p2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->q(Lcom/google/android/gms/common/api/Status;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Ljava/util/Map$Entry;

    .line 87
    .line 88
    if-nez p1, :cond_4

    .line 89
    .line 90
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    :cond_4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lׅ/xz1;

    .line 107
    .line 108
    new-instance v2, Lׅ/a6;

    .line 109
    .line 110
    invoke-direct {v2, p2}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v2}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    return-void

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    throw p1

    .line 121
    :catchall_1
    move-exception p1

    .line 122
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 123
    throw p1
.end method

.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lׅ/wb1;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x6

    .line 17
    invoke-static {p1, p2, v0, v1}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const-string v0, "call"

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "response"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    iget-object v0, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/wb1;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lׅ/wb1;->В(Lokhttp3/Response;)Lokio/Socket;

    .line 22
    .line 23
    .line 24
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 25
    invoke-virtual {v2}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string v5, "responseHeaders"

    .line 30
    .line 31
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Lokhttp3/Headers;->size()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x0

    .line 43
    const/4 v13, 0x0

    .line 44
    const/4 v14, 0x0

    .line 45
    const/4 v15, 0x0

    .line 46
    :goto_0
    if-ge v8, v5, :cond_12

    .line 47
    .line 48
    invoke-virtual {v4, v8}, Lokhttp3/Headers;->name(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    const-string v6, "Sec-WebSocket-Extensions"

    .line 53
    .line 54
    invoke-static {v9, v6}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_1

    .line 59
    .line 60
    :cond_0
    move-object/from16 v16, v4

    .line 61
    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :cond_1
    invoke-virtual {v4, v8}, Lokhttp3/Headers;->value(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const/4 v9, 0x0

    .line 69
    :goto_1
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-ge v9, v3, :cond_0

    .line 74
    .line 75
    const/16 v3, 0x2c

    .line 76
    .line 77
    move-object/from16 v16, v4

    .line 78
    .line 79
    const/4 v4, 0x4

    .line 80
    invoke-static {v6, v3, v9, v7, v4}, Lׅ/fc2;->X(Ljava/lang/String;CIII)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    const/16 v4, 0x3b

    .line 85
    .line 86
    invoke-static {v6, v4, v9, v3}, Lׅ/fc2;->Х(Ljava/lang/String;CII)I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    invoke-static {v6, v9, v7}, Lׅ/fc2;->у(Ljava/lang/String;II)I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    invoke-static {v6, v9, v7}, Lׅ/fc2;->К(Ljava/lang/String;II)I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-virtual {v6, v9, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    const/4 v9, 0x1

    .line 103
    add-int/2addr v7, v9

    .line 104
    const-string v9, "permessage-deflate"

    .line 105
    .line 106
    invoke-static {v4, v9}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_11

    .line 111
    .line 112
    if-eqz v10, :cond_2

    .line 113
    .line 114
    const/4 v15, 0x1

    .line 115
    :cond_2
    move v9, v7

    .line 116
    :goto_2
    if-ge v9, v3, :cond_10

    .line 117
    .line 118
    const/16 v4, 0x3b

    .line 119
    .line 120
    invoke-static {v6, v4, v9, v3}, Lׅ/fc2;->Х(Ljava/lang/String;CII)I

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    const/16 v10, 0x3d

    .line 125
    .line 126
    invoke-static {v6, v10, v9, v7}, Lׅ/fc2;->Х(Ljava/lang/String;CII)I

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    invoke-static {v6, v9, v10}, Lׅ/fc2;->у(Ljava/lang/String;II)I

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    invoke-static {v6, v9, v10}, Lׅ/fc2;->К(Ljava/lang/String;II)I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    invoke-virtual {v6, v9, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    if-ge v10, v7, :cond_3

    .line 143
    .line 144
    add-int/lit8 v10, v10, 0x1

    .line 145
    .line 146
    invoke-static {v6, v10, v7}, Lׅ/fc2;->у(Ljava/lang/String;II)I

    .line 147
    .line 148
    .line 149
    move-result v9

    .line 150
    invoke-static {v6, v9, v7}, Lׅ/fc2;->К(Ljava/lang/String;II)I

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    invoke-virtual {v6, v9, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    invoke-static {v9}, Lkotlin/text/StringsKt;->с(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    goto :goto_3

    .line 163
    :cond_3
    const/4 v9, 0x0

    .line 164
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 165
    .line 166
    const-string v10, "client_max_window_bits"

    .line 167
    .line 168
    invoke-static {v4, v10}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    if-eqz v10, :cond_7

    .line 173
    .line 174
    if-eqz v11, :cond_4

    .line 175
    .line 176
    const/4 v15, 0x1

    .line 177
    :cond_4
    if-eqz v9, :cond_5

    .line 178
    .line 179
    invoke-static {v9}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    move-object v11, v4

    .line 184
    goto :goto_4

    .line 185
    :cond_5
    const/4 v11, 0x0

    .line 186
    :goto_4
    if-nez v11, :cond_2

    .line 187
    .line 188
    :cond_6
    :goto_5
    move v9, v7

    .line 189
    const/4 v15, 0x1

    .line 190
    goto :goto_2

    .line 191
    :cond_7
    const-string v10, "client_no_context_takeover"

    .line 192
    .line 193
    invoke-static {v4, v10}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    if-eqz v10, :cond_a

    .line 198
    .line 199
    if-eqz v12, :cond_8

    .line 200
    .line 201
    const/4 v15, 0x1

    .line 202
    :cond_8
    if-eqz v9, :cond_9

    .line 203
    .line 204
    const/4 v15, 0x1

    .line 205
    :cond_9
    move v9, v7

    .line 206
    const/4 v12, 0x1

    .line 207
    goto :goto_2

    .line 208
    :cond_a
    const-string v10, "server_max_window_bits"

    .line 209
    .line 210
    invoke-static {v4, v10}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    if-eqz v10, :cond_d

    .line 215
    .line 216
    if-eqz v13, :cond_b

    .line 217
    .line 218
    const/4 v15, 0x1

    .line 219
    :cond_b
    if-eqz v9, :cond_c

    .line 220
    .line 221
    invoke-static {v9}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    move-object v13, v4

    .line 226
    goto :goto_6

    .line 227
    :cond_c
    const/4 v13, 0x0

    .line 228
    :goto_6
    if-nez v13, :cond_2

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_d
    const-string v10, "server_no_context_takeover"

    .line 232
    .line 233
    invoke-static {v4, v10}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    if-eqz v4, :cond_6

    .line 238
    .line 239
    if-eqz v14, :cond_e

    .line 240
    .line 241
    const/4 v15, 0x1

    .line 242
    :cond_e
    if-eqz v9, :cond_f

    .line 243
    .line 244
    const/4 v15, 0x1

    .line 245
    :cond_f
    move v9, v7

    .line 246
    const/4 v14, 0x1

    .line 247
    goto/16 :goto_2

    .line 248
    .line 249
    :cond_10
    move-object/from16 v4, v16

    .line 250
    .line 251
    const/4 v7, 0x0

    .line 252
    const/4 v10, 0x1

    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :cond_11
    move v9, v7

    .line 256
    move-object/from16 v4, v16

    .line 257
    .line 258
    const/4 v7, 0x0

    .line 259
    const/4 v15, 0x1

    .line 260
    goto/16 :goto_1

    .line 261
    .line 262
    :goto_7
    add-int/lit8 v8, v8, 0x1

    .line 263
    .line 264
    move-object/from16 v4, v16

    .line 265
    .line 266
    const/4 v7, 0x0

    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_12
    new-instance v9, Lׅ/o92;

    .line 270
    .line 271
    invoke-direct/range {v9 .. v15}, Lׅ/o92;-><init>(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V

    .line 272
    .line 273
    .line 274
    iget-object v3, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 275
    .line 276
    check-cast v3, Lׅ/wb1;

    .line 277
    .line 278
    iput-object v9, v3, Lׅ/wb1;->х:Lׅ/o92;

    .line 279
    .line 280
    if-eqz v15, :cond_13

    .line 281
    .line 282
    goto :goto_8

    .line 283
    :cond_13
    if-eqz v11, :cond_14

    .line 284
    .line 285
    goto :goto_8

    .line 286
    :cond_14
    if-eqz v13, :cond_16

    .line 287
    .line 288
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    const/16 v4, 0x8

    .line 293
    .line 294
    if-gt v4, v3, :cond_15

    .line 295
    .line 296
    const/16 v4, 0x10

    .line 297
    .line 298
    if-ge v3, v4, :cond_15

    .line 299
    .line 300
    goto :goto_9

    .line 301
    :cond_15
    :goto_8
    iget-object v3, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v3, Lׅ/wb1;

    .line 304
    .line 305
    monitor-enter v3

    .line 306
    :try_start_1
    iget-object v4, v3, Lׅ/wb1;->р:Ljava/util/ArrayDeque;

    .line 307
    .line 308
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->clear()V

    .line 309
    .line 310
    .line 311
    const-string v4, "unexpected Sec-WebSocket-Extensions in response header"

    .line 312
    .line 313
    const/16 v5, 0x3f2

    .line 314
    .line 315
    invoke-virtual {v3, v5, v4}, Lׅ/wb1;->close(ILjava/lang/String;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 316
    .line 317
    .line 318
    monitor-exit v3

    .line 319
    goto :goto_9

    .line 320
    :catchall_0
    move-exception v0

    .line 321
    monitor-exit v3

    .line 322
    throw v0

    .line 323
    :cond_16
    :goto_9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 324
    .line 325
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 326
    .line 327
    .line 328
    sget-object v4, Lׅ/hc2;->B:Ljava/lang/String;

    .line 329
    .line 330
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    const-string v4, " WebSocket "

    .line 334
    .line 335
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    iget-object v4, v1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v4, Lokhttp3/Request;

    .line 341
    .line 342
    invoke-virtual {v4}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-virtual {v4}, Lokhttp3/HttpUrl;->redact()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    iget-object v4, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v4, Lׅ/wb1;

    .line 360
    .line 361
    new-instance v5, Lׅ/ft0;

    .line 362
    .line 363
    invoke-direct {v5, v0}, Lׅ/ft0;-><init>(Lokio/Socket;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v4, v3, v5}, Lׅ/wb1;->A(Ljava/lang/String;Lׅ/ft0;)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 370
    .line 371
    move-object v3, v0

    .line 372
    check-cast v3, Lׅ/wb1;

    .line 373
    .line 374
    :try_start_2
    iget-object v0, v3, Lׅ/wb1;->B:Lokhttp3/WebSocketListener;

    .line 375
    .line 376
    invoke-virtual {v0, v3, v2}, Lokhttp3/WebSocketListener;->onOpen(Lokhttp3/WebSocket;Lokhttp3/Response;)V

    .line 377
    .line 378
    .line 379
    :goto_a
    iget v0, v3, Lׅ/wb1;->O:I

    .line 380
    .line 381
    const/4 v2, -0x1

    .line 382
    if-ne v0, v2, :cond_17

    .line 383
    .line 384
    iget-object v0, v3, Lׅ/wb1;->К:Lׅ/r92;

    .line 385
    .line 386
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v0}, Lׅ/r92;->В()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 390
    .line 391
    .line 392
    goto :goto_a

    .line 393
    :catchall_1
    move-exception v0

    .line 394
    goto :goto_c

    .line 395
    :catch_0
    move-exception v0

    .line 396
    goto :goto_b

    .line 397
    :cond_17
    invoke-virtual {v3}, Lׅ/wb1;->А()V

    .line 398
    .line 399
    .line 400
    return-void

    .line 401
    :goto_b
    const/4 v2, 0x6

    .line 402
    const/4 v4, 0x0

    .line 403
    :try_start_3
    invoke-static {v3, v0, v4, v2}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 404
    .line 405
    .line 406
    invoke-virtual {v3}, Lׅ/wb1;->А()V

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :goto_c
    invoke-virtual {v3}, Lׅ/wb1;->А()V

    .line 411
    .line 412
    .line 413
    throw v0

    .line 414
    :catch_1
    move-exception v0

    .line 415
    iget-object v3, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 416
    .line 417
    check-cast v3, Lׅ/wb1;

    .line 418
    .line 419
    const/4 v4, 0x4

    .line 420
    invoke-static {v3, v0, v2, v4}, Lׅ/wb1;->B(Lׅ/wb1;Ljava/lang/Exception;Lokhttp3/Response;I)V

    .line 421
    .line 422
    .line 423
    invoke-static {v2}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v2}, Lokhttp3/Response;->socket()Lokio/Socket;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    if-eqz v0, :cond_18

    .line 431
    .line 432
    invoke-interface {v0}, Lokio/Socket;->getSink()Lokio/Sink;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    if-eqz v0, :cond_18

    .line 437
    .line 438
    invoke-static {v0}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 439
    .line 440
    .line 441
    :cond_18
    invoke-virtual {v2}, Lokhttp3/Response;->socket()Lokio/Socket;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    if-eqz v0, :cond_19

    .line 446
    .line 447
    invoke-interface {v0}, Lokio/Socket;->getSource()Lokio/Source;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    if-eqz v0, :cond_19

    .line 452
    .line 453
    invoke-static {v0}, Lׅ/fc2;->B(Ljava/io/Closeable;)V

    .line 454
    .line 455
    .line 456
    :cond_19
    return-void
.end method

.method public p(ILjava/util/ArrayList;)V
    .locals 8

    .line 1
    const-string v0, "SkinDiscovery"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/Context;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/16 v3, 0x80

    .line 16
    .line 17
    invoke-virtual {v1, v3}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Landroid/content/pm/ApplicationInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 36
    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-ne v4, v2, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :try_start_1
    invoke-virtual {p0, v1, v4, p2, p1}, Lׅ/vb1;->х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v5

    .line 48
    :try_start_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v7, "Failed to get resources from skin="

    .line 54
    .line 55
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v4, v4, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-static {v0, v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_1
    move-exception p1

    .line 72
    const-string p2, "Failed to load skins from apks"

    .line 73
    .line 74
    invoke-static {v0, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/vb1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lׅ/vb1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "Lazy value not initialized yet."

    .line 27
    .line 28
    :goto_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_0
    .end packed-switch
.end method

.method public y(Landroid/view/View;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/o01;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ic1;

    .line 8
    .line 9
    invoke-virtual {v1}, Lׅ/ic1;->A()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1}, Lׅ/ic1;->А()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v1, p1}, Lׅ/ic1;->B(Landroid/view/View;)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {v1, p1}, Lׅ/ic1;->В(Landroid/view/View;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput v2, v0, Lׅ/o01;->B:I

    .line 26
    .line 27
    iput v3, v0, Lׅ/o01;->А:I

    .line 28
    .line 29
    iput v4, v0, Lׅ/o01;->A:I

    .line 30
    .line 31
    iput p1, v0, Lׅ/o01;->х:I

    .line 32
    .line 33
    const/16 p1, 0x6003

    .line 34
    .line 35
    iput p1, v0, Lׅ/o01;->В:I

    .line 36
    .line 37
    invoke-virtual {v0}, Lׅ/o01;->В()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method public А([Z)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Lׅ/wg;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/wg;

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lׅ/wg;-><init>(Lׅ/wg;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, v1}, Lׅ/cy0;->f(Ljava/lang/String;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, v1, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 36
    .line 37
    iget-object v1, v1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 38
    .line 39
    const-string v2, "image/png"

    .line 40
    .line 41
    invoke-static {v2, v1}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x0

    .line 46
    aput-boolean v1, p1, v2

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public В(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/vb1;

    .line 4
    .line 5
    iput-object p1, v0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lׅ/gq2;

    .line 10
    .line 11
    iput-object v0, p1, Lׅ/gq2;->K:Lׅ/vb1;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/gq2;->B()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public Н(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/rm1;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/rm1;->В:Lׅ/sm1;

    .line 6
    .line 7
    iget-boolean v2, v0, Lׅ/rm1;->х:Z

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/rm1;->В()V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-interface {v1}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lׅ/sk0;

    .line 19
    .line 20
    iget-object v2, v2, Lׅ/sk0;->А:Lׅ/jk0;

    .line 21
    .line 22
    sget-object v3, Lׅ/jk0;->x:Lׅ/jk0;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-gez v2, :cond_3

    .line 29
    .line 30
    iget-boolean v1, v0, Lׅ/rm1;->X:Z

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    const-string v2, "androidx.lifecycle.BundlableSavedStateRegistry.key"

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-static {v2, p1}, Lׅ/cm2;->C(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_1
    iput-object v1, v0, Lׅ/rm1;->Х:Landroid/os/Bundle;

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    iput-boolean p1, v0, Lׅ/rm1;->X:Z

    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v0, "SavedStateRegistry was already restored."

    .line 58
    .line 59
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1

    .line 63
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string v0, "performRestore cannot be called when owner is "

    .line 66
    .line 67
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v1}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lׅ/sk0;

    .line 75
    .line 76
    iget-object v0, v0, Lׅ/sk0;->А:Lׅ/jk0;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0
.end method

.method public О(ILjava/util/ArrayList;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/content/Context;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const v5, 0x7f160022

    .line 23
    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move v6, p1

    .line 27
    move-object v4, p2

    .line 28
    invoke-virtual/range {v1 .. v6}, Lׅ/vb1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catch_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    const-string p2, "SkinDiscovery"

    .line 35
    .line 36
    const-string v0, "Failed to load skins from apks"

    .line 37
    .line 38
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public Р(Lׅ/sc1;I)Lׅ/jg0;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/lv1;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/lv1;->A(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gez p1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/lv1;->y(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/z72;

    .line 18
    .line 19
    if-eqz v2, :cond_4

    .line 20
    .line 21
    iget v3, v2, Lׅ/z72;->В:I

    .line 22
    .line 23
    and-int v4, v3, p2

    .line 24
    .line 25
    if-eqz v4, :cond_4

    .line 26
    .line 27
    not-int v4, p2

    .line 28
    and-int/2addr v3, v4

    .line 29
    iput v3, v2, Lׅ/z72;->В:I

    .line 30
    .line 31
    const/4 v4, 0x4

    .line 32
    if-ne p2, v4, :cond_1

    .line 33
    .line 34
    iget-object p2, v2, Lׅ/z72;->B:Lׅ/jg0;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/16 v4, 0x8

    .line 38
    .line 39
    if-ne p2, v4, :cond_3

    .line 40
    .line 41
    iget-object p2, v2, Lׅ/z72;->А:Lׅ/jg0;

    .line 42
    .line 43
    :goto_0
    and-int/lit8 v3, v3, 0xc

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lׅ/lv1;->X(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    iput p1, v2, Lׅ/z72;->В:I

    .line 52
    .line 53
    iput-object v1, v2, Lׅ/z72;->B:Lׅ/jg0;

    .line 54
    .line 55
    iput-object v1, v2, Lׅ/z72;->А:Lׅ/jg0;

    .line 56
    .line 57
    sget-object p1, Lׅ/z72;->A:Lׅ/k61;

    .line 58
    .line 59
    invoke-virtual {p1, v2}, Lׅ/k61;->А(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    return-object p2

    .line 63
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 64
    .line 65
    const-string p2, "Must provide flag PRE or POST"

    .line 66
    .line 67
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_4
    :goto_1
    return-object v1
.end method

.method public Х(IIII)Landroid/view/View;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/o01;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ic1;

    .line 8
    .line 9
    invoke-virtual {v1}, Lׅ/ic1;->A()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1}, Lׅ/ic1;->А()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-le p2, p1, :cond_0

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v4, -0x1

    .line 22
    :goto_0
    const/4 v5, 0x0

    .line 23
    :goto_1
    if-eq p1, p2, :cond_3

    .line 24
    .line 25
    iget v6, v1, Lׅ/ic1;->В:I

    .line 26
    .line 27
    packed-switch v6, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    iget-object v6, v1, Lׅ/ic1;->B:Lׅ/kc1;

    .line 31
    .line 32
    invoke-virtual {v6, p1}, Lׅ/kc1;->о(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    goto :goto_2

    .line 37
    :pswitch_0
    iget-object v6, v1, Lׅ/ic1;->B:Lׅ/kc1;

    .line 38
    .line 39
    invoke-virtual {v6, p1}, Lׅ/kc1;->о(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    :goto_2
    invoke-virtual {v1, v6}, Lׅ/ic1;->B(Landroid/view/View;)I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    invoke-virtual {v1, v6}, Lׅ/ic1;->В(Landroid/view/View;)I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    iput v2, v0, Lׅ/o01;->B:I

    .line 52
    .line 53
    iput v3, v0, Lׅ/o01;->А:I

    .line 54
    .line 55
    iput v7, v0, Lׅ/o01;->A:I

    .line 56
    .line 57
    iput v8, v0, Lׅ/o01;->х:I

    .line 58
    .line 59
    if-eqz p3, :cond_1

    .line 60
    .line 61
    iput p3, v0, Lׅ/o01;->В:I

    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/o01;->В()Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_1

    .line 68
    .line 69
    return-object v6

    .line 70
    :cond_1
    if-eqz p4, :cond_2

    .line 71
    .line 72
    iput p4, v0, Lׅ/o01;->В:I

    .line 73
    .line 74
    invoke-virtual {v0}, Lׅ/o01;->В()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_2

    .line 79
    .line 80
    move-object v5, v6

    .line 81
    :cond_2
    add-int/2addr p1, v4

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    return-object v5

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public о(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/util/SparseIntArray;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, -0x1

    .line 7
    :try_start_0
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseIntArray;->get(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    monitor-exit v0

    .line 12
    return p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p1
.end method

.method public р(Lׅ/sc1;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ao0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ao0;->x()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    sub-int/2addr v1, v2

    .line 11
    :goto_0
    if-ltz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lׅ/ao0;->y(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-ne p1, v3, :cond_0

    .line 18
    .line 19
    iget-object v3, v0, Lׅ/ao0;->X:[Ljava/lang/Object;

    .line 20
    .line 21
    aget-object v4, v3, v1

    .line 22
    .line 23
    sget-object v5, Lׅ/cy0;->A:Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v4, v5, :cond_1

    .line 26
    .line 27
    aput-object v5, v3, v1

    .line 28
    .line 29
    iput-boolean v2, v0, Lׅ/ao0;->B:Z

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :goto_1
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lׅ/lv1;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lׅ/z72;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    iput v0, p1, Lׅ/z72;->В:I

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    iput-object v0, p1, Lׅ/z72;->B:Lׅ/jg0;

    .line 52
    .line 53
    iput-object v0, p1, Lׅ/z72;->А:Lׅ/jg0;

    .line 54
    .line 55
    sget-object v0, Lׅ/z72;->A:Lׅ/k61;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lׅ/k61;->А(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public с(Lׅ/kx0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/vb1;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Ljava/util/Map;

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lׅ/xz1;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public у(Ljava/lang/String;Lׅ/sl1;Lׅ/er;)Lׅ/ax1;
    .locals 6

    .line 1
    sget-object v0, Lׅ/ww1;->В:Lׅ/ww1;

    .line 2
    .line 3
    sget-object v1, Lׅ/xw1;->В:Lׅ/xw1;

    .line 4
    .line 5
    const-string v2, "Unexpected CUE parse failure="

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Ljava/lang/Thread;->isInterrupted()Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-nez v4, :cond_6

    .line 16
    .line 17
    sget-boolean v4, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 18
    .line 19
    sget-boolean v4, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    goto/16 :goto_7

    .line 24
    .line 25
    :cond_0
    :try_start_0
    iget-object v4, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v4, Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p2, v4, p1}, Lׅ/sl1;->р(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 30
    .line 31
    .line 32
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_6

    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    goto :goto_6

    .line 36
    :cond_1
    new-instance v4, Lׅ/oe0;

    .line 37
    .line 38
    invoke-direct {v4, p2}, Lׅ/oe0;-><init>(Ljava/io/InputStream;)V

    .line 39
    .line 40
    .line 41
    :try_start_1
    sget-object p2, Lׅ/zk;->В:Ljava/nio/charset/Charset;

    .line 42
    .line 43
    invoke-virtual {p3, v4, p2}, Lׅ/er;->А(Lׅ/oe0;Ljava/nio/charset/Charset;)Lׅ/hr;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    if-nez p2, :cond_2

    .line 48
    .line 49
    sget-object p1, Lׅ/yw1;->В:Lׅ/yw1;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_3

    .line 54
    :catch_0
    move-exception p2

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iput-object p1, p2, Lׅ/hr;->P:Ljava/lang/String;

    .line 57
    .line 58
    new-instance p3, Lׅ/zw1;

    .line 59
    .line 60
    invoke-direct {p3, p2}, Lׅ/zw1;-><init>(Lׅ/hr;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    move-object p1, p3

    .line 64
    :goto_0
    :try_start_2
    invoke-virtual {v4}, Lׅ/oe0;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    .line 66
    .line 67
    goto :goto_5

    .line 68
    :catch_1
    nop

    .line 69
    goto :goto_5

    .line 70
    :goto_1
    :try_start_3
    const-string p3, "StandaloneCueParser"

    .line 71
    .line 72
    new-instance v5, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {p3, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 85
    .line 86
    .line 87
    :try_start_4
    invoke-virtual {v4}, Lׅ/oe0;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :catch_2
    nop

    .line 92
    :goto_2
    move-object p1, v0

    .line 93
    goto :goto_5

    .line 94
    :goto_3
    :try_start_5
    invoke-virtual {v4}, Lׅ/oe0;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 95
    .line 96
    .line 97
    :catch_3
    throw p1

    .line 98
    :catch_4
    :try_start_6
    invoke-virtual {v4}, Lׅ/oe0;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    .line 99
    .line 100
    .line 101
    goto :goto_4

    .line 102
    :catch_5
    nop

    .line 103
    :goto_4
    move-object p1, v1

    .line 104
    :goto_5
    invoke-virtual {v3}, Ljava/lang/Thread;->isInterrupted()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-nez p2, :cond_6

    .line 109
    .line 110
    sget-boolean p2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 111
    .line 112
    sget-boolean p2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 113
    .line 114
    if-eqz p2, :cond_3

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_3
    iget-boolean p2, v4, Lׅ/oe0;->B:Z

    .line 118
    .line 119
    if-eqz p2, :cond_4

    .line 120
    .line 121
    :goto_6
    return-object v1

    .line 122
    :cond_4
    return-object p1

    .line 123
    :catch_6
    nop

    .line 124
    invoke-virtual {v3}, Ljava/lang/Thread;->isInterrupted()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_6

    .line 129
    .line 130
    sget-boolean p1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 131
    .line 132
    sget-boolean p1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 133
    .line 134
    if-eqz p1, :cond_5

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_5
    move-object v0, v1

    .line 138
    :cond_6
    :goto_7
    return-object v0
.end method

.method public х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I
    .locals 11

    .line 1
    iget-object v1, p0, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v6, v1

    .line 4
    check-cast v6, [Ljava/lang/String;

    .line 5
    .line 6
    iget-object v7, p2, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    if-eqz v7, :cond_4

    .line 10
    .line 11
    aget-object v1, v6, v8

    .line 12
    .line 13
    invoke-virtual {v7, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    const/4 v10, 0x0

    .line 18
    :goto_0
    array-length v1, v6

    .line 19
    if-ge v10, v1, :cond_4

    .line 20
    .line 21
    aget-object v1, v6, v10

    .line 22
    .line 23
    invoke-virtual {v7, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    aget-object v1, v6, v10

    .line 30
    .line 31
    invoke-virtual {v7, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const-string v3, "SkinDiscovery"

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string v4, "findExternalApkInfos no meta for app="

    .line 42
    .line 43
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    :goto_1
    const/4 v4, 0x0

    .line 57
    goto :goto_2

    .line 58
    :cond_0
    instance-of v4, v1, Ljava/lang/Integer;

    .line 59
    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    check-cast v1, Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    move v4, v1

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v5, "findExternalApkInfos bad meta type expected int got="

    .line 73
    .line 74
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, " for app="

    .line 81
    .line 82
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :goto_2
    if-eqz v4, :cond_2

    .line 97
    .line 98
    move-object v0, p0

    .line 99
    move-object v1, p1

    .line 100
    move-object v2, p2

    .line 101
    move-object v3, p3

    .line 102
    move v5, p4

    .line 103
    invoke-virtual/range {v0 .. v5}, Lׅ/vb1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 104
    .line 105
    .line 106
    :cond_2
    if-eqz v9, :cond_3

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_4
    :goto_3
    return v8
.end method
