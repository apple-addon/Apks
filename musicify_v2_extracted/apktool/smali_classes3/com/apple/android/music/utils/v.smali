.class public final Lcom/apple/android/music/utils/v;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.AuditLibraryTool"
    f = "AuditLibraryTool.kt"
    l = {
        0xeb
    }
    m = "queryDownloadedItemsFromPlaylist"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/utils/s;

.field public c:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/s;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/v;->b:Lcom/apple/android/music/utils/s;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/v;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/utils/v;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/utils/v;->c:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/utils/v;->b:Lcom/apple/android/music/utils/s;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    invoke-static {p1, v0, v1, p0}, Lcom/apple/android/music/utils/s;->b(Lcom/apple/android/music/utils/s;JLgi/c;)Ljava/io/Serializable;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
