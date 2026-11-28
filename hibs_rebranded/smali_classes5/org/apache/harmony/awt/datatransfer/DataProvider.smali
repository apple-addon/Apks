.class public interface abstract Lorg/apache/harmony/awt/datatransfer/DataProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final FORMAT_FILE_LIST:Ljava/lang/String; = "application/x-java-file-list"

.field public static final FORMAT_HTML:Ljava/lang/String; = "text/html"

.field public static final FORMAT_IMAGE:Ljava/lang/String; = "image/x-java-image"

.field public static final FORMAT_TEXT:Ljava/lang/String; = "text/plain"

.field public static final FORMAT_URL:Ljava/lang/String; = "application/x-java-url"

.field public static final TYPE_FILELIST:Ljava/lang/String; = "application/x-java-file-list"

.field public static final TYPE_HTML:Ljava/lang/String; = "text/html"

.field public static final TYPE_IMAGE:Ljava/lang/String; = "image/x-java-image"

.field public static final TYPE_PLAINTEXT:Ljava/lang/String; = "text/plain"

.field public static final TYPE_SERIALIZED:Ljava/lang/String; = "application/x-java-serialized-object"

.field public static final TYPE_TEXTENCODING:Ljava/lang/String; = "application/x-java-text-encoding"

.field public static final TYPE_URILIST:Ljava/lang/String; = "text/uri-list"

.field public static final TYPE_URL:Ljava/lang/String; = "application/x-java-url"

.field public static final uriFlavor:Ljava/awt/datatransfer/DataFlavor;

.field public static final urlFlavor:Ljava/awt/datatransfer/DataFlavor;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/awt/datatransfer/DataFlavor;

    .line 2
    .line 3
    const-string v1, "application/x-java-url;class=java.net.URL"

    .line 4
    .line 5
    const-string v2, "URL"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/awt/datatransfer/DataFlavor;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lorg/apache/harmony/awt/datatransfer/DataProvider;->urlFlavor:Ljava/awt/datatransfer/DataFlavor;

    .line 11
    .line 12
    new-instance v0, Ljava/awt/datatransfer/DataFlavor;

    .line 13
    .line 14
    const-string v1, "text/uri-list"

    .line 15
    .line 16
    const-string v2, "URI"

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Ljava/awt/datatransfer/DataFlavor;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lorg/apache/harmony/awt/datatransfer/DataProvider;->uriFlavor:Ljava/awt/datatransfer/DataFlavor;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public abstract getFileList()[Ljava/lang/String;
.end method

.method public abstract getHTML()Ljava/lang/String;
.end method

.method public abstract getNativeFormats()[Ljava/lang/String;
.end method

.method public abstract getRawBitmap()Lorg/apache/harmony/awt/datatransfer/RawBitmap;
.end method

.method public abstract getSerializedObject(Ljava/lang/Class;)[B
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)[B"
        }
    .end annotation
.end method

.method public abstract getText()Ljava/lang/String;
.end method

.method public abstract getURL()Ljava/lang/String;
.end method

.method public abstract isNativeFormatAvailable(Ljava/lang/String;)Z
.end method
