.class Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$InstanceHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InstanceHolder"
.end annotation


# static fields
.field private static final instance:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;-><init>(Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$InstanceHolder;->instance:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100()Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager$InstanceHolder;->instance:Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;

    .line 2
    .line 3
    return-object v0
.end method
