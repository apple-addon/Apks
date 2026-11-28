.class public Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Lׅ/ug0;


# static fields
.field public static final synthetic F:I


# instance fields
.field public D:Landroid/widget/TextView;

.field public final E:Lׅ/v8;

.field public f:Lׅ/e90;

.field public g:Landroid/os/HandlerThread;

.field public h:Landroid/os/Handler;

.field public final i:Lׅ/vg;

.field public final j:Lׅ/vg;

.field public final k:Lׅ/vg;

.field public l:Z

.field public m:Z

.field public n:Lcom/maxmpz/widget/MsgBus;

.field public q:Lcom/maxmpz/widget/list/PowerList;

.field public r:Lׅ/sn1;

.field public s:Landroid/graphics/Bitmap;

.field public t:Z

.field public u:Lׅ/rn1;

.field public v:Landroid/widget/CheckBox;

.field public w:Landroid/widget/CheckBox;

.field public z:Lׅ/ez0;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/vg;

    .line 5
    .line 6
    invoke-direct {v0}, Lׅ/vg;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/vg;

    .line 10
    .line 11
    new-instance v0, Lׅ/vg;

    .line 12
    .line 13
    invoke-direct {v0}, Lׅ/vg;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/vg;

    .line 17
    .line 18
    new-instance v0, Lׅ/vg;

    .line 19
    .line 20
    invoke-direct {v0}, Lׅ/vg;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/vg;

    .line 24
    .line 25
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    new-instance v0, Lׅ/v8;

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
    invoke-direct {v0, p0, v1, v2}, Lׅ/v8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/v8;

    .line 41
    .line 42
    return-void
.end method

.method public static K(Ljava/io/File;Landroid/graphics/Bitmap;Z)V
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
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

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
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_3
    move-exception p0

    .line 81
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 82
    .line 83
    .line 84
    throw p0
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


