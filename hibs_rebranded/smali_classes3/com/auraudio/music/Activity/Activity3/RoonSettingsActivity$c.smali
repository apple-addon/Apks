.class public Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->Z3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->stopRaatService()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->O3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->O3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->P3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;)Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->Q3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->Q3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$e;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1, v0}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonHiByAudioCallback(Lcom/hiby/music/roon/util/RoonHiByAudioOutPutCallBack;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->N3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->N3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->v3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Loa/c;)Loa/c;

    .line 4
    .line 5
    .line 6
    return-void
.end method
