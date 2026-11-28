.class public final synthetic Lcom/auraudio/music/Activity/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

.field public final synthetic b:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity$c;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/Q;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

    iput-object p2, p0, Lcom/auraudio/music/Activity/Q;->b:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Q;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

    iget-object v1, p0, Lcom/auraudio/music/Activity/Q;->b:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity$c;->c(Lcom/auraudio/music/Activity/ArtistInfoActivity$c;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;Landroid/view/View;)V

    return-void
.end method
