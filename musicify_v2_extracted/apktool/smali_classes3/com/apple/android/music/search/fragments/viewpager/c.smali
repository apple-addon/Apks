.class public final Lcom/apple/android/music/search/fragments/viewpager/c;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/c;->b:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, LSh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 2
    .line 3
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    const-string v0, "t"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/c;->b:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 11
    .line 12
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 13
    .line 14
    const/16 v0, 0x16

    .line 15
    .line 16
    if-eq p1, v0, :cond_5

    .line 17
    .line 18
    const/16 v0, 0x32

    .line 19
    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    const/16 v0, 0x1e

    .line 23
    .line 24
    if-eq p1, v0, :cond_5

    .line 25
    .line 26
    const/16 v0, 0x1f

    .line 27
    .line 28
    if-eq p1, v0, :cond_5

    .line 29
    .line 30
    packed-switch p1, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y1()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 v0, 0x0

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    move-object v1, p1

    .line 45
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move v1, v0

    .line 53
    :goto_0
    if-eqz p1, :cond_2

    .line 54
    .line 55
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move p1, v0

    .line 63
    :goto_1
    if-nez v1, :cond_4

    .line 64
    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_4
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->L1()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_5
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 79
    .line 80
    if-eqz p1, :cond_6

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 83
    .line 84
    .line 85
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y1()V

    .line 86
    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    invoke-static {p1}, Lja/Y;->x(Z)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->L1()V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x3c
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 7
    .line 8
    return-void
.end method
