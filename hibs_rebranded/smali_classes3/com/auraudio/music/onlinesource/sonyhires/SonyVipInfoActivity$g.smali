.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->a4()V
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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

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
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getRemainingDays()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 15
    .line 16
    invoke-static {v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getRemainingDays()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/16 v0, 0xa

    .line 41
    .line 42
    if-le p1, v0, :cond_1

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 45
    .line 46
    invoke-static {p1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/lang/Runnable;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-wide/16 v1, 0x3e8

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g$a;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->O(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/16 v0, 0xa

    .line 27
    .line 28
    if-le p1, v0, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;I)I

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;)Ljava/lang/Runnable;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-wide/16 v1, 0x3e8

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity$g;->a(Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
