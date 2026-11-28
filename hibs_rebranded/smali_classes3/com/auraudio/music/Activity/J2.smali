.class public final synthetic Lcom/auraudio/music/Activity/J2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/J2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iput-boolean p2, p0, Lcom/auraudio/music/Activity/J2;->b:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/J2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iget-boolean v1, p0, Lcom/auraudio/music/Activity/J2;->b:Z

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->V3(Lcom/auraudio/music/Activity/PEQActivity;Z)V

    return-void
.end method
