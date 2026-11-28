.class public final Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;
.super Landroid/os/AsyncTask;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/ChoosePictureActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Landroid/net/Uri;",
        "Ljava/lang/Void;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/ChoosePictureActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, [Landroid/net/Uri;

    .line 2
    .line 3
    new-instance v0, Ljava/io/File;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Landroid/graphics/BitmapFactory$Options;

    .line 16
    .line 17
    invoke-direct {v2}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 22
    .line 23
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    iput-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {v4, v2}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-static {v2, v4, p0}, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->Y0(Landroid/graphics/BitmapFactory$Options;II)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    iput p0, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 53
    .line 54
    iput-boolean v1, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0, v2}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    move-object v4, p0

    .line 65
    :goto_0
    if-nez v4, :cond_0

    .line 66
    .line 67
    iget p0, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 68
    .line 69
    div-int/lit8 p0, p0, 0x2

    .line 70
    .line 71
    iget v4, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 72
    .line 73
    div-int/lit8 v4, v4, 0x2

    .line 74
    .line 75
    invoke-static {v2, v4, p0}, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->Y0(Landroid/graphics/BitmapFactory$Options;II)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    iput p0, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0, v2}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    goto :goto_0

    .line 90
    :cond_0
    aget-object p0, p1, v1

    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    :try_start_0
    new-instance p1, Ljava/io/File;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance p0, Landroid/media/ExifInterface;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-direct {p0, p1}, Landroid/media/ExifInterface;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const-string p1, "Orientation"

    .line 111
    .line 112
    invoke-virtual {p0, p1, v3}, Landroid/media/ExifInterface;->getAttributeInt(Ljava/lang/String;I)I

    .line 113
    .line 114
    .line 115
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    const/4 p1, 0x3

    .line 117
    if-eq p0, p1, :cond_3

    .line 118
    .line 119
    const/4 p1, 0x6

    .line 120
    if-eq p0, p1, :cond_2

    .line 121
    .line 122
    const/16 p1, 0x8

    .line 123
    .line 124
    if-eq p0, p1, :cond_1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_1
    const/16 v1, 0x10e

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    const/16 v1, 0x5a

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_3
    const/16 v1, 0xb4

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catch_0
    move-exception v0

    .line 137
    move-object p0, v0

    .line 138
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    :goto_1
    if-lez v1, :cond_4

    .line 142
    .line 143
    new-instance v9, Landroid/graphics/Matrix;

    .line 144
    .line 145
    invoke-direct {v9}, Landroid/graphics/Matrix;-><init>()V

    .line 146
    .line 147
    .line 148
    int-to-float p0, v1

    .line 149
    invoke-virtual {v9, p0}, Landroid/graphics/Matrix;->postRotate(F)Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    const/4 v6, 0x0

    .line 161
    const/4 v10, 0x1

    .line 162
    const/4 v5, 0x0

    .line 163
    invoke-static/range {v4 .. v10}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    :cond_4
    return-object v4
.end method

