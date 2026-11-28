.class public final synthetic Lׅ/fv1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/t;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Z

.field public final synthetic H:Ljava/lang/String;

.field public final synthetic K:Landroid/net/Uri;

.field public final synthetic P:Z

.field public final synthetic X:Landroid/content/Context;

.field public final synthetic x:Lׅ/hv1;

.field public final synthetic y:Lkotlin/jvm/functions/Function1;

.field public final synthetic Р:Z

.field public final synthetic р:Z


# direct methods
.method public synthetic constructor <init>(ZILandroid/content/Context;Lׅ/hv1;Lkotlin/jvm/functions/Function1;Landroid/net/Uri;Ljava/lang/String;ZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/fv1;->B:Z

    .line 5
    .line 6
    iput p2, p0, Lׅ/fv1;->A:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/fv1;->X:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/fv1;->x:Lׅ/hv1;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/fv1;->y:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    iput-object p6, p0, Lׅ/fv1;->K:Landroid/net/Uri;

    .line 15
    .line 16
    iput-object p7, p0, Lׅ/fv1;->H:Ljava/lang/String;

    .line 17
    .line 18
    iput-boolean p8, p0, Lׅ/fv1;->Р:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lׅ/fv1;->P:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lׅ/fv1;->р:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final В(ZJIILׅ/bh;Ljava/lang/Object;)Z
    .locals 13

    .line 1
    new-instance v8, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2
    .line 3
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    move-object/from16 p1, p6

    .line 7
    .line 8
    instance-of v0, p1, Lׅ/yg;

    .line 9
    .line 10
    iget-boolean v4, p0, Lׅ/fv1;->B:Z

    .line 11
    .line 12
    const-string v1, ""

    .line 13
    .line 14
    const-string v2, "ShortcutHelper"

    .line 15
    .line 16
    const/16 v3, 0x100

    .line 17
    .line 18
    const/4 v12, 0x0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/bh;->A()Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    :try_start_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v12}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 36
    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    new-instance p1, Lׅ/wg;

    .line 42
    .line 43
    invoke-direct {p1}, Lׅ/wg;-><init>()V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x5

    .line 47
    iput v0, p1, Lׅ/wg;->A:I

    .line 48
    .line 49
    invoke-virtual {p1, v3}, Lׅ/wg;->В(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Landroid/graphics/Bitmap;

    .line 55
    .line 56
    invoke-static {v0, p1}, Lׅ/xg;->B(Landroid/graphics/Bitmap;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move-object p1, v0

    .line 65
    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :cond_0
    :goto_0
    iget-object p1, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 69
    .line 70
    iget v7, p0, Lׅ/fv1;->A:I

    .line 71
    .line 72
    iget-object v5, p0, Lׅ/fv1;->X:Landroid/content/Context;

    .line 73
    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    if-eqz v7, :cond_2

    .line 77
    .line 78
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, v7}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_2

    .line 95
    .line 96
    new-instance p1, Landroid/graphics/Canvas;

    .line 97
    .line 98
    invoke-direct {p1}, Landroid/graphics/Canvas;-><init>()V

    .line 99
    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    :try_start_1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 103
    .line 104
    invoke-static {v3, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, v7}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    if-eqz v9, :cond_1

    .line 116
    .line 117
    invoke-virtual {v9, v12, v12, v3, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 124
    .line 125
    .line 126
    move-object v6, v0

    .line 127
    goto :goto_3

    .line 128
    :catchall_1
    move-exception v0

    .line 129
    goto :goto_2

    .line 130
    :cond_1
    :goto_1
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :goto_2
    :try_start_2
    invoke-static {v2, v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :goto_3
    iput-object v6, v8, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :catchall_2
    move-exception v0

    .line 142
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 143
    .line 144
    .line 145
    throw v0

    .line 146
    :cond_2
    :goto_4
    iget-object v2, p0, Lׅ/fv1;->x:Lׅ/hv1;

    .line 147
    .line 148
    iget-object p1, v2, Lׅ/hv1;->B:Landroid/os/Handler;

    .line 149
    .line 150
    new-instance v0, Lׅ/gv1;

    .line 151
    .line 152
    iget-object v1, p0, Lׅ/fv1;->y:Lkotlin/jvm/functions/Function1;

    .line 153
    .line 154
    move-object v3, v5

    .line 155
    iget-object v5, p0, Lׅ/fv1;->K:Landroid/net/Uri;

    .line 156
    .line 157
    iget-object v6, p0, Lׅ/fv1;->H:Ljava/lang/String;

    .line 158
    .line 159
    iget-boolean v9, p0, Lׅ/fv1;->Р:Z

    .line 160
    .line 161
    iget-boolean v10, p0, Lׅ/fv1;->P:Z

    .line 162
    .line 163
    iget-boolean v11, p0, Lׅ/fv1;->р:Z

    .line 164
    .line 165
    invoke-direct/range {v0 .. v11}, Lׅ/gv1;-><init>(Lkotlin/jvm/functions/Function1;Lׅ/hv1;Landroid/content/Context;ZLandroid/net/Uri;Ljava/lang/String;ILkotlin/jvm/internal/Ref$ObjectRef;ZZZ)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 169
    .line 170
    .line 171
    return v12
.end method
