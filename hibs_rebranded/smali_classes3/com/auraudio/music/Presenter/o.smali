.class public final synthetic Lcom/auraudio/music/Presenter/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/o;->a:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/o;->a:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->g(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;)V

    return-void
.end method
