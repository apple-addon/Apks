.class public final Lcom/apple/android/music/room/h;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/LinkedHashSet;

.field public final b:Lc8/b;

.field public final c:Lcom/apple/android/music/room/h$a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/room/h;->a:Ljava/util/LinkedHashSet;

    .line 10
    .line 11
    new-instance v0, Lc8/c;

    .line 12
    .line 13
    invoke-direct {v0}, Lc8/c;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lc8/b;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lc8/b;-><init>(Lc8/c;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/apple/android/music/room/h;->b:Lc8/b;

    .line 22
    .line 23
    new-instance v0, Lcom/apple/android/music/room/h$a;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/h$a;-><init>(Lcom/apple/android/music/room/h;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/room/h;->c:Lcom/apple/android/music/room/h$a;

    .line 29
    .line 30
    return-void
.end method

.method public static a(Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V
    .locals 8

    .line 1
    const-string v0, "element"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v4, "shelf"

    .line 10
    .line 11
    const/16 v7, 0x70

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    move v3, p1

    .line 15
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 16
    .line 17
    .line 18
    return-void
.end method
