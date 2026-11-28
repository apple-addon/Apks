.class Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->initDeviceTool()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/Address;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->convertToHiByLinkDevice(ILjava/util/List;)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->mView:Lt5/z$a;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lt5/z$a;->Z0(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
