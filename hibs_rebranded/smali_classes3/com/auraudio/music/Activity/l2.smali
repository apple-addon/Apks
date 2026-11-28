.class public final synthetic Lcom/auraudio/music/Activity/l2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Main3Activity;

.field public final synthetic b:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Main3Activity;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/l2;->a:Lcom/auraudio/music/Activity/Main3Activity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/l2;->b:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/l2;->a:Lcom/auraudio/music/Activity/Main3Activity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/l2;->b:Landroid/content/Intent;

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Main3Activity;->u3(Lcom/auraudio/music/Activity/Main3Activity;Landroid/content/Intent;)V

    return-void
.end method
