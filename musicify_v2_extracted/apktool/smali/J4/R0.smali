.class public final synthetic LJ4/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LJ4/e1;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/R0;->a:LJ4/e1;

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/R0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/R0;->a:LJ4/e1;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 4
    .line 5
    iget-wide v1, p0, LJ4/R0;->b:J

    .line 6
    .line 7
    invoke-interface {p1, v0, p2, v1, v2}, LJ4/r;->t2(LJ4/q;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
