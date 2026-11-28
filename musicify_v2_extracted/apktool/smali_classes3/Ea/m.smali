.class public final synthetic LEa/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LG6/k;
.implements LDh/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LEa/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEa/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LEa/m;->a:I

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Throwable;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-string v0, "it"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "removeDownloadableArtist query operation resulted in ERROR "

    .line 14
    .line 15
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, LG8/x;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    sget-object p1, LEa/b;->a:LEa/b;

    .line 24
    .line 25
    sget-object v0, LEa/b;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, LEa/b$b;

    .line 33
    .line 34
    invoke-static {v0, p0}, LEa/b;->k(Ljava/lang/String;LEa/b$b;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->e(Lcom/apple/android/music/library/LibraryBaseViewModel;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI6/p;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 9
    .line 10
    const/16 v0, 0x64

    .line 11
    .line 12
    if-le p0, v0, :cond_1

    .line 13
    .line 14
    new-instance p0, Lcom/apple/android/medialibrary/utils/PeriodicDeorphaningException;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/utils/PeriodicDeorphaningException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LEa/m;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/m4;->B:Lz3/y;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p0, p0, LEa/m;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LI3/s0;

    .line 21
    .line 22
    iget-boolean v0, p0, LI3/s0;->g:Z

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lz3/F$c;->onLoadingChanged(Z)V

    .line 25
    .line 26
    .line 27
    iget-boolean p0, p0, LI3/s0;->g:Z

    .line 28
    .line 29
    invoke-interface {p1, p0}, Lz3/F$c;->onIsLoadingChanged(Z)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
