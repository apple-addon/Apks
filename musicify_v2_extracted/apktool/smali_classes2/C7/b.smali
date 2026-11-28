.class public final LC7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v3, "other-versions"

    .line 2
    .line 3
    const-string v4, "related-videos"

    .line 4
    .line 5
    const-string v0, "appears-on"

    .line 6
    .line 7
    const-string v1, "you-might-also-like"

    .line 8
    .line 9
    const-string v2, "more-by-artist"

    .line 10
    .line 11
    const-string v5, "video-extras"

    .line 12
    .line 13
    const-string v6, "audio-extras"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LC7/b;->a:Ljava/util/List;

    .line 24
    .line 25
    const-string v0, "other-versions"

    .line 26
    .line 27
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sput-object v1, LC7/b;->b:Ljava/util/List;

    .line 32
    .line 33
    const-string v6, "other-versions"

    .line 34
    .line 35
    const-string v7, "related-videos"

    .line 36
    .line 37
    const-string v2, "appears-on"

    .line 38
    .line 39
    const-string v3, "you-might-also-like"

    .line 40
    .line 41
    const-string v4, "more-by-artist"

    .line 42
    .line 43
    const-string v5, "friends-who-listened"

    .line 44
    .line 45
    const-string v8, "video-extras"

    .line 46
    .line 47
    const-string v9, "audio-extras"

    .line 48
    .line 49
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sput-object v1, LC7/b;->c:Ljava/util/List;

    .line 58
    .line 59
    const-string v1, "friends-who-listened"

    .line 60
    .line 61
    const-string v2, "related-videos"

    .line 62
    .line 63
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LC7/b;->d:Ljava/util/List;

    .line 72
    .line 73
    return-void
.end method
