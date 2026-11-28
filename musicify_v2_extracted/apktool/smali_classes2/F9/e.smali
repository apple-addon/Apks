.class public final synthetic LF9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;
.implements LC3/w$a;
.implements Lpg/d;
.implements LDh/e;
.implements Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;
.implements LZ3/r;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LF9/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;Lz3/z;)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LF9/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    .line 15
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 24
    .line 25
    .line 26
    :cond_1
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->c(Lpg/v;)Lbh/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public createExtractors()[LZ3/n;
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget p0, p0, LF9/e;->a:I

    packed-switch p0, :pswitch_data_0

    .line 2
    new-instance p0, Lt4/g;

    sget-object v2, Lw4/n$a;->a:Lw4/n$a$a;

    const/16 v3, 0x10

    invoke-direct {p0, v2, v3}, Lt4/g;-><init>(Lw4/n$a;I)V

    new-array v1, v1, [LZ3/n;

    aput-object p0, v1, v0

    return-object v1

    .line 3
    :pswitch_0
    new-instance p0, Le4/b;

    .line 4
    invoke-direct {p0}, Le4/b;-><init>()V

    .line 5
    new-array v1, v1, [LZ3/n;

    aput-object p0, v1, v0

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public createExtractors()[Lcom/google/android/exoplayer2/extractor/Extractor;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/exoplayer2/extractor/ts/TsExtractor;->a()[Lcom/google/android/exoplayer2/extractor/Extractor;

    move-result-object p0

    return-object p0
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
