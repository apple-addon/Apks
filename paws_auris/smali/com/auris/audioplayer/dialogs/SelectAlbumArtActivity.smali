.class public Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Lׅ/lh0;


# static fields
.field public static final synthetic F:I


# instance fields
.field public D:Landroid/widget/TextView;

.field public final E:Lׅ/x8;

.field public f:Lׅ/oa0;

.field public g:Landroid/os/HandlerThread;

.field public h:Landroid/os/Handler;

.field public final i:Lׅ/wg;

.field public final j:Lׅ/wg;

.field public final k:Lׅ/wg;

.field public l:Z

.field public m:Z

.field public n:Lcom/auris/widget/MsgBus;

.field public q:Lcom/auris/widget/list/PowerList;

.field public r:Lׅ/ep1;

.field public s:Landroid/graphics/Bitmap;

.field public t:Z

.field public u:Lׅ/dp1;

.field public v:Landroid/widget/CheckBox;

.field public w:Landroid/widget/CheckBox;

.field public z:Lׅ/j01;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/wg;

    .line 5
    .line 6
    invoke-direct {v0}, Lׅ/wg;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/wg;

    .line 10
    .line 11
    new-instance v0, Lׅ/wg;

    .line 12
    .line 13
    invoke-direct {v0}, Lׅ/wg;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/wg;

    .line 17
    .line 18
    new-instance v0, Lׅ/wg;

    .line 19
    .line 20
    invoke-direct {v0}, Lׅ/wg;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/wg;

    .line 24
    .line 25
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    new-instance v0, Lׅ/x8;

    .line 30
    .line 31
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/16 v2, 0x11

    .line 36
    .line 37
    invoke-direct {v0, p0, v1, v2}, Lׅ/x8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/x8;

    .line 41
    .line 42
    return-void
.end method

.method public static getTexSize(Z)I
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const/16 p0, 0x400

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    const/16 p0, 0x200

    .line 7
    .line 8
    return p0
.end method

