.class public final Lcom/apple/android/music/utils/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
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
.field public final synthetic a:Lcom/apple/android/music/utils/s;

.field public final synthetic b:Lcom/apple/android/music/utils/s$a;

.field public final synthetic c:J

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/s;Lcom/apple/android/music/utils/s$a;JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/t;->a:Lcom/apple/android/music/utils/s;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/t;->b:Lcom/apple/android/music/utils/s$a;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/t;->c:J

    .line 9
    .line 10
    iput-boolean p5, p0, Lcom/apple/android/music/utils/t;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/utils/t;->a:Lcom/apple/android/music/utils/s;

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/apple/android/music/utils/t;->d:Z

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/utils/t;->b:Lcom/apple/android/music/utils/s$a;

    .line 19
    .line 20
    iget-wide v2, p0, Lcom/apple/android/music/utils/t;->c:J

    .line 21
    .line 22
    invoke-virtual {v1, v0, v2, v3, p1}, Lcom/apple/android/music/utils/s;->e(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 23
    .line 24
    .line 25
    iget-object p0, v1, Lcom/apple/android/music/utils/s;->a:LHh/i;

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 34
    .line 35
    if-ne p1, p0, :cond_1

    .line 36
    .line 37
    iget-object p0, v1, Lcom/apple/android/music/utils/s;->a:LHh/i;

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method
