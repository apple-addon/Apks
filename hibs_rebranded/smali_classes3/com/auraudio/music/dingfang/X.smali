.class public final synthetic Lcom/auraudio/music/dingfang/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lorg/json/JSONObject;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/X;->a:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/X;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/dingfang/X;->c:Lorg/json/JSONObject;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/dingfang/X;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/X;->a:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/X;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/dingfang/X;->c:Lorg/json/JSONObject;

    iget-object v3, p0, Lcom/auraudio/music/dingfang/X;->d:LP6/A;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->d(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V

    return-void
.end method