.method public static у(Ljava/io/File;Landroid/graphics/Bitmap;Z)V
    .locals 5

    .line 1
    const-string v0, "SelectAlbumArtActivity"

    .line 2
    .line 3
    const-string v1, "selectedArtFile="

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Ljava/io/BufferedOutputStream;

    .line 7
    .line 8
    new-instance v4, Ljava/io/FileOutputStream;

    .line 9
    .line 10
    invoke-direct {v4, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v3, v4}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    :try_start_1
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    move-object v2, v3

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 25
    .line 26
    :goto_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    const/16 p2, 0x64

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 p2, 0x5f

    .line 32
    .line 33
    :goto_1
    invoke-virtual {p1, v2, p2, v3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {v3}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    :goto_2
    :try_start_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {v0, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 54
    .line 55
    .line 56
    :try_start_3
    invoke-virtual {p0}, Ljava/io/File;->delete()Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :catchall_2
    move-exception p1

    .line 61
    :try_start_4
    new-instance p2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {v0, p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 74
    .line 75
    .line 76
    :goto_3
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_3
    move-exception p0

    .line 81
    invoke-static {v2}, Lcom/auris/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 82
    .line 83
    .line 84
    throw p0
.end method


# virtual methods
.method public final K(I)V
    .locals 2

    .line 1
    const v0, 0x7f0d026f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    const v0, 0x7f0d02e9

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/auris/widget/base/DialogBehavior;->С(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic N0(Lׅ/x61;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic O(Lׅ/x61;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic f(Lׅ/x61;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public mayBeDownloadAlbumArt(Lׅ/rg1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/qg1;Ljava/lang/String;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v7, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const/16 v8, 0x100

    .line 6
    .line 7
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p1

    .line 11
    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    move-object/from16 v3, p3

    .line 15
    .line 16
    move-object/from16 v4, p4

    .line 17
    .line 18
    move-object/from16 v5, p5

    .line 19
    .line 20
    move/from16 v6, p6

    .line 21
    .line 22
    invoke-interface/range {v1 .. v7}, Lׅ/ph1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-interface/range {p1 .. p1}, Lׅ/ph1;->s0()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Landroid/database/CharArrayBuffer;

    .line 31
    .line 32
    const/16 v3, 0x200

    .line 33
    .line 34
    invoke-direct {v2, v3}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v1, v5, v2}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    const/4 v4, 0x0

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    if-eqz p9, :cond_1

    .line 54
    .line 55
    move-object/from16 v9, p9

    .line 56
    .line 57
    check-cast v9, Lׅ/ph1;

    .line 58
    .line 59
    new-instance v15, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v15, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 62
    .line 63
    .line 64
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    const/4 v13, 0x0

    .line 67
    const/4 v14, -0x1

    .line 68
    move-object/from16 v12, p10

    .line 69
    .line 70
    invoke-interface/range {v9 .. v15}, Lׅ/ph1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v9}, Lׅ/ph1;->s0()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    new-instance v6, Landroid/database/CharArrayBuffer;

    .line 79
    .line 80
    invoke-direct {v6, v3}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v5, v2, v6}, Lׅ/s;->у(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-static {v2}, Lׅ/uh;->Х(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    const/4 v2, 0x0

    .line 93
    :goto_0
    new-instance v3, Lׅ/dp1;

    .line 94
    .line 95
    invoke-interface/range {p1 .. p1}, Lׅ/ci1;->H()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    move-object/from16 v6, p1

    .line 100
    .line 101
    invoke-direct {v3, v6, v1, v5, v2}, Lׅ/dp1;-><init>(Lׅ/rg1;Ljava/lang/String;ILjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object v3, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/dp1;

    .line 105
    .line 106
    move-wide/from16 v1, p7

    .line 107
    .line 108
    iput-wide v1, v3, Lׅ/q;->B:J

    .line 109
    .line 110
    move-object/from16 v1, p3

    .line 111
    .line 112
    iput-object v1, v3, Lׅ/q;->Р:Ljava/lang/String;

    .line 113
    .line 114
    move-object/from16 v1, p4

    .line 115
    .line 116
    iput-object v1, v3, Lׅ/q;->P:Ljava/lang/String;

    .line 117
    .line 118
    move-object/from16 v2, p2

    .line 119
    .line 120
    iput-object v2, v3, Lׅ/q;->р:Ljava/lang/String;

    .line 121
    .line 122
    move/from16 v6, p6

    .line 123
    .line 124
    iput v6, v3, Lׅ/q;->О:I

    .line 125
    .line 126
    iget-boolean v1, v3, Lׅ/dp1;->c:Z

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    if-eqz v1, :cond_3

    .line 130
    .line 131
    const v1, 0x7f0d026f

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 142
    .line 143
    if-eqz v1, :cond_2

    .line 144
    .line 145
    new-instance v4, Lׅ/ka;

    .line 146
    .line 147
    const/16 v5, 0x15

    .line 148
    .line 149
    invoke-direct {v4, v0, v5, v3}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 153
    .line 154
    .line 155
    return v2

    .line 156
    :cond_2
    :goto_1
    return v4

    .line 157
    :cond_3
    return v2
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 8

    .line 1
    const/16 v0, 0x4e21

    .line 2
    .line 3
    if-ne p1, v0, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/dp1;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    if-ne p2, v0, :cond_2

    .line 9
    .line 10
    if-eqz p3, :cond_2

    .line 11
    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    sget-boolean p3, Lׅ/qj1;->В:Z

    .line 19
    .line 20
    if-nez p3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->resolvePath(Landroid/net/Uri;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    new-instance p2, Lׅ/vb1;

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p2, p0, p3, v0, v1}, Lׅ/vb1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 33
    .line 34
    .line 35
    move-object v5, p2

    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v0

    .line 38
    move-object p1, v0

    .line 39
    goto :goto_3

    .line 40
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    new-instance v0, Lׅ/ft0;

    .line 49
    .line 50
    const/16 v1, 0x1a

    .line 51
    .line 52
    invoke-direct {v0, p0, p3, p2, v1}, Lׅ/ft0;-><init>(Lcom/auris/widget/MsgBusSubscriber;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    move-object v5, v0

    .line 56
    :goto_0
    iget-object v4, p1, Lׅ/dp1;->C:Ljava/lang/String;

    .line 57
    .line 58
    iget-object p2, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 59
    .line 60
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_1

    .line 65
    .line 66
    iget-object p1, p1, Lׅ/dp1;->С:Ljava/lang/String;

    .line 67
    .line 68
    :goto_1
    move-object v6, p1

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    const/4 p1, 0x0

    .line 71
    goto :goto_1

    .line 72
    :goto_2
    new-instance v2, Lׅ/ts;

    .line 73
    .line 74
    const/4 v7, 0x1

    .line 75
    move-object v3, p0

    .line 76
    invoke-direct/range {v2 .. v7}, Lׅ/ts;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :goto_3
    const-string p2, "SelectAlbumArtActivity"

    .line 84
    .line 85
    const-string p3, ""

    .line 86
    .line 87
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 88
    .line 89
    .line 90
    :cond_2
    return-void
.end method

.method public onBackButtonIntercepted()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->Н()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v0, "image/*"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    const-string v0, "android.intent.action.GET_CONTENT"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    const v0, 0x7f08047d

    .line 26
    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {p1, v0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/16 v0, 0x4e21

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    const-string v0, "SelectAlbumArtActivity"

    .line 44
    .line 45
    const-string v1, ""

    .line 46
    .line 47
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    :cond_0
    :goto_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const p1, 0x7f01046f

    .line 12
    .line 13
    .line 14
    filled-new-array {p1}, [I

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v0, 0x0

    .line 23
    const v1, 0x7f02009d

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v1, v2

    .line 37
    :goto_0
    :try_start_0
    invoke-virtual {p0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->s:Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catch_0
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 52
    .line 53
    .line 54
    :goto_1
    new-instance p1, Landroid/os/HandlerThread;

    .line 55
    .line 56
    const-string v1, "select album art loader"

    .line 57
    .line 58
    const/16 v2, 0xa

    .line 59
    .line 60
    invoke-direct {p1, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->g:Landroid/os/HandlerThread;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 66
    .line 67
    .line 68
    new-instance v1, Landroid/os/Handler;

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-direct {v1, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 78
    .line 79
    new-instance p1, Lׅ/oa0;

    .line 80
    .line 81
    invoke-direct {p1, p0, v0}, Lׅ/oa0;-><init>(Landroid/content/Context;Z)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/oa0;

    .line 85
    .line 86
    const p1, 0x7f0d0234

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/auris/widget/base/FastButton;

    .line 94
    .line 95
    const v1, 0x7f08047d

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v1}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    const p1, 0x7f0d0233

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/16 v1, 0x8

    .line 112
    .line 113
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    const p1, 0x7f0d0232

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Lcom/auris/widget/base/FastButton;

    .line 124
    .line 125
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Ljava/lang/Runtime;->maxMemory()J

    .line 133
    .line 134
    .line 135
    move-result-wide v1

    .line 136
    sget-object p1, Lׅ/b40;->F:Lׅ/xu1;

    .line 137
    .line 138
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    if-eqz p1, :cond_2

    .line 142
    .line 143
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 144
    .line 145
    const/16 v4, 0x18

    .line 146
    .line 147
    if-lt p1, v4, :cond_2

    .line 148
    .line 149
    const-wide/32 v4, 0x10000000

    .line 150
    .line 151
    .line 152
    cmp-long p1, v1, v4

    .line 153
    .line 154
    if-ltz p1, :cond_2

    .line 155
    .line 156
    const/4 v0, 0x1

    .line 157
    :cond_2
    iput-boolean v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 158
    .line 159
    const p1, 0x7f0d01f0

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Landroid/widget/CheckBox;

    .line 167
    .line 168
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 169
    .line 170
    new-instance v0, Lׅ/nw0;

    .line 171
    .line 172
    const/4 v1, 0x1

    .line 173
    invoke-direct {v0, p0, v1}, Lׅ/nw0;-><init>(Landroid/view/View$OnClickListener;I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 177
    .line 178
    .line 179
    const p1, 0x7f0d057c

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Landroid/widget/CheckBox;

    .line 187
    .line 188
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 189
    .line 190
    const p1, 0x7f0d0236

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p1, Landroid/widget/TextView;

    .line 198
    .line 199
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 200
    .line 201
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/wg;

    .line 202
    .line 203
    const/4 v0, 0x3

    .line 204
    iput v0, p1, Lׅ/wg;->A:I

    .line 205
    .line 206
    iget-object v1, p1, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 207
    .line 208
    iput-boolean v3, v1, Landroid/graphics/BitmapFactory$Options;->inPreferQualityOverSpeed:Z

    .line 209
    .line 210
    iget-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/wg;

    .line 211
    .line 212
    iput v0, v1, Lׅ/wg;->A:I

    .line 213
    .line 214
    iget-object v2, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/wg;

    .line 215
    .line 216
    iput v0, v2, Lׅ/wg;->A:I

    .line 217
    .line 218
    iget-boolean v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 219
    .line 220
    invoke-static {v0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    mul-int/lit8 v3, v3, 0x2

    .line 225
    .line 226
    invoke-virtual {p1, v3}, Lׅ/wg;->В(I)V

    .line 227
    .line 228
    .line 229
    invoke-static {v0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    invoke-virtual {v1, p1}, Lׅ/wg;->В(I)V

    .line 234
    .line 235
    .line 236
    invoke-static {v0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    invoke-virtual {v2, p1}, Lׅ/wg;->В(I)V

    .line 241
    .line 242
    .line 243
    new-instance p1, Lׅ/yo1;

    .line 244
    .line 245
    const/4 v0, 0x2

    .line 246
    invoke-direct {p1, p0, v0}, Lׅ/yo1;-><init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, Lcom/auris/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 250
    .line 251
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 252
    .line 253
    .line 254
    return-void
.end method

.method public final onDestroy()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->Н()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDestroy()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v1, v0, Lׅ/ep1;->p:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/ep1;->р:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    const/4 v5, 0x0

    .line 31
    if-ge v4, v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lׅ/ap1;

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    iget-object v7, v6, Lׅ/ap1;->В:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    if-eqz v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 46
    .line 47
    .line 48
    iput-object v5, v6, Lׅ/ap1;->В:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :goto_1
    if-ge v3, v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lׅ/ap1;

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    iget-object v4, v2, Lׅ/ap1;->В:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 72
    .line 73
    .line 74
    iput-object v5, v2, Lׅ/ap1;->В:Landroid/graphics/Bitmap;

    .line 75
    .line 76
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDialogCollapsed(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onDialogCollapsed(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->Н()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onItemClick(Lׅ/x61;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/dp1;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget p1, p1, Lׅ/x61;->В:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 8
    .line 9
    if-ltz p1, :cond_3

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    iget v2, v1, Lׅ/f71;->x:I

    .line 14
    .line 15
    if-ge p1, v2, :cond_3

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    move-object v1, v3

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    if-ltz p1, :cond_1

    .line 24
    .line 25
    if-ge p1, v2, :cond_1

    .line 26
    .line 27
    iget-object v1, v1, Lׅ/ep1;->р:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lׅ/ap1;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object p1, v3

    .line 37
    :goto_0
    iget-object v1, p1, Lׅ/ap1;->В:Landroid/graphics/Bitmap;

    .line 38
    .line 39
    iget-boolean p1, p1, Lׅ/ap1;->А:Z

    .line 40
    .line 41
    :goto_1
    new-instance v7, Lׅ/lw0;

    .line 42
    .line 43
    invoke-direct {v7, v1, p1}, Lׅ/lw0;-><init>(Landroid/graphics/Bitmap;Z)V

    .line 44
    .line 45
    .line 46
    iget-object v6, v0, Lׅ/dp1;->C:Ljava/lang/String;

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    iget-object v3, v0, Lׅ/dp1;->С:Ljava/lang/String;

    .line 57
    .line 58
    :cond_2
    move-object v8, v3

    .line 59
    new-instance v4, Lׅ/ts;

    .line 60
    .line 61
    const/4 v9, 0x1

    .line 62
    move-object v5, p0

    .line 63
    invoke-direct/range {v4 .. v9}, Lׅ/ts;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method public resolvePath(Landroid/net/Uri;)Ljava/lang/String;
    .locals 8

    .line 1
    const-string v0, "_data"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    const-string v2, "file"

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    :try_start_0
    filled-new-array {v0}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v3, p1

    .line 35
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception v0

    .line 57
    move-object p1, v0

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    return-object v1

    .line 63
    :goto_1
    const-string v0, "SelectAlbumArtActivity"

    .line 64
    .line 65
    const-string v2, ""

    .line 66
    .line 67
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 68
    .line 69
    .line 70
    :cond_2
    return-object v1
.end method

.method public final y()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/oa0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, v1, Lׅ/oa0;->B:Z

    .line 9
    .line 10
    :cond_0
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/x8;

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const v4, 0x7f0803e3

    .line 32
    .line 33
    .line 34
    const-string v5, "SelectAlbumArtActivity"

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    const-string v1, "requestShowForTrack FAIL !uri"

    .line 39
    .line 40
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->K(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    const-string v7, "RestLibrary"

    .line 52
    .line 53
    invoke-virtual {v6, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    check-cast v6, Lׅ/mg1;

    .line 58
    .line 59
    if-eqz v6, :cond_9

    .line 60
    .line 61
    invoke-virtual {v6, v1}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    instance-of v8, v7, Lׅ/rg1;

    .line 66
    .line 67
    if-nez v8, :cond_3

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v3, "requestShowForTrack FAIL entity="

    .line 72
    .line 73
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v3, " uri="

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v4}, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->K(I)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_3
    instance-of v4, v7, Lׅ/tf1;

    .line 99
    .line 100
    const-string v5, "__DataAPI"

    .line 101
    .line 102
    if-eqz v4, :cond_6

    .line 103
    .line 104
    check-cast v7, Lׅ/tf1;

    .line 105
    .line 106
    invoke-virtual {v7}, Lׅ/tf1;->t1()Lׅ/qg1;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    check-cast v4, Lׅ/rg1;

    .line 111
    .line 112
    if-eqz v4, :cond_4

    .line 113
    .line 114
    invoke-virtual {v7, v1}, Lׅ/uf1;->x0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    iget-object v9, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 119
    .line 120
    const v10, 0x7f08005f

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-virtual {v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-interface {v4}, Lׅ/lf1;->P()I

    .line 132
    .line 133
    .line 134
    move-result v12

    .line 135
    invoke-virtual {v11, v12, v2}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v2, v10}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v9, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    iget-object v2, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 147
    .line 148
    const/4 v9, 0x0

    .line 149
    invoke-virtual {v2, v9}, Landroid/view/View;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_4
    move-object v8, v3

    .line 154
    :goto_0
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v2, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Lׅ/fs;

    .line 163
    .line 164
    iget-object v5, v2, Lׅ/fs;->А:Lׅ/p20;

    .line 165
    .line 166
    new-instance v9, Lׅ/cp1;

    .line 167
    .line 168
    invoke-direct {v9, v7}, Lׅ/cp1;-><init>(Lׅ/rg1;)V

    .line 169
    .line 170
    .line 171
    iput-object v1, v9, Lׅ/cp1;->X:Landroid/net/Uri;

    .line 172
    .line 173
    iput-object v8, v9, Lׅ/cp1;->х:Landroid/net/Uri;

    .line 174
    .line 175
    iput-object v4, v9, Lׅ/cp1;->Х:Lׅ/rg1;

    .line 176
    .line 177
    invoke-virtual {v6}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    const-string v17, "file_type"

    .line 185
    .line 186
    const-string v18, "name_without_number"

    .line 187
    .line 188
    const-string v10, "folder_files._id"

    .line 189
    .line 190
    const-string v11, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 191
    .line 192
    const-string v12, "title_tag"

    .line 193
    .line 194
    const-string v13, "folder_files.album_id"

    .line 195
    .line 196
    const-string v14, "folder_files.artist_id"

    .line 197
    .line 198
    const-string v15, "album"

    .line 199
    .line 200
    const-string v16, "CASE file_type WHEN 23 THEN artist_tag ELSE (CASE artists._id WHEN 1000 THEN NULL ELSE artist END) END"

    .line 201
    .line 202
    filled-new-array/range {v10 .. v18}, [Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    iput-object v1, v9, Lׅ/cp1;->В:[Ljava/lang/String;

    .line 207
    .line 208
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 209
    .line 210
    if-eqz v1, :cond_5

    .line 211
    .line 212
    invoke-virtual {v1}, Lׅ/j01;->В()V

    .line 213
    .line 214
    .line 215
    iput-object v3, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 216
    .line 217
    :cond_5
    new-instance v1, Lׅ/oc;

    .line 218
    .line 219
    const/4 v3, 0x6

    .line 220
    invoke-direct {v1, v0, v2, v3}, Lׅ/oc;-><init>(Lcom/auris/widget/MsgBusSubscriber;Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v5}, Lׅ/p20;->B()Lׅ/hd;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    iput-object v2, v1, Lׅ/j01;->X:Lׅ/l20;

    .line 228
    .line 229
    new-instance v2, Lׅ/zo1;

    .line 230
    .line 231
    const/4 v3, 0x1

    .line 232
    invoke-direct {v2, v0, v3}, Lׅ/zo1;-><init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v2}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 236
    .line 237
    .line 238
    iget-object v1, v5, Lׅ/p20;->В:Lׅ/gd;

    .line 239
    .line 240
    invoke-virtual {v2, v1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v2, v9}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 244
    .line 245
    .line 246
    iput-object v2, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 247
    .line 248
    return-void

    .line 249
    :cond_6
    check-cast v7, Lׅ/rg1;

    .line 250
    .line 251
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v2, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    check-cast v2, Lׅ/fs;

    .line 260
    .line 261
    iget-object v4, v2, Lׅ/fs;->А:Lׅ/p20;

    .line 262
    .line 263
    new-instance v5, Lׅ/cp1;

    .line 264
    .line 265
    invoke-direct {v5, v7}, Lׅ/cp1;-><init>(Lׅ/rg1;)V

    .line 266
    .line 267
    .line 268
    iput-object v1, v5, Lׅ/cp1;->X:Landroid/net/Uri;

    .line 269
    .line 270
    instance-of v1, v7, Lׅ/te1;

    .line 271
    .line 272
    if-eqz v1, :cond_7

    .line 273
    .line 274
    invoke-interface {v7}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-interface {v7}, Lׅ/qg1;->J0()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    const-string v7, "album"

    .line 283
    .line 284
    filled-new-array {v1, v6, v7}, [Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    iput-object v1, v5, Lׅ/cp1;->В:[Ljava/lang/String;

    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_7
    invoke-interface {v7}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-interface {v7}, Lׅ/ci1;->e()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    const-string v7, "NULL"

    .line 300
    .line 301
    filled-new-array {v1, v6, v7}, [Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    iput-object v1, v5, Lׅ/cp1;->В:[Ljava/lang/String;

    .line 306
    .line 307
    :goto_1
    iget-object v1, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 308
    .line 309
    if-eqz v1, :cond_8

    .line 310
    .line 311
    invoke-virtual {v1}, Lׅ/j01;->В()V

    .line 312
    .line 313
    .line 314
    iput-object v3, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 315
    .line 316
    :cond_8
    new-instance v1, Lׅ/t8;

    .line 317
    .line 318
    const/4 v3, 0x7

    .line 319
    invoke-direct {v1, v3, v2}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4}, Lׅ/p20;->B()Lׅ/hd;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    iput-object v2, v1, Lׅ/j01;->X:Lׅ/l20;

    .line 327
    .line 328
    new-instance v2, Lׅ/zo1;

    .line 329
    .line 330
    const/4 v3, 0x0

    .line 331
    invoke-direct {v2, v0, v3}, Lׅ/zo1;-><init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v2}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 335
    .line 336
    .line 337
    iget-object v1, v4, Lׅ/p20;->В:Lׅ/gd;

    .line 338
    .line 339
    invoke-virtual {v2, v1}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2, v5}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 343
    .line 344
    .line 345
    iput-object v2, v0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/j01;

    .line 346
    .line 347
    return-void

    .line 348
    :cond_9
    new-instance v1, Ljava/lang/AssertionError;

    .line 349
    .line 350
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 351
    .line 352
    .line 353
    throw v1
.end method

.method public final К()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->q:Lcom/auris/widget/list/PowerList;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v1, v0, Lׅ/f71;->B:Lׅ/js;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lׅ/js;->В(Lׅ/f71;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    iget-object v2, v0, Lׅ/ep1;->р:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lׅ/ep1;->c(Lׅ/js;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iput-boolean v2, v0, Lׅ/ep1;->О:Z

    .line 32
    .line 33
    :goto_0
    iget-object v1, v0, Lׅ/ep1;->p:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_2
    :goto_1
    const v0, 0x7f0d0208

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/auris/widget/list/PowerList;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->q:Lcom/auris/widget/list/PowerList;

    .line 49
    .line 50
    new-instance v1, Lׅ/ep1;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getViewCache()Lׅ/e72;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-direct {v1, p0, v4}, Lׅ/ep1;-><init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;Lׅ/e72;)V

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/ep1;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iget v4, v4, Landroid/content/res/Configuration;->orientation:I

    .line 70
    .line 71
    const/4 v5, 0x2

    .line 72
    if-ne v4, v5, :cond_3

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const/4 v2, 0x0

    .line 76
    :goto_2
    new-instance v4, Lׅ/w62;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    const/4 v5, 0x4

    .line 81
    :cond_4
    invoke-virtual {p0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 90
    .line 91
    const/4 v6, -0x1

    .line 92
    invoke-direct {v4, v5, v6, v2}, Lׅ/w62;-><init>(IIF)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Lׅ/m22;

    .line 96
    .line 97
    new-instance v5, Lׅ/sa0;

    .line 98
    .line 99
    new-instance v6, Lׅ/xp;

    .line 100
    .line 101
    invoke-direct {v6, p0}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    invoke-direct {v5, v6, v3}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 105
    .line 106
    .line 107
    invoke-direct {v2, v5}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 108
    .line 109
    .line 110
    iget-object v5, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 111
    .line 112
    invoke-virtual {v5, v4, v1, v2}, Lׅ/x32;->Х(Lׅ/rj0;Lׅ/f71;Lׅ/c81;)V

    .line 113
    .line 114
    .line 115
    iput-object p0, v0, Lcom/auris/widget/list/PowerList;->P:Lׅ/lh0;

    .line 116
    .line 117
    move-object v0, v1

    .line 118
    :goto_3
    iget-object v1, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->s:Landroid/graphics/Bitmap;

    .line 119
    .line 120
    const v2, 0x7f0803ee

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-eqz v2, :cond_5

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_5
    const-string v2, ""

    .line 131
    .line 132
    :goto_4
    invoke-virtual {v0, v1, v2, v3}, Lׅ/ep1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final declared-synchronized Н()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/oa0;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/oa0;->B:Z

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/x8;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    new-instance v1, Lׅ/yo1;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {v1, p0, v2}, Lׅ/yo1;-><init>(Lcom/auris/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    throw v0
.end method
