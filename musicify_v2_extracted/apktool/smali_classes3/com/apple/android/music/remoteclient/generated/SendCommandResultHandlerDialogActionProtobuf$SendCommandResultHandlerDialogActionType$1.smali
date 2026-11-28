.class Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/protobuf/K$d<",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public findValueByNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;
    .locals 0

    .line 2
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic findValueByNumber(I)Lcom/google/protobuf/K$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType$1;->findValueByNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType;

    move-result-object p0

    return-object p0
.end method
