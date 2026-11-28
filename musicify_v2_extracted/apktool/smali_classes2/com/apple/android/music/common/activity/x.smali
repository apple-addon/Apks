.class public final Lcom/apple/android/music/common/activity/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "LP9/d;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/x;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LP9/d;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 9
    .line 10
    iget-object p1, p1, LP9/d;->b:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/activity/x;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    check-cast p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    check-cast p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method
