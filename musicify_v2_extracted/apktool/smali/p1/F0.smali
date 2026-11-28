.class public final Lp1/F0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lp1/P0;

.field public final b:Lcom/apple/android/music/collection/mediaapi/fragment/A0;

.field public final c:Ljava/lang/Object;

.field public final d:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/O0<",
            "LE1/w;",
            ">;>;"
        }
    .end annotation
.end field

.field public e:Z


# direct methods
.method public constructor <init>(Lp1/P0;Lcom/apple/android/music/collection/mediaapi/fragment/A0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/F0;->a:Lp1/P0;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/F0;->b:Lcom/apple/android/music/collection/mediaapi/fragment/A0;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lp1/F0;->c:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance p1, LB0/c;

    .line 16
    .line 17
    const/16 p2, 0x10

    .line 18
    .line 19
    new-array p2, p2, [Lo1/O0;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-direct {p1, v0, p2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lp1/F0;->d:LB0/c;

    .line 26
    .line 27
    return-void
.end method
