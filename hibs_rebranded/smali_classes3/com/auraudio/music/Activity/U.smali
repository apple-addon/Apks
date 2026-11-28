.class public final synthetic Lcom/auraudio/music/Activity/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;

.field public final synthetic b:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/U;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/U;->b:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/U;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/U;->b:Ljava/lang/Runnable;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->z3(Lcom/auraudio/music/Activity/AudioPlayActivity;Ljava/lang/Runnable;Landroid/view/View;)V

    return-void
.end method
