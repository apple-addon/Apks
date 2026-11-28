.class public Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;->onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/webkit/SslErrorHandler;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;Landroid/webkit/SslErrorHandler;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;->c:Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;->a:Landroid/webkit/SslErrorHandler;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;->b:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;->a:Landroid/webkit/SslErrorHandler;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/webkit/SslErrorHandler;->proceed()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity$b$b;->b:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
