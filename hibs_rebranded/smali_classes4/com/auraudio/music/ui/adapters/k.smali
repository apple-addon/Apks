.class public final synthetic Lcom/auraudio/music/ui/adapters/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/k;->a:Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/k;->a:Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;

    check-cast p1, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;

    invoke-static {v0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;->b(Lcom/auraudio/music/ui/adapters/CoverListAdapter$3;Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverBean;)V

    return-void
.end method
