.class public final synthetic Lcom/auraudio/music/Presenter/d3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/K0$e;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/d3;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    return-void
.end method


# virtual methods
.method public final onSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/d3;->a:Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;

    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PrivateCloudFragmentPresenter;->updateData()V

    return-void
.end method
