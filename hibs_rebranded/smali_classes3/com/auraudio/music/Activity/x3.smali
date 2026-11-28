.class public final synthetic Lcom/auraudio/music/Activity/x3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/x3;->a:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/x3;->a:Lcom/auraudio/music/Activity/StreamArtistInfoActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/StreamArtistInfoActivity;->u3(Lcom/auraudio/music/Activity/StreamArtistInfoActivity;Landroid/view/View;)V

    return-void
.end method
