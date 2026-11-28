.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VipChangeListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public changeHifiVipDate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public changeSonyVipData()V
    .locals 0

    return-void
.end method