# virtual methods
.method public final H(I)V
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
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/DialogBehavior;->С(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic O(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic O0(Lׅ/s51;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic f(Lׅ/s51;Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public mayBeDownloadAlbumArt(Lׅ/gf1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLׅ/ff1;Ljava/lang/String;)Z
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
    invoke-interface/range {v1 .. v7}, Lׅ/eg1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-interface/range {p1 .. p1}, Lׅ/eg1;->r0()Ljava/lang/String;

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
    invoke-static {v1}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    check-cast v9, Lׅ/eg1;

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
    invoke-interface/range {v9 .. v15}, Lׅ/eg1;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v9}, Lׅ/eg1;->r0()Ljava/lang/String;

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
    invoke-static {v2}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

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
    new-instance v3, Lׅ/rn1;

    .line 94
    .line 95
    invoke-interface/range {p1 .. p1}, Lׅ/rg1;->Р()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    move-object/from16 v6, p1

    .line 100
    .line 101
    invoke-direct {v3, v6, v1, v5, v2}, Lׅ/rn1;-><init>(Lׅ/gf1;Ljava/lang/String;ILjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/rn1;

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
    iget-boolean v1, v3, Lׅ/rn1;->c:Z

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
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 142
    .line 143
    if-eqz v1, :cond_2

    .line 144
    .line 145
    new-instance v4, Lׅ/ka;

    .line 146
    .line 147
    const/16 v5, 0x18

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
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/rn1;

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
    sget-boolean p3, Lׅ/fi1;->В:Z

    .line 19
    .line 20
    if-nez p3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->resolvePath(Landroid/net/Uri;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    new-instance p2, Lׅ/ka1;

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p2, p0, p3, v0, v1}, Lׅ/ka1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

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
    new-instance v0, Lׅ/ls0;

    .line 49
    .line 50
    const/16 v1, 0x19

    .line 51
    .line 52
    invoke-direct {v0, p0, p3, p2, v1}, Lׅ/ls0;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    move-object v5, v0

    .line 56
    :goto_0
    iget-object v4, p1, Lׅ/rn1;->C:Ljava/lang/String;

    .line 57
    .line 58
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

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
    iget-object p1, p1, Lׅ/rn1;->С:Ljava/lang/String;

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
    new-instance v2, Lׅ/kr;

    .line 73
    .line 74
    const/4 v7, 0x1

    .line 75
    move-object v3, p0

    .line 76
    invoke-direct/range {v2 .. v7}, Lׅ/kr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Р()V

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
    const v0, 0x7f080507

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
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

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
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->s:Landroid/graphics/Bitmap;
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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->g:Landroid/os/HandlerThread;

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
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

    .line 78
    .line 79
    new-instance p1, Lׅ/e90;

    .line 80
    .line 81
    invoke-direct {p1, p0, v0}, Lׅ/e90;-><init>(Landroid/content/Context;Z)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/e90;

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
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 94
    .line 95
    const v1, 0x7f080507

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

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
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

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
    sget-object p1, Lׅ/p20;->G:Lׅ/mt1;

    .line 137
    .line 138
    iget-boolean p1, p1, Lׅ/hh;->А:Z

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
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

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
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->v:Landroid/widget/CheckBox;

    .line 169
    .line 170
    new-instance v0, Lׅ/gv0;

    .line 171
    .line 172
    invoke-direct {v0, p0, v3}, Lׅ/gv0;-><init>(Landroid/view/View$OnClickListener;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 176
    .line 177
    .line 178
    const p1, 0x7f0d057c

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    check-cast p1, Landroid/widget/CheckBox;

    .line 186
    .line 187
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 188
    .line 189
    const p1, 0x7f0d0236

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    check-cast p1, Landroid/widget/TextView;

    .line 197
    .line 198
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->D:Landroid/widget/TextView;

    .line 199
    .line 200
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->k:Lׅ/vg;

    .line 201
    .line 202
    const/4 v0, 0x3

    .line 203
    iput v0, p1, Lׅ/vg;->A:I

    .line 204
    .line 205
    iget-object v1, p1, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 206
    .line 207
    iput-boolean v3, v1, Landroid/graphics/BitmapFactory$Options;->inPreferQualityOverSpeed:Z

    .line 208
    .line 209
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->i:Lׅ/vg;

    .line 210
    .line 211
    iput v0, v1, Lׅ/vg;->A:I

    .line 212
    .line 213
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->j:Lׅ/vg;

    .line 214
    .line 215
    iput v0, v2, Lׅ/vg;->A:I

    .line 216
    .line 217
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->l:Z

    .line 218
    .line 219
    invoke-static {v0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    const/4 v4, 0x2

    .line 224
    mul-int/lit8 v3, v3, 0x2

    .line 225
    .line 226
    invoke-virtual {p1, v3}, Lׅ/vg;->В(I)V

    .line 227
    .line 228
    .line 229
    invoke-static {v0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    invoke-virtual {v1, p1}, Lׅ/vg;->В(I)V

    .line 234
    .line 235
    .line 236
    invoke-static {v0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->getTexSize(Z)I

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    invoke-virtual {v2, p1}, Lׅ/vg;->В(I)V

    .line 241
    .line 242
    .line 243
    new-instance p1, Lׅ/mn1;

    .line 244
    .line 245
    invoke-direct {p1, p0, v4}, Lׅ/mn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 246
    .line 247
    .line 248
    iget-object v0, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 249
    .line 250
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method public final onDestroy()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Р()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->n:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDestroy()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v1, v0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/sn1;->р:Ljava/util/ArrayList;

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
    check-cast v6, Lׅ/on1;

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    iget-object v7, v6, Lׅ/on1;->В:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    if-eqz v7, :cond_0

    .line 44
    .line 45
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 46
    .line 47
    .line 48
    iput-object v5, v6, Lׅ/on1;->В:Landroid/graphics/Bitmap;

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
    check-cast v2, Lׅ/on1;

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    iget-object v4, v2, Lׅ/on1;->В:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 72
    .line 73
    .line 74
    iput-object v5, v2, Lׅ/on1;->В:Landroid/graphics/Bitmap;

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
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onDialogCollapsed(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onDialogCollapsed(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->Р()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onItemClick(Lׅ/s51;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->u:Lׅ/rn1;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget p1, p1, Lׅ/s51;->В:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 8
    .line 9
    if-ltz p1, :cond_3

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    iget v2, v1, Lׅ/a61;->x:I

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
    iget-object v1, v1, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lׅ/on1;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object p1, v3

    .line 37
    :goto_0
    iget-object v1, p1, Lׅ/on1;->В:Landroid/graphics/Bitmap;

    .line 38
    .line 39
    iget-boolean p1, p1, Lׅ/on1;->А:Z

    .line 40
    .line 41
    :goto_1
    new-instance v7, Lׅ/ev0;

    .line 42
    .line 43
    invoke-direct {v7, v1, p1}, Lׅ/ev0;-><init>(Landroid/graphics/Bitmap;Z)V

    .line 44
    .line 45
    .line 46
    iget-object v6, v0, Lׅ/rn1;->C:Ljava/lang/String;

    .line 47
    .line 48
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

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
    iget-object v3, v0, Lׅ/rn1;->С:Ljava/lang/String;

    .line 57
    .line 58
    :cond_2
    move-object v8, v3

    .line 59
    new-instance v4, Lׅ/kr;

    .line 60
    .line 61
    const/4 v9, 0x1

    .line 62
    move-object v5, p0

    .line 63
    invoke-direct/range {v4 .. v9}, Lׅ/kr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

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

.method public final К()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/e90;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, v1, Lׅ/e90;->B:Z

    .line 9
    .line 10
    :cond_0
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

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
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/v8;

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
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->H(I)V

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
    check-cast v6, Lׅ/bf1;

    .line 58
    .line 59
    if-eqz v6, :cond_9

    .line 60
    .line 61
    invoke-virtual {v6, v1}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    instance-of v8, v7, Lׅ/gf1;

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
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->H(I)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_3
    instance-of v4, v7, Lׅ/ie1;

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    const-string v8, "__DataAPI"

    .line 102
    .line 103
    if-eqz v4, :cond_6

    .line 104
    .line 105
    check-cast v7, Lׅ/ie1;

    .line 106
    .line 107
    invoke-virtual {v7}, Lׅ/ie1;->u1()Lׅ/ff1;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lׅ/gf1;

    .line 112
    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    invoke-virtual {v7, v1}, Lׅ/je1;->w0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    iget-object v10, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 120
    .line 121
    const v11, 0x7f080060

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    invoke-interface {v4}, Lׅ/ae1;->р()I

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    invoke-virtual {v12, v13, v2}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    invoke-static {v12, v11}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    iget-object v10, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->w:Landroid/widget/CheckBox;

    .line 148
    .line 149
    invoke-virtual {v10, v5}, Landroid/view/View;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_4
    move-object v9, v3

    .line 154
    :goto_0
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v5, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    check-cast v5, Lׅ/yq;

    .line 163
    .line 164
    iget-object v8, v5, Lׅ/yq;->А:Lׅ/e10;

    .line 165
    .line 166
    new-instance v10, Lׅ/qn1;

    .line 167
    .line 168
    invoke-direct {v10, v7}, Lׅ/qn1;-><init>(Lׅ/gf1;)V

    .line 169
    .line 170
    .line 171
    iput-object v1, v10, Lׅ/qn1;->X:Landroid/net/Uri;

    .line 172
    .line 173
    iput-object v9, v10, Lׅ/qn1;->х:Landroid/net/Uri;

    .line 174
    .line 175
    iput-object v4, v10, Lׅ/qn1;->Х:Lׅ/gf1;

    .line 176
    .line 177
    invoke-virtual {v6}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    const-string v18, "file_type"

    .line 185
    .line 186
    const-string v19, "name_without_number"

    .line 187
    .line 188
    const-string v11, "folder_files._id"

    .line 189
    .line 190
    const-string v12, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 191
    .line 192
    const-string v13, "title_tag"

    .line 193
    .line 194
    const-string v14, "folder_files.album_id"

    .line 195
    .line 196
    const-string v15, "folder_files.artist_id"

    .line 197
    .line 198
    const-string v16, "album"

    .line 199
    .line 200
    const-string v17, "CASE file_type WHEN 23 THEN artist_tag ELSE (CASE artists._id WHEN 1000 THEN NULL ELSE artist END) END"

    .line 201
    .line 202
    filled-new-array/range {v11 .. v19}, [Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    iput-object v1, v10, Lׅ/qn1;->В:[Ljava/lang/String;

    .line 207
    .line 208
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 209
    .line 210
    if-eqz v1, :cond_5

    .line 211
    .line 212
    invoke-virtual {v1}, Lׅ/ez0;->В()V

    .line 213
    .line 214
    .line 215
    iput-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 216
    .line 217
    :cond_5
    new-instance v1, Lׅ/nc;

    .line 218
    .line 219
    const/4 v3, 0x6

    .line 220
    invoke-direct {v1, v0, v5, v3}, Lׅ/nc;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v8}, Lׅ/e10;->B()Lׅ/hd;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    iput-object v3, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 228
    .line 229
    new-instance v3, Lׅ/nn1;

    .line 230
    .line 231
    invoke-direct {v3, v0, v2}, Lׅ/nn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v3}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 235
    .line 236
    .line 237
    iget-object v1, v8, Lׅ/e10;->В:Lׅ/gd;

    .line 238
    .line 239
    invoke-virtual {v3, v1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v10}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 243
    .line 244
    .line 245
    iput-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 246
    .line 247
    return-void

    .line 248
    :cond_6
    check-cast v7, Lׅ/gf1;

    .line 249
    .line 250
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v2, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    check-cast v2, Lׅ/yq;

    .line 259
    .line 260
    iget-object v4, v2, Lׅ/yq;->А:Lׅ/e10;

    .line 261
    .line 262
    new-instance v6, Lׅ/qn1;

    .line 263
    .line 264
    invoke-direct {v6, v7}, Lׅ/qn1;-><init>(Lׅ/gf1;)V

    .line 265
    .line 266
    .line 267
    iput-object v1, v6, Lׅ/qn1;->X:Landroid/net/Uri;

    .line 268
    .line 269
    instance-of v1, v7, Lׅ/id1;

    .line 270
    .line 271
    if-eqz v1, :cond_7

    .line 272
    .line 273
    invoke-interface {v7}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-interface {v7}, Lׅ/ff1;->I0()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v7

    .line 281
    const-string v8, "album"

    .line 282
    .line 283
    filled-new-array {v1, v7, v8}, [Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    iput-object v1, v6, Lׅ/qn1;->В:[Ljava/lang/String;

    .line 288
    .line 289
    goto :goto_1

    .line 290
    :cond_7
    invoke-interface {v7}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-interface {v7}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    const-string v8, "NULL"

    .line 299
    .line 300
    filled-new-array {v1, v7, v8}, [Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    iput-object v1, v6, Lׅ/qn1;->В:[Ljava/lang/String;

    .line 305
    .line 306
    :goto_1
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 307
    .line 308
    if-eqz v1, :cond_8

    .line 309
    .line 310
    invoke-virtual {v1}, Lׅ/ez0;->В()V

    .line 311
    .line 312
    .line 313
    iput-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 314
    .line 315
    :cond_8
    new-instance v1, Lׅ/r8;

    .line 316
    .line 317
    const/4 v3, 0x7

    .line 318
    invoke-direct {v1, v3, v2}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v4}, Lׅ/e10;->B()Lׅ/hd;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    iput-object v2, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 326
    .line 327
    new-instance v2, Lׅ/nn1;

    .line 328
    .line 329
    invoke-direct {v2, v0, v5}, Lׅ/nn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1, v2}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 333
    .line 334
    .line 335
    iget-object v1, v4, Lׅ/e10;->В:Lׅ/gd;

    .line 336
    .line 337
    invoke-virtual {v2, v1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2, v6}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 341
    .line 342
    .line 343
    iput-object v2, v0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->z:Lׅ/ez0;

    .line 344
    .line 345
    return-void

    .line 346
    :cond_9
    new-instance v1, Ljava/lang/AssertionError;

    .line 347
    .line 348
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 349
    .line 350
    .line 351
    throw v1
.end method

.method public final Н()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->q:Lcom/maxmpz/widget/list/PowerList;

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
    iget-object v1, v0, Lׅ/a61;->B:Lׅ/cr;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lׅ/cr;->В(Lׅ/a61;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    iget-object v2, v0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lׅ/sn1;->c(Lׅ/cr;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iput-boolean v2, v0, Lׅ/sn1;->О:Z

    .line 32
    .line 33
    :goto_0
    iget-object v1, v0, Lׅ/sn1;->p:Ljava/util/ArrayList;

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
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->q:Lcom/maxmpz/widget/list/PowerList;

    .line 49
    .line 50
    new-instance v1, Lׅ/sn1;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getViewCache()Lׅ/u62;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-direct {v1, p0, v4}, Lׅ/sn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;Lׅ/u62;)V

    .line 57
    .line 58
    .line 59
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->r:Lׅ/sn1;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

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
    new-instance v4, Lׅ/n62;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    const/4 v5, 0x4

    .line 81
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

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
    invoke-direct {v4, v5, v6, v2}, Lׅ/n62;-><init>(IIF)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Lׅ/z12;

    .line 96
    .line 97
    new-instance v5, Lׅ/k90;

    .line 98
    .line 99
    new-instance v6, Lׅ/qo;

    .line 100
    .line 101
    invoke-direct {v6, p0}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    invoke-direct {v5, v6, v3}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 105
    .line 106
    .line 107
    invoke-direct {v2, v5}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 108
    .line 109
    .line 110
    iget-object v5, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 111
    .line 112
    invoke-virtual {v5, v4, v1, v2}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

    .line 113
    .line 114
    .line 115
    iput-object p0, v0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 116
    .line 117
    move-object v0, v1

    .line 118
    :goto_3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->s:Landroid/graphics/Bitmap;

    .line 119
    .line 120
    const v2, 0x7f080477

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
    invoke-virtual {v0, v1, v2, v3}, Lׅ/sn1;->С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final declared-synchronized Р()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->f:Lׅ/e90;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/e90;->B:Z

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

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
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->E:Lׅ/v8;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;->h:Landroid/os/Handler;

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
    new-instance v1, Lׅ/mn1;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-direct {v1, p0, v2}, Lׅ/mn1;-><init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;I)V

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
