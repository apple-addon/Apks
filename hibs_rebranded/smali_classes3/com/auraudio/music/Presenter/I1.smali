.class public final synthetic Lcom/auraudio/music/Presenter/I1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/I1;->a:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    return-void
.end method


# virtual methods
.method public final callback(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/I1;->a:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;->b(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter2;Ljava/util/List;)V

    return-void
.end method
