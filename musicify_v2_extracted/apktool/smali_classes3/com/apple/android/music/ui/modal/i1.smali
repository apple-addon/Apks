.class public final Lcom/apple/android/music/ui/modal/i1;
.super Lcom/apple/android/music/ui/modal/O0;
.source "MusicApp"


# instance fields
.field public final f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 6

    .line 1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    const-string v0, "text"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    move-object v0, p0

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;Z)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/android/music/ui/modal/i1;->f:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method
