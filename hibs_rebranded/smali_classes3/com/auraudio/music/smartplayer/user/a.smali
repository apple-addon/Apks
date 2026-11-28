.class public final synthetic Lcom/auraudio/music/smartplayer/user/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/a;->a:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/a;->a:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method
