.class public final synthetic Lcom/auraudio/music/Presenter/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/a;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/a;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->y(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Landroid/content/DialogInterface;)V

    return-void
.end method
