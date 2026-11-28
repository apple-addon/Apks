.class public final synthetic LD9/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lpg/d;
.implements LDh/g;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;ZLM6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD9/l;->a:Ljava/lang/Object;

    iput-object p3, p0, LD9/l;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, LD9/l;->a:Ljava/lang/Object;

    iput-object p2, p0, LD9/l;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    iget-object v0, p0, LD9/l;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LD9/q;->c()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "RemoveOfflineAvailableMLAction1111 There was an error while trying to clear the item downloaded state  of an entity with type "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LD9/l;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, LM6/d;

    .line 35
    .line 36
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, " and ERROR is "

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iget-object p1, v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/common/views/p0;->d:I

    .line 4
    .line 5
    iget-object v0, p0, LD9/l;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/common/views/p0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 20
    .line 21
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 34
    .line 35
    invoke-static {p1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v2, Landroid/graphics/Canvas;

    .line 40
    .line 41
    invoke-direct {v2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LD9/l;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance v2, Ljava/io/File;

    .line 56
    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p0, "/"

    .line 70
    .line 71
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/p0;->getBitmapName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-direct {v2, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    :try_start_0
    new-instance p0, Ljava/io/FileOutputStream;

    .line 99
    .line 100
    invoke-direct {p0, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 101
    .line 102
    .line 103
    :try_start_1
    sget-object v0, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 104
    .line 105
    const/16 v3, 0x64

    .line 106
    .line 107
    invoke-virtual {p1, v0, v3, p0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V

    .line 114
    .line 115
    .line 116
    new-instance p1, Lcom/apple/android/mediaservices/utils/b;

    .line 117
    .line 118
    invoke-direct {p1, v2}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V

    .line 122
    .line 123
    .line 124
    return-object p1

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    move-object v1, p0

    .line 127
    goto :goto_0

    .line 128
    :catchall_1
    move-exception p1

    .line 129
    goto :goto_0

    .line 130
    :catch_0
    move-object p0, v1

    .line 131
    :catch_1
    :try_start_2
    new-instance p1, Lcom/apple/android/mediaservices/utils/b;

    .line 132
    .line 133
    invoke-direct {p1, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    .line 135
    .line 136
    if-eqz p0, :cond_1

    .line 137
    .line 138
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V

    .line 139
    .line 140
    .line 141
    :cond_1
    return-object p1

    .line 142
    :goto_0
    if-eqz v1, :cond_2

    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 145
    .line 146
    .line 147
    :cond_2
    throw p1
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LD9/l;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, LD9/l;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lpg/a;

    .line 8
    .line 9
    :try_start_0
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lpg/a;->f:Lpg/d;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lpg/d;->c(Lpg/v;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 24
    .line 25
    .line 26
    throw p0
.end method
