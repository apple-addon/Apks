.class Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/opengl/GLSurfaceView$Renderer;
.implements Lcom/google/android/exoplayer2/video/VideoDecoderOutputBufferRenderer;


# static fields
.field private static final FRAGMENT_SHADER:Ljava/lang/String; = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n"

.field private static final TEXTURE_UNIFORMS:[Ljava/lang/String;

.field private static final TEXTURE_VERTICES:Ljava/nio/FloatBuffer;

.field private static final VERTEX_SHADER:Ljava/lang/String; = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n"

.field private static final kColorConversion2020:[F

.field private static final kColorConversion601:[F

.field private static final kColorConversion709:[F


# instance fields
.field private colorMatrixLocation:I

.field private final pendingOutputBufferReference:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private previousStrides:[I

.field private previousWidths:[I

.field private program:I

.field private renderedOutputBuffer:Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

.field private final surfaceView:Landroid/opengl/GLSurfaceView;

.field private texLocations:[I

.field private textureCoords:[Ljava/nio/FloatBuffer;

.field private final yuvTextures:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v1, v0, [F

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion601:[F

    .line 9
    .line 10
    new-array v1, v0, [F

    .line 11
    .line 12
    fill-array-data v1, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion709:[F

    .line 16
    .line 17
    new-array v0, v0, [F

    .line 18
    .line 19
    fill-array-data v0, :array_2

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion2020:[F

    .line 23
    .line 24
    const-string v0, "u_tex"

    .line 25
    .line 26
    const-string v1, "v_tex"

    .line 27
    .line 28
    const-string v2, "y_tex"

    .line 29
    .line 30
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->TEXTURE_UNIFORMS:[Ljava/lang/String;

    .line 35
    .line 36
    const/16 v0, 0x8

    .line 37
    .line 38
    new-array v0, v0, [F

    .line 39
    .line 40
    fill-array-data v0, :array_3

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->TEXTURE_VERTICES:Ljava/nio/FloatBuffer;

    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :array_0
    .array-data 4
        0x3f94fdf4    # 1.164f
        0x3f94fdf4    # 1.164f
        0x3f94fdf4    # 1.164f
        0x0
        -0x41374bc7    # -0.392f
        0x40011687    # 2.017f
        0x3fcc49ba    # 1.596f
        -0x40afdf3b    # -0.813f
        0x0
    .end array-data

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    :array_1
    .array-data 4
        0x3f94fdf4    # 1.164f
        0x3f94fdf4    # 1.164f
        0x3f94fdf4    # 1.164f
        0x0
        -0x41a5e354    # -0.213f
        0x40072b02    # 2.112f
        0x3fe58106    # 1.793f
        -0x40f78d50    # -0.533f
        0x0
    .end array-data

    :array_2
    .array-data 4
        0x3f958106    # 1.168f
        0x3f958106    # 1.168f
        0x3f958106    # 1.168f
        0x0
        -0x41bf7cee    # -0.188f
        0x400978d5    # 2.148f
        0x3fd76c8b    # 1.683f
        -0x40d91687    # -0.652f
        0x0
    .end array-data

    :array_3
    .array-data 4
        -0x40800000    # -1.0f
        0x3f800000    # 1.0f
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method

.method public constructor <init>(Landroid/opengl/GLSurfaceView;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v1, v0, [I

    .line 6
    .line 7
    iput-object v1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->yuvTextures:[I

    .line 8
    .line 9
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->surfaceView:Landroid/opengl/GLSurfaceView;

    .line 10
    .line 11
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->pendingOutputBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    new-array p1, v0, [Ljava/nio/FloatBuffer;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->textureCoords:[Ljava/nio/FloatBuffer;

    .line 21
    .line 22
    new-array p1, v0, [I

    .line 23
    .line 24
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 25
    .line 26
    new-array p1, v0, [I

    .line 27
    .line 28
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousWidths:[I

    .line 29
    .line 30
    new-array p1, v0, [I

    .line 31
    .line 32
    iput-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousStrides:[I

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    :goto_0
    if-ge p1, v0, :cond_0

    .line 36
    .line 37
    iget-object v1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousWidths:[I

    .line 38
    .line 39
    iget-object v2, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousStrides:[I

    .line 40
    .line 41
    const/4 v3, -0x1

    .line 42
    aput v3, v2, p1

    .line 43
    .line 44
    aput v3, v1, p1

    .line 45
    .line 46
    add-int/lit8 p1, p1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-void
.end method

.method private setupTextures()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->yuvTextures:[I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v1, v0, v2}, Landroid/opengl/GLES20;->glGenTextures(I[II)V

    .line 6
    .line 7
    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 11
    .line 12
    sget-object v3, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->TEXTURE_UNIFORMS:[Ljava/lang/String;

    .line 13
    .line 14
    aget-object v3, v3, v2

    .line 15
    .line 16
    invoke-static {v0, v3}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0, v2}, Landroid/opengl/GLES20;->glUniform1i(II)V

    .line 21
    .line 22
    .line 23
    const v0, 0x84c0

    .line 24
    .line 25
    .line 26
    add-int/2addr v0, v2

    .line 27
    invoke-static {v0}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->yuvTextures:[I

    .line 31
    .line 32
    aget v0, v0, v2

    .line 33
    .line 34
    const/16 v3, 0xde1

    .line 35
    .line 36
    invoke-static {v3, v0}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 37
    .line 38
    .line 39
    const/16 v0, 0x2801

    .line 40
    .line 41
    const v4, 0x46180400    # 9729.0f

    .line 42
    .line 43
    .line 44
    invoke-static {v3, v0, v4}, Landroid/opengl/GLES20;->glTexParameterf(IIF)V

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x2800

    .line 48
    .line 49
    invoke-static {v3, v0, v4}, Landroid/opengl/GLES20;->glTexParameterf(IIF)V

    .line 50
    .line 51
    .line 52
    const/16 v0, 0x2802

    .line 53
    .line 54
    const v4, 0x47012f00    # 33071.0f

    .line 55
    .line 56
    .line 57
    invoke-static {v3, v0, v4}, Landroid/opengl/GLES20;->glTexParameterf(IIF)V

    .line 58
    .line 59
    .line 60
    const/16 v0, 0x2803

    .line 61
    .line 62
    invoke-static {v3, v0, v4}, Landroid/opengl/GLES20;->glTexParameterf(IIF)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-static {}, Lcom/google/android/exoplayer2/util/GlUtil;->checkGlError()V

    .line 69
    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x4

    .line 5
    const/high16 v3, 0x3f800000    # 1.0f

    .line 6
    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x3

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v8, 0x1

    .line 12
    iget-object v9, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->pendingOutputBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    const/4 v10, 0x0

    .line 15
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v9

    .line 19
    check-cast v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 20
    .line 21
    if-nez v9, :cond_0

    .line 22
    .line 23
    iget-object v10, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->renderedOutputBuffer:Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 24
    .line 25
    if-nez v10, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    if-eqz v9, :cond_2

    .line 29
    .line 30
    iget-object v10, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->renderedOutputBuffer:Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 31
    .line 32
    if-eqz v10, :cond_1

    .line 33
    .line 34
    invoke-virtual {v10}, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->release()V

    .line 35
    .line 36
    .line 37
    :cond_1
    iput-object v9, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->renderedOutputBuffer:Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 38
    .line 39
    :cond_2
    iget-object v9, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->renderedOutputBuffer:Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 40
    .line 41
    sget-object v10, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion709:[F

    .line 42
    .line 43
    iget v11, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->colorspace:I

    .line 44
    .line 45
    if-eq v11, v8, :cond_4

    .line 46
    .line 47
    if-eq v11, v6, :cond_3

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    sget-object v10, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion2020:[F

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    sget-object v10, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->kColorConversion601:[F

    .line 54
    .line 55
    :goto_0
    iget v11, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->colorMatrixLocation:I

    .line 56
    .line 57
    invoke-static {v11, v8, v5, v10, v5}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 58
    .line 59
    .line 60
    move v10, v5

    .line 61
    :goto_1
    if-ge v10, v6, :cond_6

    .line 62
    .line 63
    iget v11, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->height:I

    .line 64
    .line 65
    if-nez v10, :cond_5

    .line 66
    .line 67
    :goto_2
    move/from16 v16, v11

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    add-int/2addr v11, v8

    .line 71
    div-int/2addr v11, v4

    .line 72
    goto :goto_2

    .line 73
    :goto_3
    const v11, 0x84c0

    .line 74
    .line 75
    .line 76
    add-int/2addr v11, v10

    .line 77
    invoke-static {v11}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 78
    .line 79
    .line 80
    iget-object v11, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->yuvTextures:[I

    .line 81
    .line 82
    aget v11, v11, v10

    .line 83
    .line 84
    const/16 v12, 0xde1

    .line 85
    .line 86
    invoke-static {v12, v11}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 87
    .line 88
    .line 89
    const/16 v11, 0xcf5

    .line 90
    .line 91
    invoke-static {v11, v8}, Landroid/opengl/GLES20;->glPixelStorei(II)V

    .line 92
    .line 93
    .line 94
    iget-object v11, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvStrides:[I

    .line 95
    .line 96
    aget v15, v11, v10

    .line 97
    .line 98
    iget-object v11, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvPlanes:[Ljava/nio/ByteBuffer;

    .line 99
    .line 100
    aget-object v20, v11, v10

    .line 101
    .line 102
    const/4 v13, 0x0

    .line 103
    const/16 v14, 0x1909

    .line 104
    .line 105
    const/16 v17, 0x0

    .line 106
    .line 107
    const/16 v18, 0x1909

    .line 108
    .line 109
    const/16 v19, 0x1401

    .line 110
    .line 111
    invoke-static/range {v12 .. v20}, Landroid/opengl/GLES20;->glTexImage2D(IIIIIIIILjava/nio/Buffer;)V

    .line 112
    .line 113
    .line 114
    add-int/2addr v10, v8

    .line 115
    goto :goto_1

    .line 116
    :cond_6
    new-array v10, v6, [I

    .line 117
    .line 118
    iget v11, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->width:I

    .line 119
    .line 120
    aput v11, v10, v5

    .line 121
    .line 122
    add-int/2addr v11, v8

    .line 123
    div-int/2addr v11, v4

    .line 124
    aput v11, v10, v4

    .line 125
    .line 126
    aput v11, v10, v8

    .line 127
    .line 128
    move v11, v5

    .line 129
    :goto_4
    if-ge v11, v6, :cond_a

    .line 130
    .line 131
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousWidths:[I

    .line 132
    .line 133
    aget v12, v12, v11

    .line 134
    .line 135
    aget v13, v10, v11

    .line 136
    .line 137
    if-ne v12, v13, :cond_7

    .line 138
    .line 139
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousStrides:[I

    .line 140
    .line 141
    aget v12, v12, v11

    .line 142
    .line 143
    iget-object v13, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvStrides:[I

    .line 144
    .line 145
    aget v13, v13, v11

    .line 146
    .line 147
    if-eq v12, v13, :cond_9

    .line 148
    .line 149
    :cond_7
    iget-object v12, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvStrides:[I

    .line 150
    .line 151
    aget v12, v12, v11

    .line 152
    .line 153
    if-eqz v12, :cond_8

    .line 154
    .line 155
    move v12, v8

    .line 156
    goto :goto_5

    .line 157
    :cond_8
    move v12, v5

    .line 158
    :goto_5
    invoke-static {v12}, Lcom/google/android/exoplayer2/util/Assertions;->checkState(Z)V

    .line 159
    .line 160
    .line 161
    aget v12, v10, v11

    .line 162
    .line 163
    int-to-float v12, v12

    .line 164
    iget-object v13, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvStrides:[I

    .line 165
    .line 166
    aget v13, v13, v11

    .line 167
    .line 168
    int-to-float v13, v13

    .line 169
    div-float/2addr v12, v13

    .line 170
    iget-object v13, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->textureCoords:[Ljava/nio/FloatBuffer;

    .line 171
    .line 172
    const/16 v14, 0x8

    .line 173
    .line 174
    new-array v14, v14, [F

    .line 175
    .line 176
    aput v7, v14, v5

    .line 177
    .line 178
    aput v7, v14, v8

    .line 179
    .line 180
    aput v7, v14, v4

    .line 181
    .line 182
    aput v3, v14, v6

    .line 183
    .line 184
    aput v12, v14, v2

    .line 185
    .line 186
    aput v7, v14, v1

    .line 187
    .line 188
    const/4 v15, 0x6

    .line 189
    aput v12, v14, v15

    .line 190
    .line 191
    const/4 v12, 0x7

    .line 192
    aput v3, v14, v12

    .line 193
    .line 194
    invoke-static {v14}, Lcom/google/android/exoplayer2/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    aput-object v12, v13, v11

    .line 199
    .line 200
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 201
    .line 202
    aget v13, v12, v11

    .line 203
    .line 204
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->textureCoords:[Ljava/nio/FloatBuffer;

    .line 205
    .line 206
    aget-object v18, v12, v11

    .line 207
    .line 208
    const/4 v14, 0x2

    .line 209
    const/16 v15, 0x1406

    .line 210
    .line 211
    const/16 v16, 0x0

    .line 212
    .line 213
    const/16 v17, 0x0

    .line 214
    .line 215
    invoke-static/range {v13 .. v18}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 216
    .line 217
    .line 218
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousWidths:[I

    .line 219
    .line 220
    aget v13, v10, v11

    .line 221
    .line 222
    aput v13, v12, v11

    .line 223
    .line 224
    iget-object v12, v0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->previousStrides:[I

    .line 225
    .line 226
    iget-object v13, v9, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->yuvStrides:[I

    .line 227
    .line 228
    aget v13, v13, v11

    .line 229
    .line 230
    aput v13, v12, v11

    .line 231
    .line 232
    :cond_9
    add-int/2addr v11, v8

    .line 233
    goto :goto_4

    .line 234
    :cond_a
    const/16 v0, 0x4000

    .line 235
    .line 236
    invoke-static {v0}, Landroid/opengl/GLES20;->glClear(I)V

    .line 237
    .line 238
    .line 239
    invoke-static {v1, v5, v2}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    .line 240
    .line 241
    .line 242
    invoke-static {}, Lcom/google/android/exoplayer2/util/GlUtil;->checkGlError()V

    .line 243
    .line 244
    .line 245
    return-void
.end method

.method public onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-static {p0, p0, p2, p3}, Landroid/opengl/GLES20;->glViewport(IIII)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
    .locals 6

    .line 1
    const-string p1, "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n"

    .line 2
    .line 3
    const-string p2, "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/GlUtil;->compileProgram(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iput p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 10
    .line 11
    invoke-static {p1}, Landroid/opengl/GLES20;->glUseProgram(I)V

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 15
    .line 16
    const-string p2, "in_pos"

    .line 17
    .line 18
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    sget-object v5, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->TEXTURE_VERTICES:Ljava/nio/FloatBuffer;

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    const/16 v2, 0x1406

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static/range {v0 .. v5}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 36
    .line 37
    iget p2, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 38
    .line 39
    const-string v0, "in_tc_y"

    .line 40
    .line 41
    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    const/4 v0, 0x0

    .line 46
    aput p2, p1, v0

    .line 47
    .line 48
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 49
    .line 50
    aget p1, p1, v0

    .line 51
    .line 52
    invoke-static {p1}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 56
    .line 57
    iget p2, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 58
    .line 59
    const-string v0, "in_tc_u"

    .line 60
    .line 61
    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    const/4 v0, 0x1

    .line 66
    aput p2, p1, v0

    .line 67
    .line 68
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 69
    .line 70
    aget p1, p1, v0

    .line 71
    .line 72
    invoke-static {p1}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 76
    .line 77
    iget p2, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 78
    .line 79
    const-string v0, "in_tc_v"

    .line 80
    .line 81
    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    const/4 v0, 0x2

    .line 86
    aput p2, p1, v0

    .line 87
    .line 88
    iget-object p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->texLocations:[I

    .line 89
    .line 90
    aget p1, p1, v0

    .line 91
    .line 92
    invoke-static {p1}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/google/android/exoplayer2/util/GlUtil;->checkGlError()V

    .line 96
    .line 97
    .line 98
    iget p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->program:I

    .line 99
    .line 100
    const-string p2, "mColorConversion"

    .line 101
    .line 102
    invoke-static {p1, p2}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput p1, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->colorMatrixLocation:I

    .line 107
    .line 108
    invoke-static {}, Lcom/google/android/exoplayer2/util/GlUtil;->checkGlError()V

    .line 109
    .line 110
    .line 111
    invoke-direct {p0}, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->setupTextures()V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/google/android/exoplayer2/util/GlUtil;->checkGlError()V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public setOutputBuffer(Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->pendingOutputBufferReference:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/video/VideoDecoderOutputBuffer;->release()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lcom/google/android/exoplayer2/video/VideoDecoderRenderer;->surfaceView:Landroid/opengl/GLSurfaceView;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/opengl/GLSurfaceView;->requestRender()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
