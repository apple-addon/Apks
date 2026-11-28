.class public final Lz0/r1$a;
.super LM0/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz0/r1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public c:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM0/y;-><init>(J)V

    .line 2
    .line 3
    .line 4
    iput-wide p3, p0, Lz0/r1$a;->c:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LM0/y;)V
    .locals 2

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/r1$a;

    .line 7
    .line 8
    iget-wide v0, p1, Lz0/r1$a;->c:J

    .line 9
    .line 10
    iput-wide v0, p0, Lz0/r1$a;->c:J

    .line 11
    .line 12
    return-void
.end method

.method public final b()LM0/y;
    .locals 2

    .line 1
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LM0/g;->g()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Lz0/r1$a;->c(J)LM0/y;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final c(J)LM0/y;
    .locals 3

    .line 1
    new-instance v0, Lz0/r1$a;

    .line 2
    .line 3
    iget-wide v1, p0, Lz0/r1$a;->c:J

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, v1, v2}, Lz0/r1$a;-><init>(JJ)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
