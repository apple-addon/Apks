.class public final synthetic Lcom/auraudio/music/Presenter/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/d;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final callback(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/d;->a:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->w(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method
