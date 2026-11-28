.class public final Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$c;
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$c;->a:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel$c;->a:Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getIntentObservable()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
