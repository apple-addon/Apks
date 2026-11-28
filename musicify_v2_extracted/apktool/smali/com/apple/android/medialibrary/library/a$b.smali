.class public final Lcom/apple/android/medialibrary/library/a$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/library/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/medialibrary/library/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 3
    .line 4
    iput-object p1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    throw p1
.end method

.method public final declared-synchronized b(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    iput-object p1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method
