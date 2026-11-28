.class public Lcom/auraudio/music/onlinesource/sonyhires/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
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
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->b:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/online/sony/SonyUserVipData;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->i(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->isLogin()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->i(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->b:Landroid/app/Activity;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->O(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$b;->a(Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
