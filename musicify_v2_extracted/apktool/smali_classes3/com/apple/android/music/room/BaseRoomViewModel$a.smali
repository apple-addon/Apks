.class public final Lcom/apple/android/music/room/BaseRoomViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/BaseRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/BaseRoomViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel$a;->a:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel$a;->a:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->e(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/model/BaseResponse;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->d(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/model/BaseResponse;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
