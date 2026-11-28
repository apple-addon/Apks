.class public Lcom/auraudio/music/helpers/PluginHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static mContext:Landroid/content/Context;

.field static mInstance:Lcom/auraudio/music/helpers/PluginHelper;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/PluginHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/PluginHelper;->mInstance:Lcom/auraudio/music/helpers/PluginHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/PluginHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/PluginHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/PluginHelper;->mInstance:Lcom/auraudio/music/helpers/PluginHelper;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sput-object p0, Lcom/auraudio/music/helpers/PluginHelper;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    :cond_0
    sget-object p0, Lcom/auraudio/music/helpers/PluginHelper;->mInstance:Lcom/auraudio/music/helpers/PluginHelper;

    .line 19
    .line 20
    return-object p0
.end method


# virtual methods
.method public getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public savePluginMenuListForPluginList(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/s;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LH4/s;

    .line 21
    .line 22
    invoke-virtual {v1}, LH4/s;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "plugin_add"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->savePluginMenuList(Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
