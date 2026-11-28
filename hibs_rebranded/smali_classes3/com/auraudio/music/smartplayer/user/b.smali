.class public final synthetic Lcom/auraudio/music/smartplayer/user/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/user/UserManager;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/b;->a:Lcom/auraudio/music/smartplayer/user/UserManager;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/b;->b:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/b;->a:Lcom/auraudio/music/smartplayer/user/UserManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/b;->b:Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->d(Lcom/auraudio/music/smartplayer/user/UserManager;Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;Ljava/lang/Throwable;)V

    return-void
.end method
