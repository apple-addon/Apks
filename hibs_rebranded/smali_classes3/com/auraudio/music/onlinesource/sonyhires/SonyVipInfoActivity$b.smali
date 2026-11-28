.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->updateVipInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/online/sony/SonyUserVipData;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/online/sony/SonyUserVipData;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getRemainingDays()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->O(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$b;->a(Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
