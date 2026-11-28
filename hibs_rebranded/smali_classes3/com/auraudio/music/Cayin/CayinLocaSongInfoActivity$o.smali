.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "o"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;->b:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;->a:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LH4/D;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LH4/D;

    .line 15
    .line 16
    sget-object v2, LH4/D;->g:Ljava/lang/String;

    .line 17
    .line 18
    const/16 v3, 0x16

    .line 19
    .line 20
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;->b:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/F1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;->b:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/F1;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-boolean v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;->a:Z

    .line 41
    .line 42
    invoke-virtual {v0, v1}, LP6/F1;->E(Z)V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->isScan()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->resumeCurrentPosition()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method
