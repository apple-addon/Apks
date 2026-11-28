.class public final Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\t0\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u0013\u001a\u0004\u0008 \u0010\u0015\"\u0004\u0008!\u0010\u0017R$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u0013\u001a\u0004\u0008#\u0010\u0015\"\u0004\u0008$\u0010\u0017\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "",
        "event",
        "postEvent",
        "(I)V",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "eventsLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getEventsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "sortSelection",
        "Ljava/lang/Integer;",
        "getSortSelection",
        "()Ljava/lang/Integer;",
        "setSortSelection",
        "(Ljava/lang/Integer;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "container",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getContainer",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setContainer",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "sortOrdering",
        "getSortOrdering",
        "setSortOrdering",
        "sortDescriptor",
        "getSortDescriptor",
        "setSortDescriptor",
        "Companion",
        "a",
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

.field public static final CLOSE_DIALOG:I = 0x0

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel$a;

.field private static final TAG:Ljava/lang/String; = "PlaylistSortViewModel"


# instance fields
.field private container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private sortDescriptor:Ljava/lang/Integer;

.field private sortOrdering:Ljava/lang/Integer;

.field private sortSelection:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortOrdering:Ljava/lang/Integer;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortDescriptor:Ljava/lang/Integer;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEventsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSortDescriptor()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortDescriptor:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSortOrdering()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortOrdering:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSortSelection()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortSelection:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "mediaentity_container"

    .line 5
    .line 6
    const-class v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 7
    .line 8
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p1, v0

    .line 16
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object p1, v0

    .line 26
    :goto_1
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 32
    .line 33
    :cond_2
    if-eqz v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortDescriptor()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortDescriptor:Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getSortOrder()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortOrdering:Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getAvailableSortDescriptors()[I

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    array-length p1, p0

    .line 62
    const/4 v1, 0x0

    .line 63
    :goto_2
    if-ge v1, p1, :cond_3

    .line 64
    .line 65
    aget v2, p0, v1

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    return-void
.end method

.method public final postEvent(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setContainer(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setSortDescriptor(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortDescriptor:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setSortOrdering(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortOrdering:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setSortSelection(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->sortSelection:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
