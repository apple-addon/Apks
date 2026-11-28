.class Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->downLoadImage(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Ljava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$imageview:Landroid/widget/ImageView;

.field final synthetic val$mCurrentPhotoFile:Ljava/io/File;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Landroid/content/Context;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$imageview:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$mCurrentPhotoFile:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$imageview:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$context:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    :try_start_0
    new-instance p3, Ljava/io/File;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "/HibyMusic/Userinfo/"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getEmail()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->getemailname(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p2, "/"

    .line 53
    .line 54
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-direct {p3, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/io/File;->exists()Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_0

    .line 69
    .line 70
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$mCurrentPhotoFile:Ljava/io/File;

    .line 71
    .line 72
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception p1

    .line 80
    goto :goto_1

    .line 81
    :cond_0
    :goto_0
    invoke-virtual {p3}, Ljava/io/File;->mkdirs()Z

    .line 82
    .line 83
    .line 84
    sget-object p2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 85
    .line 86
    new-instance p3, Ljava/io/FileOutputStream;

    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$6;->val$mCurrentPhotoFile:Ljava/io/File;

    .line 89
    .line 90
    invoke-direct {p3, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 91
    .line 92
    .line 93
    const/16 v0, 0x64

    .line 94
    .line 95
    invoke-virtual {p1, p2, v0, p3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    :goto_2
    return-void
.end method
