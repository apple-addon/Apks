.class public final synthetic Lcom/auraudio/music/Activity/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/MyEgualizerBar3$b;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/i1;->a:Lcom/auraudio/music/Activity/EqActivity;

    return-void
.end method


# virtual methods
.method public final onChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/i1;->a:Lcom/auraudio/music/Activity/EqActivity;

    invoke-static {v0}, Lcom/auraudio/music/Activity/EqActivity;->V3(Lcom/auraudio/music/Activity/EqActivity;)V

    return-void
.end method
