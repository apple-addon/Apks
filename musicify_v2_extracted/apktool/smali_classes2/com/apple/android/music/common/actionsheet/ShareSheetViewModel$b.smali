.class public final Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->subscribeToSharePlatformIntent()LAh/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$b;->a:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$b;->a:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getIntentObservable()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
