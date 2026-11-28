.class public final synthetic Lcom/auraudio/music/Activity/F0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$ICueFileEncoding;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getEncoding(Ljava/io/File;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->J2(Ljava/io/File;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
