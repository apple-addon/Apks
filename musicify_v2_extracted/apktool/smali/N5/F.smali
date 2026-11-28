.class public final LN5/F;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "WrkDbPathHelper"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "tagWithPrefix(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "-wal"

    .line 13
    .line 14
    const-string v1, "-journal"

    .line 15
    .line 16
    const-string v2, "-shm"

    .line 17
    .line 18
    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, LN5/F;->a:[Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method
