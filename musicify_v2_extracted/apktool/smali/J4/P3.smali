.class public final synthetic LJ4/P3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:Lz3/w;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lz3/w;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/P3;->a:Lz3/w;

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/P3;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object p3, p0, LJ4/P3;->a:Lz3/w;

    .line 2
    .line 3
    invoke-static {p3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/4 v3, 0x0

    .line 8
    iget-wide v4, p0, LJ4/P3;->b:J

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    move-object v1, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, LJ4/G2;->x(LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
