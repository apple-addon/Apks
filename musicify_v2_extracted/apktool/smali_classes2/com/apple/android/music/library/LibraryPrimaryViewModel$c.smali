.class public final Lcom/apple/android/music/library/LibraryPrimaryViewModel$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPrimaryViewModel;->checkForEmptyLibraryObs()Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/f<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$c;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Boolean;

    .line 6
    .line 7
    check-cast p4, Ljava/lang/Boolean;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$c;->a:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    const/4 p4, 0x1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    move v0, p4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, p3

    .line 24
    :goto_0
    invoke-static {p0, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->D(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Z)V

    .line 25
    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    move p2, p4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move p2, p3

    .line 38
    :goto_1
    invoke-static {p0, p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->C(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Z)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->F(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->isDownloadedMusicMode()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->z(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->B(Lcom/apple/android/music/library/LibraryPrimaryViewModel;)Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-virtual {p0, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    :cond_3
    move p3, p4

    .line 77
    :cond_4
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method