.method public final onCancelled()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->U0:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onPostExecute(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->U0:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    move v0, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 17
    .line 18
    new-instance v4, Landroid/graphics/drawable/BitmapDrawable;

    .line 19
    .line 20
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-direct {v4, v5, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 25
    .line 26
    .line 27
    iput v0, v3, Lcom/apple/android/music/common/views/PanningZoomView;->d0:I

    .line 28
    .line 29
    invoke-virtual {v4}, Landroid/graphics/drawable/BitmapDrawable;->getIntrinsicWidth()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, v3, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/graphics/drawable/BitmapDrawable;->getIntrinsicHeight()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, v3, Lcom/apple/android/music/common/views/PanningZoomView;->g:I

    .line 40
    .line 41
    iput-object v4, v3, Lcom/apple/android/music/common/views/PanningZoomView;->b:Landroid/graphics/drawable/BitmapDrawable;

    .line 42
    .line 43
    iget v5, v3, Lcom/apple/android/music/common/views/PanningZoomView;->f:I

    .line 44
    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-virtual {v4, v6, v6, v5, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Landroid/view/ScaleGestureDetector;

    .line 50
    .line 51
    new-instance v4, Lcom/apple/android/music/common/views/PanningZoomView$a;

    .line 52
    .line 53
    invoke-direct {v4, v3}, Lcom/apple/android/music/common/views/PanningZoomView$a;-><init>(Lcom/apple/android/music/common/views/PanningZoomView;)V

    .line 54
    .line 55
    .line 56
    iget-object v5, v3, Lcom/apple/android/music/common/views/PanningZoomView;->a:Landroid/content/Context;

    .line 57
    .line 58
    invoke-direct {v0, v5, v4}, Landroid/view/ScaleGestureDetector;-><init>(Landroid/content/Context;Landroid/view/ScaleGestureDetector$OnScaleGestureListener;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, v3, Lcom/apple/android/music/common/views/PanningZoomView;->l:Landroid/view/ScaleGestureDetector;

    .line 62
    .line 63
    invoke-virtual {v3}, Landroid/view/View;->requestLayout()V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iget v3, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 71
    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    mul-int/lit16 v0, v0, 0xd2

    .line 79
    .line 80
    div-int/lit16 v0, v0, 0xfe

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    :goto_1
    iget v3, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 88
    .line 89
    if-nez v3, :cond_2

    .line 90
    .line 91
    iget-object v3, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 92
    .line 93
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    mul-int/lit16 v3, v3, 0xd2

    .line 98
    .line 99
    div-int/lit16 v3, v3, 0xfe

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    :goto_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-lt v4, v0, :cond_4

    .line 117
    .line 118
    if-ge p1, v3, :cond_3

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 122
    .line 123
    iget-object v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 124
    .line 125
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    iget-object v4, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 130
    .line 131
    invoke-virtual {v4}, Landroid/view/View;->getY()F

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    iput v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 136
    .line 137
    iput v3, p1, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 138
    .line 139
    iput v1, p1, Lcom/apple/android/music/common/views/PanningZoomView;->L:F

    .line 140
    .line 141
    iput v4, p1, Lcom/apple/android/music/common/views/PanningZoomView;->M:F

    .line 142
    .line 143
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_4
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 148
    .line 149
    iget-object v4, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 150
    .line 151
    invoke-virtual {v4}, Landroid/view/View;->getX()F

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    iget-object v5, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 156
    .line 157
    invoke-virtual {v5}, Landroid/view/View;->getY()F

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    iput v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->Q:I

    .line 162
    .line 163
    iput v3, p1, Lcom/apple/android/music/common/views/PanningZoomView;->T:I

    .line 164
    .line 165
    iput v4, p1, Lcom/apple/android/music/common/views/PanningZoomView;->L:F

    .line 166
    .line 167
    iput v5, p1, Lcom/apple/android/music/common/views/PanningZoomView;->M:F

    .line 168
    .line 169
    iput-boolean v2, p1, Lcom/apple/android/music/common/views/PanningZoomView;->c0:Z

    .line 170
    .line 171
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/PanningZoomView;->c()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/PanningZoomView;->d()V

    .line 175
    .line 176
    .line 177
    iget v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->U:I

    .line 178
    .line 179
    int-to-float v0, v0

    .line 180
    iget-object v3, p1, Lcom/apple/android/music/common/views/PanningZoomView;->e0:[F

    .line 181
    .line 182
    aput v0, v3, v1

    .line 183
    .line 184
    iget v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->W:I

    .line 185
    .line 186
    int-to-float v0, v0

    .line 187
    const/4 v1, 0x5

    .line 188
    aput v0, v3, v1

    .line 189
    .line 190
    iget v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->x:F

    .line 191
    .line 192
    aput v0, v3, v6

    .line 193
    .line 194
    const/4 v1, 0x4

    .line 195
    aput v0, v3, v1

    .line 196
    .line 197
    iget-object v0, p1, Lcom/apple/android/music/common/views/PanningZoomView;->f0:Landroid/graphics/Matrix;

    .line 198
    .line 199
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->setValues([F)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 203
    .line 204
    .line 205
    :cond_5
    :goto_4
    iput-boolean v2, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->a1:Z

    .line 206
    .line 207
    return-void
.end method
