.class public final synthetic LJ3/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LJ3/w;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;)V
    .locals 0

    .line 2
    const/4 p1, 0x0

    iput p1, p0, LJ3/w;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lz3/r$a;LZ3/M;)V
    .locals 1

    .line 1
    new-instance v0, Lz3/r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, LZ3/M;->f(Lz3/r;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget p0, p0, LJ3/w;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->c(Ljava/lang/Boolean;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 13
    .line 14
    sget-boolean p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 18
    .line 19
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorUndecided:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p0, p1

    .line 27
    :goto_0
    invoke-static {p0}, Lja/Y;->q(Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 31
    .line 32
    if-eq p1, p0, :cond_1

    .line 33
    .line 34
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 35
    .line 36
    if-ne p1, p0, :cond_2

    .line 37
    .line 38
    :cond_1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    sget-object v0, Lja/L0;->l:LO2/e$a;

    .line 45
    .line 46
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
