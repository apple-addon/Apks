.class public final synthetic Lcom/auraudio/music/Presenter/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/O;->a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/O;->a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->B(Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;Landroid/content/DialogInterface;)V

    return-void
.end method
