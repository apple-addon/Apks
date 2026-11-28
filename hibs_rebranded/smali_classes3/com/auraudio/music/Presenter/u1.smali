.class public final synthetic Lcom/auraudio/music/Presenter/u1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/r1$c;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/DownloadedPresenter$5;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/u1;->a:Lcom/auraudio/music/Presenter/DownloadedPresenter$5;

    return-void
.end method


# virtual methods
.method public final onSelected(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/u1;->a:Lcom/auraudio/music/Presenter/DownloadedPresenter$5;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter$5;->b(Lcom/auraudio/music/Presenter/DownloadedPresenter$5;Ljava/lang/String;)V

    return-void
.end method
