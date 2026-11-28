.class Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMediaListInfoUpdate(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$5;->$SwitchMap$com$hiby$music$smartlink$client$SmartLinkUI:[I

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    const-string v3, "3#0@[07]"

    const-string v4, ""

    const-string v5, "1#1@[09]"

    const-string v6, "1#1@[08]"

    const-string v7, "2#1@[02]"

    const-string v8, "[SmartLink]"

    const-string v9, "2#0@[06]"

    const-string v10, "1#0@[02]"

    const/4 v11, 0x0

    const-class v12, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    const/4 v13, 0x1

    const/4 v14, 0x0

    packed-switch v2, :pswitch_data_0

    goto/16 :goto_d

    .line 2
    :pswitch_0
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getResult()I

    move-result v2

    if-ltz v2, :cond_33

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_33

    .line 4
    const-string v2, "all"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1600(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    goto/16 :goto_d

    .line 6
    :cond_0
    const-string v2, "1#1@[00]"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 7
    const-string v1, "[SmartLink]1#1@[00]"

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    if-eqz v1, :cond_33

    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    goto/16 :goto_d

    .line 9
    :cond_1
    const-string v2, "1#1@[01]"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 10
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    goto/16 :goto_d

    .line 12
    :cond_2
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    .line 13
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    .line 14
    invoke-virtual {v1, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_0

    .line 15
    :cond_3
    invoke-virtual {v1, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 16
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v1, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v1, :cond_4

    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 18
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v1

    invoke-virtual {v1, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    goto/16 :goto_d

    .line 19
    :cond_5
    invoke-virtual {v1, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_33

    .line 20
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1700(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 21
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2, v14, v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$900(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;ZLjava/lang/String;)V

    .line 22
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Server:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    invoke-static {v1, v14, v13}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    goto/16 :goto_d

    .line 25
    :cond_6
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v2

    if-eqz v2, :cond_7

    .line 26
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 27
    :cond_7
    invoke-static {v1}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getPlaylistSizeFromRemote(Ljava/lang/String;)Z

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v1

    invoke-virtual {v1, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    goto/16 :goto_d

    .line 29
    :pswitch_1
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 30
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$5;->$SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    if-eq v2, v13, :cond_8

    .line 31
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    move-result-object v2

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    goto :goto_1

    .line 32
    :cond_8
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v2, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v2, :cond_9

    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 34
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 35
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    move-result-object v2

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->toName:Ljava/lang/String;

    invoke-interface {v2, v3, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onSuccess(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    :goto_1
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1502(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    goto/16 :goto_d

    .line 37
    :pswitch_2
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 38
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$5;->$SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    if-eq v2, v13, :cond_a

    .line 39
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    move-result-object v2

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-interface {v2, v3, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    goto :goto_3

    .line 40
    :cond_a
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    if-eqz v2, :cond_d

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_d

    .line 41
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 42
    invoke-virtual {v2, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_c

    .line 43
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v2, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v2, :cond_b

    .line 44
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 45
    :cond_b
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    goto :goto_2

    .line 46
    :cond_c
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    goto :goto_2

    .line 48
    :cond_d
    iput-object v4, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 49
    :goto_2
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    move-result-object v2

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    invoke-interface {v2, v1, v14}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onSuccess(Ljava/lang/String;Z)V

    .line 50
    :goto_3
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1202(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    goto/16 :goto_d

    .line 51
    :pswitch_3
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 52
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$5;->$SwitchMap$com$hiby$music$smartlink$source$ActionMsg:[I

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    if-eq v2, v13, :cond_e

    .line 53
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    move-result-object v2

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    goto :goto_4

    .line 54
    :cond_e
    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    if-eqz v1, :cond_f

    move-object v4, v1

    .line 55
    :cond_f
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$700(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    if-eqz v1, :cond_10

    .line 56
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_12

    .line 57
    :cond_10
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v1, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v1, :cond_11

    .line 58
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 59
    :cond_11
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v1

    invoke-virtual {v1, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 60
    :cond_12
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    if-nez v1, :cond_13

    .line 61
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    .line 62
    :cond_13
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    move-result-object v2

    invoke-interface {v2, v4, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;->onSuccess(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 63
    :goto_4
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1302(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    goto/16 :goto_d

    .line 64
    :pswitch_4
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    if-eqz v2, :cond_16

    .line 65
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 66
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 67
    invoke-virtual {v2, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_16

    .line 68
    :cond_14
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v2

    if-eqz v2, :cond_15

    .line 69
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 70
    :cond_15
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    goto :goto_5

    .line 71
    :cond_16
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    if-eqz v2, :cond_17

    invoke-virtual {v2, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 72
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    invoke-static {v2, v14, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$900(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;ZLjava/lang/String;)V

    .line 73
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    goto :goto_5

    .line 75
    :cond_17
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 77
    :goto_5
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 78
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    move-result-object v2

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    iget-object v4, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultIds:Ljava/util/List;

    invoke-interface {v2, v3, v4, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;->callback(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 79
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1202(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    goto/16 :goto_d

    .line 80
    :pswitch_5
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    if-eqz v2, :cond_1a

    .line 81
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 82
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 83
    invoke-virtual {v2, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1a

    .line 84
    :cond_18
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v2

    if-eqz v2, :cond_19

    .line 85
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 86
    :cond_19
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    goto :goto_6

    .line 87
    :cond_1a
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    if-eqz v2, :cond_1b

    invoke-virtual {v2, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1b

    .line 88
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    invoke-static {v2, v14, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$900(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;ZLjava/lang/String;)V

    .line 89
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 90
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    goto :goto_6

    .line 91
    :cond_1b
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 92
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 93
    :goto_6
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 94
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    move-result-object v2

    iget-object v3, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    iget-object v4, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    iget-object v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultIds:Ljava/util/List;

    invoke-interface {v2, v3, v4, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;->callback(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 95
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$1102(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    goto/16 :goto_d

    .line 96
    :pswitch_6
    iget-object v2, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->toName:Ljava/lang/String;

    if-eqz v2, :cond_1f

    .line 97
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$700(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    if-eqz v3, :cond_1c

    .line 98
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1c

    .line 99
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v3, :cond_1c

    .line 100
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 101
    :cond_1c
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v3

    if-nez v3, :cond_1d

    .line 102
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v3

    :cond_1d
    if-eqz v3, :cond_1e

    .line 103
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 104
    :cond_1e
    invoke-static {v2}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getPlaylistSizeFromRemote(Ljava/lang/String;)Z

    .line 105
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object v2

    invoke-virtual {v2, v12}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 106
    :cond_1f
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$800(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 107
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$800(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    move-result-object v2

    iget v1, v1, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultSize:I

    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 108
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$802(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    goto/16 :goto_d

    .line 109
    :pswitch_7
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 110
    invoke-virtual {v2, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_33

    .line 111
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    move-result-object v3

    if-eqz v3, :cond_33

    .line 112
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getTrackList()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_33

    .line 113
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    if-lez v3, :cond_33

    .line 114
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 115
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_20

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 116
    invoke-virtual {v4}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->getTrackName()Ljava/lang/String;

    move-result-object v5

    .line 117
    invoke-virtual {v4}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->getNumber()I

    move-result v6

    .line 118
    invoke-virtual {v4}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->getUuid()Ljava/lang/String;

    move-result-object v4

    .line 119
    new-instance v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    invoke-direct {v7, v2, v4, v6, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 120
    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 121
    :cond_20
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$600(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    move-result-object v1

    invoke-interface {v1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;->callback(Ljava/util/List;)V

    .line 122
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$602(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    goto/16 :goto_d

    .line 123
    :pswitch_8
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 124
    invoke-virtual {v2, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    const-wide/16 v5, 0x0

    if-eqz v4, :cond_27

    .line 125
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    if-eqz v3, :cond_33

    .line 126
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlayList()Ljava/util/List;

    move-result-object v1

    .line 127
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->self()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v4

    if-eqz v1, :cond_33

    .line 128
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v7

    if-lez v7, :cond_33

    .line 129
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 130
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_8
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_26

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/hiby/music/smartlink/source/BriefListInfo;

    if-nez v11, :cond_21

    .line 131
    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v9

    .line 132
    :cond_21
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v15

    sub-int/2addr v15, v13

    if-ne v11, v15, :cond_22

    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v10

    .line 133
    :cond_22
    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v15

    cmp-long v17, v15, v5

    if-nez v17, :cond_23

    const/4 v15, 0x1

    goto :goto_9

    :cond_23
    const/4 v15, 0x0

    .line 134
    :goto_9
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v2, v6}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->createPlaylistName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v15, :cond_24

    .line 135
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\\"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 136
    :cond_24
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    invoke-direct {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>()V

    .line 137
    const-string v13, "meta_name"

    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v13, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 138
    const-string v13, "meta_parent"

    invoke-virtual {v6, v13, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 139
    const-string v13, "meta_path"

    invoke-virtual {v6, v13, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 140
    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    const-string v13, "meta_data"

    invoke-virtual {v6, v13, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    if-eqz v15, :cond_25

    const/4 v5, 0x2

    goto :goto_a

    :cond_25
    const/4 v5, 0x1

    .line 141
    :goto_a
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 142
    const-string v13, "meta_is_directory"

    invoke-virtual {v6, v13, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v5, 0x0

    .line 143
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const-string v5, "meta_size"

    invoke-virtual {v6, v5, v13}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 144
    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v13, "meta_index"

    invoke-virtual {v6, v13, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 145
    const-string v5, "meta_id"

    invoke-virtual {v12}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getUuid()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v5, v12}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 146
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v11, v11, 0x1

    const-wide/16 v5, 0x0

    const/4 v13, 0x1

    const/4 v14, 0x0

    goto/16 :goto_8

    :cond_26
    const/4 v5, 0x0

    .line 147
    invoke-virtual {v3, v5, v5, v9, v10}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->setSize(ZIII)V

    .line 148
    invoke-virtual {v3, v9, v10, v7}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->addItems(IILjava/util/List;)V

    .line 149
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    goto/16 :goto_d

    .line 150
    :cond_27
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2c

    .line 151
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v3, :cond_33

    .line 152
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlayList()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_33

    .line 153
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-lez v4, :cond_33

    .line 154
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 155
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/hiby/music/smartlink/source/BriefListInfo;

    if-nez v8, :cond_28

    .line 156
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v6

    .line 157
    :cond_28
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x1

    sub-int/2addr v10, v11

    if-ne v8, v10, :cond_29

    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v7

    .line 158
    :cond_29
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v2, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->createPlaylistName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 159
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v10

    .line 160
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v11

    const-wide/16 v13, 0x0

    cmp-long v15, v11, v13

    if-lez v15, :cond_2a

    .line 161
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v11

    long-to-int v9, v11

    invoke-virtual {v10, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setRealSize(I)V

    .line 162
    :cond_2a
    invoke-interface {v4, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_b

    :cond_2b
    const/4 v8, 0x0

    .line 163
    invoke-virtual {v3, v8, v8, v6, v7}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setSize(ZIII)V

    .line 164
    invoke-virtual {v3, v6, v7, v4}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addItems(IILjava/util/List;)V

    .line 165
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    goto/16 :goto_d

    .line 166
    :cond_2c
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v3, :cond_33

    .line 167
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlayList()Ljava/util/List;

    move-result-object v1

    if-eqz v1, :cond_33

    .line 168
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-lez v4, :cond_33

    .line 169
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 170
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_30

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/hiby/music/smartlink/source/BriefListInfo;

    if-nez v8, :cond_2d

    .line 171
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v6

    .line 172
    :cond_2d
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x1

    sub-int/2addr v10, v11

    if-ne v8, v10, :cond_2e

    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getIndex()I

    move-result v7

    .line 173
    :cond_2e
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v2, v11}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->createPlaylistName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 174
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v10

    .line 175
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v11

    const-wide/16 v13, 0x0

    cmp-long v15, v11, v13

    if-lez v15, :cond_2f

    .line 176
    invoke-virtual {v9}, Lcom/hiby/music/smartlink/source/BriefListInfo;->getData()J

    move-result-wide v11

    long-to-int v9, v11

    invoke-virtual {v10, v9}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setRealSize(I)V

    .line 177
    :cond_2f
    invoke-interface {v4, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_c

    :cond_30
    const/4 v8, 0x0

    .line 178
    invoke-virtual {v3, v8, v8, v6, v7}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setSize(ZIII)V

    .line 179
    invoke-virtual {v3, v6, v7, v4}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addItems(IILjava/util/List;)V

    .line 180
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    goto :goto_d

    .line 181
    :pswitch_9
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistName()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_33

    .line 182
    invoke-virtual {v2, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_31

    .line 183
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    if-eqz v3, :cond_33

    .line 184
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistSize()I

    move-result v1

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v1, v5, v5}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->setSize(ZIII)V

    .line 185
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    goto :goto_d

    .line 186
    :cond_31
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_32

    .line 187
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v3, :cond_33

    .line 188
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistSize()I

    move-result v1

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v1, v5, v5}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setSize(ZIII)V

    .line 189
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    goto :goto_d

    .line 190
    :cond_32
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    if-eqz v3, :cond_33

    .line 191
    invoke-virtual/range {p1 .. p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->getPlaylistSize()I

    move-result v1

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v1, v5, v5}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setSize(ZIII)V

    .line 192
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    invoke-static {v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->access$500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    :cond_33
    :goto_d
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
