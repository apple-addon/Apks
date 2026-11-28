.class public Li6/f$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/c$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li6/f$c;->onMultiClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

.field public final synthetic b:I

.field public final synthetic c:Li6/f$c;


# direct methods
.method public constructor <init>(Li6/f$c;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Li6/f$c$a;->c:Li6/f$c;

    .line 2
    .line 3
    iput-object p2, p0, Li6/f$c$a;->a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 4
    .line 5
    iput p3, p0, Li6/f$c$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public isLogin()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Li6/f$c$a;->a:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Li6/f$c$a$a;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Li6/f$c$a$a;-><init>(Li6/f$c$a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
