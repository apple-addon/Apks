.class final Lcom/apple/android/music/model/notifications/InAppSyncResponse$CommandList;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/notifications/InAppSyncResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "CommandList"
.end annotation


# instance fields
.field private commands:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InAppSyncResponse;


# direct methods
.method private constructor <init>(Lcom/apple/android/music/model/notifications/InAppSyncResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InAppSyncResponse$CommandList;->this$0:Lcom/apple/android/music/model/notifications/InAppSyncResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/model/notifications/InAppSyncResponse$CommandList;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InAppSyncResponse$CommandList;->commands:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getCommands()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InAppSyncResponse$CommandList;->commands:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
