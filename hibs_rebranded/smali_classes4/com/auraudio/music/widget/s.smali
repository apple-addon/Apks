.class public final synthetic Lcom/auraudio/music/widget/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/t;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/widget/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/s;->a:Lcom/auraudio/music/widget/t;

    return-void
.end method


# virtual methods
.method public final callback(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/s;->a:Lcom/auraudio/music/widget/t;

    invoke-static {v0, p1}, Lcom/auraudio/music/widget/t;->b(Lcom/auraudio/music/widget/t;Ljava/util/List;)V

    return-void
.end method
