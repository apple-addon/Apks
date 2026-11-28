.class public final synthetic Lcom/auraudio/music/Activity/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/BaseActivity;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/D0;->a:Lcom/auraudio/music/Activity/BaseActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/D0;->b:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/auraudio/music/Activity/D0;->c:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/D0;->a:Lcom/auraudio/music/Activity/BaseActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/D0;->b:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/auraudio/music/Activity/D0;->c:Z

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->F2(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;Z)V

    return-void
.end method
