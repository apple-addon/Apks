.class public final Lׅ/un;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nk0;


# static fields
.field public static K:Ljava/lang/reflect/Field;

.field public static X:I

.field public static x:Ljava/lang/reflect/Field;

.field public static y:Ljava/lang/reflect/Field;


# instance fields
.field public A:Lׅ/ao;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, Lׅ/un;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/ao;I)V
    .locals 0

    .line 2
    iput p2, p0, Lׅ/un;->B:I

    iput-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final В(Lׅ/qk0;Lׅ/ik0;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/un;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p1, Lׅ/ik0;->ON_DESTROY:Lׅ/ik0;

    .line 7
    .line 8
    if-eq p2, p1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    sget p1, Lׅ/un;->X:I

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    const-class p1, Landroid/view/inputmethod/InputMethodManager;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    :try_start_0
    sput v0, Lׅ/un;->X:I

    .line 21
    .line 22
    const-string v0, "mServedView"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lׅ/un;->y:Ljava/lang/reflect/Field;

    .line 29
    .line 30
    invoke-virtual {v0, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "mNextServedView"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lׅ/un;->K:Ljava/lang/reflect/Field;

    .line 40
    .line 41
    invoke-virtual {v0, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 42
    .line 43
    .line 44
    const-string v0, "mH"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    sput-object p1, Lׅ/un;->x:Ljava/lang/reflect/Field;

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 53
    .line 54
    .line 55
    sput p2, Lׅ/un;->X:I
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    nop

    .line 59
    :cond_1
    :goto_0
    sget p1, Lׅ/un;->X:I

    .line 60
    .line 61
    if-ne p1, p2, :cond_5

    .line 62
    .line 63
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 64
    .line 65
    const-string p2, "input_method"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    .line 72
    .line 73
    :try_start_1
    sget-object p2, Lׅ/un;->x:Ljava/lang/reflect/Field;

    .line 74
    .line 75
    invoke-virtual {p2, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_4

    .line 79
    if-nez p2, :cond_2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    monitor-enter p2

    .line 83
    :try_start_2
    sget-object v0, Lׅ/un;->y:Ljava/lang/reflect/Field;

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroid/view/View;
    :try_end_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    .line 91
    if-nez v0, :cond_3

    .line 92
    .line 93
    :try_start_3
    monitor-exit p2

    .line 94
    goto :goto_2

    .line 95
    :catchall_0
    move-exception p1

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    :try_start_4
    sget-object v0, Lׅ/un;->K:Ljava/lang/reflect/Field;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 109
    .line 110
    .line 111
    :try_start_5
    monitor-exit p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 112
    invoke-virtual {p1}, Landroid/view/inputmethod/InputMethodManager;->isActive()Z

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :catch_1
    :try_start_6
    monitor-exit p2

    .line 117
    goto :goto_2

    .line 118
    :catch_2
    monitor-exit p2

    .line 119
    goto :goto_2

    .line 120
    :catch_3
    monitor-exit p2

    .line 121
    goto :goto_2

    .line 122
    :goto_1
    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 123
    throw p1

    .line 124
    :catch_4
    :cond_5
    :goto_2
    return-void

    .line 125
    :pswitch_0
    sget-object v0, Lׅ/ik0;->ON_CREATE:Lׅ/ik0;

    .line 126
    .line 127
    if-ne p2, v0, :cond_6

    .line 128
    .line 129
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 130
    .line 131
    const/16 v0, 0x21

    .line 132
    .line 133
    if-lt p2, v0, :cond_6

    .line 134
    .line 135
    iget-object p2, p0, Lׅ/un;->A:Lׅ/ao;

    .line 136
    .line 137
    iget-object p2, p2, Lׅ/ao;->P:Lׅ/vz0;

    .line 138
    .line 139
    check-cast p1, Lׅ/ao;

    .line 140
    .line 141
    invoke-static {p1}, Lׅ/vn;->В(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    const-string v0, "invoker"

    .line 149
    .line 150
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iput-object p1, p2, Lׅ/vz0;->х:Landroid/window/OnBackInvokedDispatcher;

    .line 154
    .line 155
    iget-boolean p1, p2, Lׅ/vz0;->X:Z

    .line 156
    .line 157
    invoke-virtual {p2, p1}, Lׅ/vz0;->B(Z)V

    .line 158
    .line 159
    .line 160
    :cond_6
    return-void

    .line 161
    :pswitch_1
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 162
    .line 163
    iget-object p2, p1, Lׅ/ao;->H:Lׅ/g82;

    .line 164
    .line 165
    if-nez p2, :cond_8

    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    check-cast p2, Lׅ/xn;

    .line 172
    .line 173
    if-eqz p2, :cond_7

    .line 174
    .line 175
    iget-object p2, p2, Lׅ/xn;->B:Lׅ/g82;

    .line 176
    .line 177
    iput-object p2, p1, Lׅ/ao;->H:Lׅ/g82;

    .line 178
    .line 179
    :cond_7
    iget-object p2, p1, Lׅ/ao;->H:Lׅ/g82;

    .line 180
    .line 181
    if-nez p2, :cond_8

    .line 182
    .line 183
    new-instance p2, Lׅ/g82;

    .line 184
    .line 185
    invoke-direct {p2}, Lׅ/g82;-><init>()V

    .line 186
    .line 187
    .line 188
    iput-object p2, p1, Lׅ/ao;->H:Lׅ/g82;

    .line 189
    .line 190
    :cond_8
    invoke-virtual {p1}, Lׅ/ao;->getLifecycle()Lׅ/kk0;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {p1, p0}, Lׅ/kk0;->B(Lׅ/pk0;)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :pswitch_2
    sget-object p1, Lׅ/ik0;->ON_DESTROY:Lׅ/ik0;

    .line 199
    .line 200
    if-ne p2, p1, :cond_a

    .line 201
    .line 202
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 203
    .line 204
    iget-object p1, p1, Lׅ/ao;->X:Lׅ/sp;

    .line 205
    .line 206
    const/4 p2, 0x0

    .line 207
    iput-object p2, p1, Lׅ/sp;->B:Lׅ/ao;

    .line 208
    .line 209
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-nez p1, :cond_9

    .line 216
    .line 217
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 218
    .line 219
    invoke-virtual {p1}, Lׅ/ao;->getViewModelStore()Lׅ/g82;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1}, Lׅ/g82;->В()V

    .line 224
    .line 225
    .line 226
    :cond_9
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 227
    .line 228
    iget-object p1, p1, Lׅ/ao;->р:Lׅ/yn;

    .line 229
    .line 230
    iget-object p2, p1, Lׅ/yn;->x:Lׅ/ao;

    .line 231
    .line 232
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    invoke-virtual {p2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p2, p1}, Landroid/view/ViewTreeObserver;->removeOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    .line 256
    .line 257
    .line 258
    :cond_a
    return-void

    .line 259
    :pswitch_3
    sget-object p1, Lׅ/ik0;->ON_STOP:Lׅ/ik0;

    .line 260
    .line 261
    if-ne p2, p1, :cond_c

    .line 262
    .line 263
    iget-object p1, p0, Lׅ/un;->A:Lׅ/ao;

    .line 264
    .line 265
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    if-eqz p1, :cond_b

    .line 270
    .line 271
    invoke-virtual {p1}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    goto :goto_3

    .line 276
    :cond_b
    const/4 p1, 0x0

    .line 277
    :goto_3
    if-eqz p1, :cond_c

    .line 278
    .line 279
    invoke-virtual {p1}, Landroid/view/View;->cancelPendingInputEvents()V

    .line 280
    .line 281
    .line 282
    :cond_c
    return-void

    .line 283
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
