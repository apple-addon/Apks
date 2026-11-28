.class public abstract Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        "W:",
        "Ljava/lang/Object;",
        "X:",
        "Ljava/lang/Object;",
        "Y:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/airbnb/epoxy/r;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\'\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u0002*\u0004\u0008\u0002\u0010\u0003*\u0004\u0008\u0003\u0010\u0004*\u0004\u0008\u0004\u0010\u0005*\u0004\u0008\u0005\u0010\u00062\u00020\u0007B\u001f\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ=\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u00022\u0006\u0010\u0010\u001a\u00028\u00032\u0006\u0010\u0011\u001a\u00028\u00042\u0006\u0010\u0012\u001a\u00028\u0005\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0014\u00a2\u0006\u0004\u0008 \u0010\u0017JK\u0010 \u001a\u00020\u00132\u0008\u0010\r\u001a\u0004\u0018\u00018\u00002\u0008\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0008\u0010\u000f\u001a\u0004\u0018\u00018\u00022\u0008\u0010\u0010\u001a\u0004\u0018\u00018\u00032\u0008\u0010\u0011\u001a\u0004\u0018\u00018\u00042\u0008\u0010\u0012\u001a\u0004\u0018\u00018\u0005H$\u00a2\u0006\u0004\u0008 \u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;",
        "T",
        "U",
        "V",
        "W",
        "X",
        "Y",
        "Lcom/airbnb/epoxy/r;",
        "Landroid/os/Handler;",
        "modelBuildingHandler",
        "diffingHandler",
        "<init>",
        "(Landroid/os/Handler;Landroid/os/Handler;)V",
        "data1",
        "data2",
        "data3",
        "data4",
        "data5",
        "data6",
        "",
        "setData",
        "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V",
        "requestModelBuild",
        "()V",
        "",
        "fromPosition",
        "toPosition",
        "moveModel",
        "(II)V",
        "delayMs",
        "requestDelayedModelBuild",
        "(I)V",
        "buildModels",
        "Ljava/lang/Object;",
        "",
        "allowModelBuildRequests",
        "Z",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private allowModelBuildRequests:Z

.field private data1:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private data2:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field

.field private data3:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field private data4:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TW;"
        }
    .end annotation
.end field

.field private data5:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TX;"
        }
    .end annotation
.end field

.field private data6:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TY;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Landroid/os/Handler;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/airbnb/epoxy/r;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Handler;Landroid/os/Handler;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 2
    sget-object p1, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 3
    sget-object p2, Lcom/airbnb/epoxy/r;->defaultDiffingHandler:Landroid/os/Handler;

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public buildModels()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v2, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data1:Ljava/lang/Object;

    iget-object v3, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data2:Ljava/lang/Object;

    iget-object v4, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data3:Ljava/lang/Object;

    iget-object v5, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data4:Ljava/lang/Object;

    iget-object v6, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data5:Ljava/lang/Object;

    iget-object v7, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data6:Ljava/lang/Object;

    move-object v1, p0

    invoke-virtual/range {v1 .. v7}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "You cannot call `buildModels` directly. Call `setData` instead to trigger a model refresh with new data."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public abstract buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TU;TV;TW;TX;TY;)V"
        }
    .end annotation
.end method

.method public moveModel(II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/r;->moveModel(II)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 9
    .line 10
    return-void
.end method

.method public requestDelayedModelBuild(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->requestDelayedModelBuild(I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string p1, "You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data."

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method

.method public requestModelBuild()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v0, "You cannot call `requestModelBuild` directly. Call `setData` instead to trigger a model refresh with new data."

    .line 12
    .line 13
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method

.method public final setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TU;TV;TW;TX;TY;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data1:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data2:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data3:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data4:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data5:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->data6:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->requestModelBuild()V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput-boolean p1, p0, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;->allowModelBuildRequests:Z

    .line 21
    .line 22
    return-void
.end method
