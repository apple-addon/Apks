.class public Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static mStreamOrderPlanList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;",
            ">;"
        }
    .end annotation
.end field

.field public static mStreamUser:Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;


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

.method public static cleanCache()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamUser:Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;

    .line 3
    .line 4
    sput-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamOrderPlanList:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method

.method public static getmStreamOrderPlanList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamOrderPlanList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getmStreamUser()Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamUser:Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;

    .line 2
    .line 3
    return-object v0
.end method

.method public static setmStreamOrderPlanList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamOrderPlan;",
            ">;)V"
        }
    .end annotation

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamOrderPlanList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static setmStreamUser(Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/auraudio/music/smartplayer/online/DingFan/MemberCache;->mStreamUser:Lcom/auraudio/music/smartplayer/online/DingFan/JsonStreamUser;

    .line 2
    .line 3
    return-void
.end method
