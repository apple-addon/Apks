.class public final Lcom/apple/android/music/ui/modal/d1;
.super Lcom/apple/android/music/ui/modal/O0;
.source "MusicApp"


# instance fields
.field public final f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lcom/apple/android/music/ui/modal/b1;Ljava/util/ArrayList;)V
    .locals 6

    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    const/4 v2, 0x0

    const/4 v5, 0x2

    move-object v0, p0

    move-object v4, p1

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V

    .line 3
    iput-object p2, v0, Lcom/apple/android/music/ui/modal/d1;->f:Ljava/util/ArrayList;

    return-void
.end method
