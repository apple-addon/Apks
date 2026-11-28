.class public final synthetic Lcom/auraudio/music/dingfang/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/h;->a:Landroid/widget/EditText;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/h;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/dingfang/h;->c:Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/dingfang/h;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/h;->a:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/h;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/dingfang/h;->c:Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    iget-object v3, p0, Lcom/auraudio/music/dingfang/h;->d:LP6/A;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->f(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/view/View;)V

    return-void
.end method
