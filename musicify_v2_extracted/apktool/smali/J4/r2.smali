.class public final synthetic LJ4/r2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/r2;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/r2;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)LZf/q;
    .locals 4

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, LJ4/q2$f;

    .line 4
    .line 5
    iget v1, p0, LJ4/r2;->a:I

    .line 6
    .line 7
    iget-wide v2, p0, LJ4/r2;->b:J

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, LJ4/q2$f;-><init>(Ljava/util/List;IJ)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
