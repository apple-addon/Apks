.class public final synthetic Lׅ/X;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r;
.implements Lׅ/a40;
.implements Lׅ/gm1;
.implements Lׅ/kj1;
.implements Lׅ/r81;
.implements Lru/rustore/sdk/core/tasks/OnCompletionListener;
.implements Lׅ/xt;
.implements Lׅ/j81;
.implements Lׅ/wy1;
.implements Lokhttp3/EventListener$Factory;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/X;->B:I

    iput-object p2, p0, Lׅ/X;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;Ljava/io/InputStream;Ljava/lang/String;J)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, Lׅ/X;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/X;->A:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/pb1;Lׅ/ob1;)V
    .locals 0

    .line 3
    const/16 p2, 0x9

    iput p2, p0, Lׅ/X;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/X;->A:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A([I)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/X;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const v2, 0x7f080487

    .line 5
    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v4, Lׅ/cs1;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    array-length v0, p1

    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    aget p1, p1, v3

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v4}, Lׅ/cs1;->M()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, v4, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    invoke-static {p1, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :pswitch_0
    check-cast v4, Lׅ/qr1;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    array-length v0, p1

    .line 43
    if-lez v0, :cond_1

    .line 44
    .line 45
    aget p1, p1, v3

    .line 46
    .line 47
    if-nez p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v4}, Lׅ/qr1;->L()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    iget-object p1, v4, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 54
    .line 55
    invoke-static {p1, v2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 60
    .line 61
    .line 62
    :goto_1
    return-void

    .line 63
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public B(Landroid/os/ParcelFileDescriptor;Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/io/InputStream;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/String;

    .line 6
    .line 7
    sget p2, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->y:I

    .line 8
    .line 9
    const-string p2, ""

    .line 10
    .line 11
    const-string v1, "AAContentProvider"

    .line 12
    .line 13
    new-instance v2, Landroid/util/TypedValue;

    .line 14
    .line 15
    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :try_start_0
    new-instance v3, Ljava/io/FileOutputStream;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v3, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 26
    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/16 p1, 0x4000

    .line 31
    .line 32
    :try_start_1
    new-array p1, p1, [B

    .line 33
    .line 34
    :goto_0
    invoke-virtual {v0, p1}, Ljava/io/InputStream;->read([B)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v4, -0x1

    .line 39
    if-eq v2, v4, :cond_0

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-virtual {v3, p1, v4, v2}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_2

    .line 48
    :cond_0
    :goto_1
    :try_start_2
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_1
    move-exception p1

    .line 53
    move-object v2, v3

    .line 54
    goto :goto_4

    .line 55
    :goto_2
    :try_start_3
    invoke-static {v1, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B()[B

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v3, p1}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catchall_2
    move-exception p1

    .line 67
    :try_start_4
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_1
    invoke-static {}, Lcom/maxmpz/audioplayer/data/aa/AAContentProvider;->B()[B

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v3, p1}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 76
    .line 77
    .line 78
    :goto_3
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 82
    .line 83
    .line 84
    goto :goto_5

    .line 85
    :catchall_3
    move-exception p1

    .line 86
    :goto_4
    :try_start_5
    invoke-static {v1, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 87
    .line 88
    .line 89
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 93
    .line 94
    .line 95
    :goto_5
    return-void

    .line 96
    :catchall_4
    move-exception p1

    .line 97
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 101
    .line 102
    .line 103
    throw p1
.end method

.method public G(IZZ)V
    .locals 5

    .line 1
    iget-object p1, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/o51;

    .line 4
    .line 5
    iget p2, p1, Lׅ/o51;->B:I

    .line 6
    .line 7
    const/4 p3, 0x3

    .line 8
    if-eq p2, p3, :cond_0

    .line 9
    .line 10
    goto/16 :goto_1

    .line 11
    .line 12
    :cond_0
    if-nez p2, :cond_1

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_1
    iget-object p2, p1, Lׅ/o51;->X:Lcom/maxmpz/widget/base/MenuPlaceholderLayout;

    .line 17
    .line 18
    iget-object p3, p2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 19
    .line 20
    iget-object v0, p1, Lׅ/o51;->H:Landroid/view/View;

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :cond_2
    iget-object v1, p1, Lׅ/o51;->р:Ljava/lang/Object;

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_3
    iget-object v2, p1, Lׅ/o51;->P:Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p1, Lׅ/o51;->o:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 38
    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/maxmpz/widget/base/LoadableBehavior;->х()V

    .line 42
    .line 43
    .line 44
    :cond_4
    instance-of v2, v0, Lׅ/i51;

    .line 45
    .line 46
    if-eqz v2, :cond_5

    .line 47
    .line 48
    move-object v2, v0

    .line 49
    check-cast v2, Lׅ/i51;

    .line 50
    .line 51
    invoke-interface {v2}, Lׅ/i51;->U0()V

    .line 52
    .line 53
    .line 54
    :cond_5
    iget-object v2, p1, Lׅ/o51;->p:Lׅ/xd;

    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    if-eqz v2, :cond_6

    .line 58
    .line 59
    iget v4, v2, Lׅ/xd;->B:I

    .line 60
    .line 61
    packed-switch v4, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    iget-object v2, v2, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 65
    .line 66
    check-cast v2, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 67
    .line 68
    const-string v4, "null cannot be cast to non-null type com.maxmpz.widget.player.ListWidgetBase.PopupContext"

    .line 69
    .line 70
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast v1, Lׅ/tl0;

    .line 74
    .line 75
    invoke-virtual {v2, v0, v1, v3}, Lׅ/vl0;->w0(Landroid/view/View;Lׅ/tl0;Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_0
    iget-object v2, v2, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 80
    .line 81
    check-cast v2, Lcom/maxmpz/widget/base/В;

    .line 82
    .line 83
    iput-boolean v3, v2, Lcom/maxmpz/widget/base/В;->b0:Z

    .line 84
    .line 85
    check-cast v1, Lׅ/yd;

    .line 86
    .line 87
    invoke-virtual {v2, v0, v1}, Lcom/maxmpz/widget/base/В;->D1(Landroid/view/View;Lׅ/yd;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    :goto_0
    iget v1, p1, Lׅ/o51;->O:F

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleX(F)V

    .line 93
    .line 94
    .line 95
    iget v1, p1, Lׅ/o51;->о:F

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setScaleY(F)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-ne v1, p2, :cond_7

    .line 105
    .line 106
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 107
    .line 108
    .line 109
    :cond_7
    iget-object p2, p1, Lׅ/o51;->g:Lcom/maxmpz/widget/base/InvisibleView;

    .line 110
    .line 111
    const/4 v1, -0x1

    .line 112
    const/4 v2, 0x0

    .line 113
    if-eqz p2, :cond_a

    .line 114
    .line 115
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    if-eqz v4, :cond_8

    .line 120
    .line 121
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Landroid/view/ViewGroup;

    .line 126
    .line 127
    invoke-virtual {v4, p2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    iget-object v4, p1, Lׅ/o51;->h:Landroid/view/ViewGroup$LayoutParams;

    .line 131
    .line 132
    if-nez v4, :cond_9

    .line 133
    .line 134
    new-instance v4, Landroid/view/ViewGroup$LayoutParams;

    .line 135
    .line 136
    invoke-direct {v4, v3, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 137
    .line 138
    .line 139
    iput-object v4, p1, Lׅ/o51;->h:Landroid/view/ViewGroup$LayoutParams;

    .line 140
    .line 141
    :cond_9
    iget-object v4, p1, Lׅ/o51;->h:Landroid/view/ViewGroup$LayoutParams;

    .line 142
    .line 143
    invoke-virtual {p2, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, v1}, Landroid/view/View;->setId(I)V

    .line 147
    .line 148
    .line 149
    iput-object v2, p1, Lׅ/o51;->g:Lcom/maxmpz/widget/base/InvisibleView;

    .line 150
    .line 151
    :cond_a
    instance-of p2, v0, Landroid/view/ViewGroup;

    .line 152
    .line 153
    if-eqz p2, :cond_b

    .line 154
    .line 155
    check-cast v0, Landroid/view/ViewGroup;

    .line 156
    .line 157
    iget p2, p1, Lׅ/o51;->Р:I

    .line 158
    .line 159
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 160
    .line 161
    .line 162
    :cond_b
    iput-object v2, p1, Lׅ/o51;->o:Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 163
    .line 164
    iput-object v2, p1, Lׅ/o51;->P:Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 165
    .line 166
    iput-object v2, p1, Lׅ/o51;->p:Lׅ/xd;

    .line 167
    .line 168
    iput-object v2, p1, Lׅ/o51;->р:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object v2, p1, Lׅ/o51;->H:Landroid/view/View;

    .line 171
    .line 172
    iput v1, p1, Lׅ/o51;->О:I

    .line 173
    .line 174
    iput v3, p1, Lׅ/o51;->B:I

    .line 175
    .line 176
    const/4 p2, 0x0

    .line 177
    iput p2, p1, Lׅ/o51;->O:F

    .line 178
    .line 179
    iput p2, p1, Lׅ/o51;->о:F

    .line 180
    .line 181
    iput-object v2, p1, Lׅ/o51;->a:Lׅ/f30;

    .line 182
    .line 183
    iput-object v2, p1, Lׅ/o51;->d:Landroid/view/ViewGroup;

    .line 184
    .line 185
    iget-object p2, p1, Lׅ/o51;->С:Lׅ/zb;

    .line 186
    .line 187
    if-eqz p2, :cond_c

    .line 188
    .line 189
    invoke-virtual {p2, p1}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 190
    .line 191
    .line 192
    iput-object v2, p1, Lׅ/o51;->С:Lׅ/zb;

    .line 193
    .line 194
    :cond_c
    invoke-virtual {p3, v3}, Lׅ/rm1;->f(I)Z

    .line 195
    .line 196
    .line 197
    iget p2, p1, Lׅ/o51;->с:I

    .line 198
    .line 199
    if-eqz p2, :cond_d

    .line 200
    .line 201
    iget-object p2, p1, Lׅ/o51;->c:Lcom/maxmpz/widget/MsgBus;

    .line 202
    .line 203
    invoke-interface {p2, p1}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 204
    .line 205
    .line 206
    iget-object p2, p1, Lׅ/o51;->c:Lcom/maxmpz/widget/MsgBus;

    .line 207
    .line 208
    const p3, 0x7f0d0059

    .line 209
    .line 210
    .line 211
    iget v0, p1, Lׅ/o51;->с:I

    .line 212
    .line 213
    invoke-interface {p2, p3, v0, v3, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    iput v3, p1, Lׅ/o51;->с:I

    .line 217
    .line 218
    :cond_d
    :goto_1
    return-void

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public X(Lׅ/z4;ILandroid/os/Bundle;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/a7;

    .line 4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x19

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    if-lt v1, v2, :cond_1

    .line 12
    .line 13
    and-int/2addr p2, v4

    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    :try_start_0
    iget-object p2, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p2, Lׅ/if0;

    .line 19
    .line 20
    invoke-interface {p2}, Lׅ/if0;->x()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    iget-object p2, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p2, Lׅ/if0;

    .line 26
    .line 27
    invoke-interface {p2}, Lׅ/if0;->В()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Landroid/os/Parcelable;

    .line 32
    .line 33
    if-nez p3, :cond_0

    .line 34
    .line 35
    new-instance p3, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance v2, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v2, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 44
    .line 45
    .line 46
    move-object p3, v2

    .line 47
    :goto_0
    const-string v2, "androidx.core.view.extra.INPUT_CONTENT_INFO"

    .line 48
    .line 49
    invoke-virtual {p3, v2, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p1

    .line 54
    const-string p2, "InputConnectionCompat"

    .line 55
    .line 56
    const-string p3, "Can\'t insert content from IME; requestPermission() failed"

    .line 57
    .line 58
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 59
    .line 60
    .line 61
    return v3

    .line 62
    :cond_1
    :goto_1
    new-instance p2, Landroid/content/ClipData;

    .line 63
    .line 64
    iget-object p1, p1, Lׅ/z4;->A:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lׅ/if0;

    .line 67
    .line 68
    invoke-interface {p1}, Lׅ/if0;->getDescription()Landroid/content/ClipDescription;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v5, Landroid/content/ClipData$Item;

    .line 73
    .line 74
    invoke-interface {p1}, Lׅ/if0;->A()Landroid/net/Uri;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-direct {v5, v6}, Landroid/content/ClipData$Item;-><init>(Landroid/net/Uri;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p2, v2, v5}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 82
    .line 83
    .line 84
    const/16 v2, 0x1f

    .line 85
    .line 86
    const/4 v5, 0x2

    .line 87
    if-lt v1, v2, :cond_2

    .line 88
    .line 89
    new-instance v1, Lׅ/eo;

    .line 90
    .line 91
    invoke-direct {v1, p2, v5}, Lׅ/eo;-><init>(Landroid/content/ClipData;I)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_2
    new-instance v1, Lׅ/go;

    .line 96
    .line 97
    invoke-direct {v1}, Lׅ/go;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object p2, v1, Lׅ/go;->B:Ljava/lang/Object;

    .line 101
    .line 102
    iput v5, v1, Lׅ/go;->А:I

    .line 103
    .line 104
    :goto_2
    invoke-interface {p1}, Lׅ/if0;->y()Landroid/net/Uri;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-interface {v1, p1}, Lׅ/fo;->A(Landroid/net/Uri;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1, p3}, Lׅ/fo;->setExtras(Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v1}, Lׅ/fo;->build()Lׅ/io;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {v0, p1}, Lׅ/j72;->Р(Landroid/view/View;Lׅ/io;)Lׅ/io;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-nez p1, :cond_3

    .line 123
    .line 124
    return v4

    .line 125
    :cond_3
    return v3
.end method

.method public create(Lokhttp3/Call;)Lokhttp3/EventListener;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lokhttp3/EventListener;

    .line 4
    .line 5
    const-string v1, "it"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public execute()Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lׅ/X;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v4, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v4, Lׅ/p01;

    .line 12
    .line 13
    iget-object v0, v4, Lׅ/p01;->X:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lׅ/r00;

    .line 16
    .line 17
    check-cast v0, Lׅ/nk1;

    .line 18
    .line 19
    new-instance v5, Lׅ/kw0;

    .line 20
    .line 21
    const/16 v6, 0xc

    .line 22
    .line 23
    invoke-direct {v5, v6}, Lׅ/kw0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v5}, Lׅ/nk1;->А(Lׅ/lk1;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Iterable;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Lׅ/ob;

    .line 47
    .line 48
    iget-object v6, v4, Lׅ/p01;->x:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v6, Lׅ/ls0;

    .line 51
    .line 52
    invoke-virtual {v6, v5, v3, v2}, Lׅ/ls0;->M(Lׅ/ob;IZ)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return-object v1

    .line 57
    :pswitch_0
    check-cast v4, Lׅ/e52;

    .line 58
    .line 59
    iget-object v0, v4, Lׅ/e52;->y:Lׅ/vl;

    .line 60
    .line 61
    check-cast v0, Lׅ/nk1;

    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/nk1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 68
    .line 69
    .line 70
    :try_start_0
    const-string v3, "DELETE FROM log_event_dropped"

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 77
    .line 78
    .line 79
    new-instance v3, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    const-string v4, "UPDATE global_log_event_state SET last_metrics_upload_ms="

    .line 82
    .line 83
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, v0, Lׅ/nk1;->A:Lׅ/zl;

    .line 87
    .line 88
    invoke-interface {v0}, Lׅ/zl;->B()J

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 110
    .line 111
    .line 112
    return-object v1

    .line 113
    :catchall_0
    move-exception v0

    .line 114
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :pswitch_1
    check-cast v4, Lׅ/r00;

    .line 119
    .line 120
    check-cast v4, Lׅ/nk1;

    .line 121
    .line 122
    iget-object v0, v4, Lׅ/nk1;->A:Lׅ/zl;

    .line 123
    .line 124
    invoke-interface {v0}, Lׅ/zl;->B()J

    .line 125
    .line 126
    .line 127
    move-result-wide v0

    .line 128
    iget-object v5, v4, Lׅ/nk1;->x:Lׅ/gb;

    .line 129
    .line 130
    iget-wide v5, v5, Lׅ/gb;->A:J

    .line 131
    .line 132
    sub-long/2addr v0, v5

    .line 133
    invoke-virtual {v4}, Lׅ/nk1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 138
    .line 139
    .line 140
    :try_start_1
    const-string v6, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name"

    .line 141
    .line 142
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    filled-new-array {v0}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v5, v6, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 151
    .line 152
    .line 153
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 154
    :goto_1
    :try_start_2
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-eqz v6, :cond_1

    .line 159
    .line 160
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    int-to-long v8, v6

    .line 169
    sget-object v6, Lׅ/um0;->X:Lׅ/um0;

    .line 170
    .line 171
    invoke-virtual {v4, v8, v9, v6, v7}, Lׅ/nk1;->х(JLׅ/um0;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_1
    :try_start_3
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 176
    .line 177
    .line 178
    const-string v1, "events"

    .line 179
    .line 180
    const-string v2, "timestamp_ms < ?"

    .line 181
    .line 182
    invoke-virtual {v5, v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 190
    .line 191
    .line 192
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    return-object v0

    .line 197
    :catchall_1
    move-exception v0

    .line 198
    goto :goto_2

    .line 199
    :catchall_2
    move-exception v0

    .line 200
    :try_start_4
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 201
    .line 202
    .line 203
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 204
    :goto_2
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 205
    .line 206
    .line 207
    throw v0

    .line 208
    :pswitch_2
    check-cast v4, Lׅ/vl;

    .line 209
    .line 210
    check-cast v4, Lׅ/nk1;

    .line 211
    .line 212
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    sget v0, Lׅ/yl;->х:I

    .line 216
    .line 217
    new-instance v0, Lׅ/p01;

    .line 218
    .line 219
    invoke-direct {v0, v3}, Lׅ/p01;-><init>(I)V

    .line 220
    .line 221
    .line 222
    iput-object v1, v0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 223
    .line 224
    new-instance v3, Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 227
    .line 228
    .line 229
    iput-object v3, v0, Lׅ/p01;->x:Ljava/lang/Object;

    .line 230
    .line 231
    iput-object v1, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 232
    .line 233
    const-string v1, ""

    .line 234
    .line 235
    iput-object v1, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 236
    .line 237
    new-instance v1, Ljava/util/HashMap;

    .line 238
    .line 239
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v3, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped"

    .line 243
    .line 244
    invoke-virtual {v4}, Lׅ/nk1;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 249
    .line 250
    .line 251
    :try_start_5
    new-array v2, v2, [Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v5, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    new-instance v3, Lׅ/cs;

    .line 258
    .line 259
    const/4 v6, 0x3

    .line 260
    invoke-direct {v3, v4, v1, v0, v6}, Lׅ/cs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 261
    .line 262
    .line 263
    invoke-static {v2, v3}, Lׅ/nk1;->x(Landroid/database/Cursor;Lׅ/lk1;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Lׅ/yl;

    .line 268
    .line 269
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 273
    .line 274
    .line 275
    return-object v0

    .line 276
    :catchall_3
    move-exception v0

    .line 277
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 278
    .line 279
    .line 280
    throw v0

    .line 281
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/h22;

    .line 4
    .line 5
    const-string v1, "this$0"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "https://sdk-api.apptracer.ru"

    .line 11
    .line 12
    return-object v0
.end method

.method public onComplete(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/X;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/oo;

    .line 9
    .line 10
    instance-of p1, p1, Lru/rustore/sdk/core/tasks/TaskCancellationException;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, v0, Lׅ/oo;->B:Lkotlin/coroutines/CoroutineContext;

    .line 15
    .line 16
    sget-object v1, Lׅ/ta0;->B:Lׅ/ta0;

    .line 17
    .line 18
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lׅ/hh0;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    check-cast p1, Lׅ/qh0;

    .line 27
    .line 28
    new-instance v0, Lׅ/ih0;

    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/qh0;->X()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v0, v1, v2, p1}, Lׅ/ih0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lׅ/qh0;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lׅ/qh0;->х(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v2, "Scope cannot be cancelled because it does not have a job: "

    .line 47
    .line 48
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_1
    :goto_0
    return-void

    .line 67
    :pswitch_0
    iget-object p1, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p1, Ljava/util/concurrent/CountDownLatch;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_0
    .end packed-switch
.end method

.method public А(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 4
    .line 5
    const v1, 0x7f0d07d3

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne p1, v1, :cond_1

    .line 10
    .line 11
    iget-object p1, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget p1, p1, Lׅ/ep0;->х:I

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    return v2

    .line 19
    :cond_1
    sget v1, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->R:I

    .line 20
    .line 21
    const v1, 0x7f0d07d4

    .line 22
    .line 23
    .line 24
    if-ne p1, v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->u1()Lׅ/jz0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget v1, p1, Lׅ/jz0;->В:I

    .line 31
    .line 32
    iget p1, p1, Lׅ/jz0;->B:I

    .line 33
    .line 34
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->D:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->getSuggestedMinimumHeight()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    :cond_2
    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    add-int/2addr p1, v1

    .line 47
    return p1

    .line 48
    :cond_3
    const v1, 0x7f0d07d5

    .line 49
    .line 50
    .line 51
    if-ne p1, v1, :cond_4

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->u1()Lׅ/jz0;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget p1, p1, Lׅ/jz0;->А:I

    .line 58
    .line 59
    return p1

    .line 60
    :cond_4
    const v1, 0x7f0d07d6

    .line 61
    .line 62
    .line 63
    if-ne p1, v1, :cond_5

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->u1()Lׅ/jz0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget p1, p1, Lׅ/jz0;->A:I

    .line 70
    .line 71
    return p1

    .line 72
    :cond_5
    const v1, 0x7f0d07d7

    .line 73
    .line 74
    .line 75
    if-ne p1, v1, :cond_6

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->u1()Lׅ/jz0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget p1, p1, Lׅ/jz0;->х:I

    .line 82
    .line 83
    return p1

    .line 84
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    sget-object v0, Lׅ/ra0;->B:Lׅ/ra0;

    .line 88
    .line 89
    invoke-virtual {v0, p1}, Lׅ/ra0;->А(I)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    return p1
.end method

.method public В(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/X;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/se0;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/r10;->х:[Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return-object p1

    .line 21
    :pswitch_0
    iget-object v0, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lׅ/q10;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/r10;->х:[Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v0, p1}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    :goto_1
    return-object p1

    .line 36
    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public Х(Lׅ/ls0;)Lׅ/hk;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/X;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lׅ/ik;

    .line 8
    .line 9
    iget-object v3, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Ljava/net/URL;

    .line 12
    .line 13
    const-string v4, "CctTransportBackend"

    .line 14
    .line 15
    invoke-static {v4}, Lׅ/mr;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const/4 v6, 0x4

    .line 20
    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v9, 0x1

    .line 26
    if-eqz v7, :cond_0

    .line 27
    .line 28
    new-array v7, v9, [Ljava/lang/Object;

    .line 29
    .line 30
    aput-object v3, v7, v8

    .line 31
    .line 32
    const-string v10, "Making request to: %s"

    .line 33
    .line 34
    invoke-static {v10, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-static {v5, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/net/HttpURLConnection;

    .line 46
    .line 47
    const/16 v5, 0x7530

    .line 48
    .line 49
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 50
    .line 51
    .line 52
    iget v5, v2, Lׅ/ik;->X:I

    .line 53
    .line 54
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v9}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v8}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 61
    .line 62
    .line 63
    const-string v5, "POST"

    .line 64
    .line 65
    invoke-virtual {v3, v5}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v5, "User-Agent"

    .line 69
    .line 70
    const-string v7, "datatransport/3.1.8 android/"

    .line 71
    .line 72
    invoke-virtual {v3, v5, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v5, "Content-Encoding"

    .line 76
    .line 77
    const-string v7, "gzip"

    .line 78
    .line 79
    invoke-virtual {v3, v5, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v10, "application/json"

    .line 83
    .line 84
    const-string v11, "Content-Type"

    .line 85
    .line 86
    invoke-virtual {v3, v11, v10}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v10, "Accept-Encoding"

    .line 90
    .line 91
    invoke-virtual {v3, v10, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v10, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v10, Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v10, :cond_1

    .line 99
    .line 100
    const-string v12, "X-Goog-Api-Key"

    .line 101
    .line 102
    invoke-virtual {v3, v12, v10}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    :try_start_0
    invoke-virtual {v3}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 106
    .line 107
    .line 108
    move-result-object v14
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lׅ/kz; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    :try_start_1
    new-instance v15, Ljava/util/zip/GZIPOutputStream;

    .line 110
    .line 111
    invoke-direct {v15, v14}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 112
    .line 113
    .line 114
    :try_start_2
    iget-object v2, v2, Lׅ/ik;->В:Lׅ/z4;

    .line 115
    .line 116
    iget-object v0, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Lׅ/bb;

    .line 119
    .line 120
    const/16 v22, 0x0

    .line 121
    .line 122
    new-instance v8, Ljava/io/BufferedWriter;

    .line 123
    .line 124
    new-instance v10, Ljava/io/OutputStreamWriter;

    .line 125
    .line 126
    invoke-direct {v10, v15}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {v8, v10}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 130
    .line 131
    .line 132
    new-instance v16, Lׅ/xh0;

    .line 133
    .line 134
    iget-object v2, v2, Lׅ/z4;->A:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Lׅ/vh0;

    .line 137
    .line 138
    iget-object v10, v2, Lׅ/vh0;->В:Ljava/util/HashMap;

    .line 139
    .line 140
    iget-object v12, v2, Lׅ/vh0;->B:Ljava/util/HashMap;

    .line 141
    .line 142
    iget-object v13, v2, Lׅ/vh0;->А:Lׅ/sh0;

    .line 143
    .line 144
    iget-boolean v2, v2, Lׅ/vh0;->A:Z

    .line 145
    .line 146
    move/from16 v21, v2

    .line 147
    .line 148
    move-object/from16 v17, v8

    .line 149
    .line 150
    move-object/from16 v18, v10

    .line 151
    .line 152
    move-object/from16 v19, v12

    .line 153
    .line 154
    move-object/from16 v20, v13

    .line 155
    .line 156
    invoke-direct/range {v16 .. v21}, Lׅ/xh0;-><init>(Ljava/io/BufferedWriter;Ljava/util/HashMap;Ljava/util/HashMap;Lׅ/sh0;Z)V

    .line 157
    .line 158
    .line 159
    move-object/from16 v2, v16

    .line 160
    .line 161
    invoke-virtual {v2, v0}, Lׅ/xh0;->х(Ljava/lang/Object;)Lׅ/xh0;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2}, Lׅ/xh0;->X()V

    .line 165
    .line 166
    .line 167
    iget-object v0, v2, Lׅ/xh0;->B:Landroid/util/JsonWriter;

    .line 168
    .line 169
    invoke-virtual {v0}, Landroid/util/JsonWriter;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 170
    .line 171
    .line 172
    :try_start_3
    invoke-virtual {v15}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 173
    .line 174
    .line 175
    if-eqz v14, :cond_2

    .line 176
    .line 177
    :try_start_4
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/net/ConnectException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lׅ/kz; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :catch_0
    move-exception v0

    .line 182
    goto/16 :goto_d

    .line 183
    .line 184
    :catch_1
    move-exception v0

    .line 185
    goto/16 :goto_d

    .line 186
    .line 187
    :catch_2
    move-exception v0

    .line 188
    :goto_0
    const-wide/16 v5, 0x0

    .line 189
    .line 190
    const/4 v7, 0x0

    .line 191
    goto/16 :goto_e

    .line 192
    .line 193
    :catch_3
    move-exception v0

    .line 194
    goto :goto_0

    .line 195
    :cond_2
    :goto_1
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-static {v4}, Lׅ/mr;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-static {v8, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    if-eqz v6, :cond_3

    .line 212
    .line 213
    new-array v6, v9, [Ljava/lang/Object;

    .line 214
    .line 215
    aput-object v2, v6, v22

    .line 216
    .line 217
    const-string v2, "Status Code: %d"

    .line 218
    .line 219
    invoke-static {v2, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-static {v8, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    :cond_3
    const-string v2, "Content-Type: %s"

    .line 227
    .line 228
    invoke-virtual {v3, v11}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-static {v6, v4, v2}, Lׅ/mr;->O(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string v2, "Content-Encoding: %s"

    .line 236
    .line 237
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    invoke-static {v6, v4, v2}, Lׅ/mr;->O(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    const/16 v2, 0x12e

    .line 245
    .line 246
    if-eq v0, v2, :cond_b

    .line 247
    .line 248
    const/16 v2, 0x12d

    .line 249
    .line 250
    if-eq v0, v2, :cond_b

    .line 251
    .line 252
    const/16 v2, 0x133

    .line 253
    .line 254
    if-ne v0, v2, :cond_4

    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_4
    const/16 v2, 0xc8

    .line 258
    .line 259
    if-eq v0, v2, :cond_5

    .line 260
    .line 261
    new-instance v2, Lׅ/hk;

    .line 262
    .line 263
    const-wide/16 v3, 0x0

    .line 264
    .line 265
    const/4 v5, 0x0

    .line 266
    invoke-direct {v2, v0, v5, v3, v4}, Lׅ/hk;-><init>(ILjava/net/URL;J)V

    .line 267
    .line 268
    .line 269
    return-object v2

    .line 270
    :cond_5
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    :try_start_5
    invoke-virtual {v3, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-eqz v3, :cond_6

    .line 283
    .line 284
    new-instance v3, Ljava/util/zip/GZIPInputStream;

    .line 285
    .line 286
    invoke-direct {v3, v2}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 287
    .line 288
    .line 289
    goto :goto_2

    .line 290
    :cond_6
    move-object v3, v2

    .line 291
    :goto_2
    :try_start_6
    new-instance v4, Ljava/io/BufferedReader;

    .line 292
    .line 293
    new-instance v5, Ljava/io/InputStreamReader;

    .line 294
    .line 295
    invoke-direct {v5, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 296
    .line 297
    .line 298
    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 299
    .line 300
    .line 301
    invoke-static {v4}, Lׅ/jb;->В(Ljava/io/BufferedReader;)Lׅ/jb;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    iget-wide v4, v4, Lׅ/jb;->В:J

    .line 306
    .line 307
    new-instance v6, Lׅ/hk;

    .line 308
    .line 309
    const/4 v7, 0x0

    .line 310
    invoke-direct {v6, v0, v7, v4, v5}, Lׅ/hk;-><init>(ILjava/net/URL;J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 311
    .line 312
    .line 313
    if-eqz v3, :cond_7

    .line 314
    .line 315
    :try_start_7
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 316
    .line 317
    .line 318
    goto :goto_3

    .line 319
    :catchall_0
    move-exception v0

    .line 320
    move-object v3, v0

    .line 321
    goto :goto_5

    .line 322
    :cond_7
    :goto_3
    if-eqz v2, :cond_8

    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    .line 325
    .line 326
    .line 327
    :cond_8
    return-object v6

    .line 328
    :catchall_1
    move-exception v0

    .line 329
    move-object v4, v0

    .line 330
    if-eqz v3, :cond_9

    .line 331
    .line 332
    :try_start_8
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 333
    .line 334
    .line 335
    goto :goto_4

    .line 336
    :catchall_2
    move-exception v0

    .line 337
    :try_start_9
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 338
    .line 339
    .line 340
    :cond_9
    :goto_4
    throw v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 341
    :goto_5
    if-eqz v2, :cond_a

    .line 342
    .line 343
    :try_start_a
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 344
    .line 345
    .line 346
    goto :goto_6

    .line 347
    :catchall_3
    move-exception v0

    .line 348
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 349
    .line 350
    .line 351
    :cond_a
    :goto_6
    throw v3

    .line 352
    :cond_b
    :goto_7
    const-string v2, "Location"

    .line 353
    .line 354
    invoke-virtual {v3, v2}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    new-instance v3, Lׅ/hk;

    .line 359
    .line 360
    new-instance v4, Ljava/net/URL;

    .line 361
    .line 362
    invoke-direct {v4, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    const-wide/16 v5, 0x0

    .line 366
    .line 367
    invoke-direct {v3, v0, v4, v5, v6}, Lׅ/hk;-><init>(ILjava/net/URL;J)V

    .line 368
    .line 369
    .line 370
    return-object v3

    .line 371
    :catchall_4
    move-exception v0

    .line 372
    move-object v2, v0

    .line 373
    goto :goto_b

    .line 374
    :goto_8
    move-object v2, v0

    .line 375
    goto :goto_9

    .line 376
    :catchall_5
    move-exception v0

    .line 377
    goto :goto_8

    .line 378
    :goto_9
    :try_start_b
    invoke-virtual {v15}, Ljava/io/OutputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 379
    .line 380
    .line 381
    goto :goto_a

    .line 382
    :catchall_6
    move-exception v0

    .line 383
    :try_start_c
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 384
    .line 385
    .line 386
    :goto_a
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 387
    :goto_b
    if-eqz v14, :cond_c

    .line 388
    .line 389
    :try_start_d
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 390
    .line 391
    .line 392
    goto :goto_c

    .line 393
    :catchall_7
    move-exception v0

    .line 394
    :try_start_e
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 395
    .line 396
    .line 397
    :cond_c
    :goto_c
    throw v2
    :try_end_e
    .catch Ljava/net/ConnectException; {:try_start_e .. :try_end_e} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_e .. :try_end_e} :catch_2
    .catch Lׅ/kz; {:try_start_e .. :try_end_e} :catch_1
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_0

    .line 398
    :goto_d
    const-string v2, "Couldn\'t encode request, returning with 400"

    .line 399
    .line 400
    invoke-static {v4, v2, v0}, Lׅ/mr;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 401
    .line 402
    .line 403
    new-instance v0, Lׅ/hk;

    .line 404
    .line 405
    const/16 v2, 0x190

    .line 406
    .line 407
    const-wide/16 v5, 0x0

    .line 408
    .line 409
    const/4 v7, 0x0

    .line 410
    invoke-direct {v0, v2, v7, v5, v6}, Lׅ/hk;-><init>(ILjava/net/URL;J)V

    .line 411
    .line 412
    .line 413
    goto :goto_f

    .line 414
    :goto_e
    const-string v2, "Couldn\'t open connection, returning with 500"

    .line 415
    .line 416
    invoke-static {v4, v2, v0}, Lׅ/mr;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 417
    .line 418
    .line 419
    new-instance v0, Lׅ/hk;

    .line 420
    .line 421
    const/16 v2, 0x1f4

    .line 422
    .line 423
    invoke-direct {v0, v2, v7, v5, v6}, Lׅ/hk;-><init>(ILjava/net/URL;J)V

    .line 424
    .line 425
    .line 426
    :goto_f
    return-object v0
.end method

.method public х(IF)V
    .locals 3

    .line 1
    iget-object p2, p0, Lׅ/X;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lׅ/zo1;

    .line 4
    .line 5
    iget-object p2, p2, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    const/16 v0, 0x9

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const v2, 0x7f0d038b

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, v2, v0, p1, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
