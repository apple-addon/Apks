.class public final synthetic LJ4/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LJ4/e1;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/V0;->a:LJ4/e1;

    .line 5
    .line 6
    iput p2, p0, LJ4/V0;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, LJ4/V0;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LJ4/V0;->a:LJ4/e1;

    .line 2
    .line 3
    iget-object v2, v0, LJ4/e1;->c:LJ4/z1;

    .line 4
    .line 5
    iget v4, p0, LJ4/V0;->b:I

    .line 6
    .line 7
    iget-wide v5, p0, LJ4/V0;->c:J

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    move v3, p2

    .line 11
    invoke-interface/range {v1 .. v6}, LJ4/r;->H0(LJ4/q;IIJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
