.class public final Lcom/apple/android/music/utils/U0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(J)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, LHj/a;->d:I

    .line 5
    .line 6
    sget-object v0, LHj/c;->HOURS:LHj/c;

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, LHj/a;->t(JLHj/c;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {p1, p2}, LHj/a;->o(J)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {p1, p2}, LHj/a;->q(J)I

    .line 17
    .line 18
    .line 19
    invoke-static {p1, p2}, LHj/a;->p(J)I

    .line 20
    .line 21
    .line 22
    const-wide/16 p1, 0x0

    .line 23
    .line 24
    cmp-long p1, v0, p1

    .line 25
    .line 26
    if-lez p1, :cond_0

    .line 27
    .line 28
    const-string p1, "%01d%s%02d%s%02d"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 p1, 0x9

    .line 32
    .line 33
    if-le v2, p1, :cond_1

    .line 34
    .line 35
    const-string p1, "%02d%s%02d"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const-string p1, "%01d%s%02d"

    .line 39
    .line 40
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/utils/U0;->a:Ljava/lang/String;

    .line 41
    .line 42
    return-void
.end method
