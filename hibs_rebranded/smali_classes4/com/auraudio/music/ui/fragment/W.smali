.class public final synthetic Lcom/auraudio/music/ui/fragment/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/W;->a:Lcom/auraudio/music/ui/fragment/Z;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/W;->a:Lcom/auraudio/music/ui/fragment/Z;

    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Z;->E1(Lcom/auraudio/music/ui/fragment/Z;)V

    return-void
.end method
