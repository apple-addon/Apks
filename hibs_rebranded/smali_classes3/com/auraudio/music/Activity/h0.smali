.class public final synthetic Lcom/auraudio/music/Activity/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/h0;->a:Landroid/widget/ImageView;

    iput-boolean p2, p0, Lcom/auraudio/music/Activity/h0;->b:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/h0;->a:Landroid/widget/ImageView;

    iget-boolean v1, p0, Lcom/auraudio/music/Activity/h0;->b:Z

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->M3(Landroid/widget/ImageView;Z)V

    return-void
.end method
