.class public final synthetic LJ4/M2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LJ4/a3;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/M2;->a:LJ4/a3;

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/M2;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(LJ4/q2$e;)V
    .locals 2

    .line 1
    iget-object p1, p0, LJ4/M2;->a:LJ4/a3;

    .line 2
    .line 3
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 4
    .line 5
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/M2;->b:J

    .line 8
    .line 9
    long-to-int p0, v0

    .line 10
    invoke-virtual {p1, p0}, LJ4/n4;->seekToDefaultPosition(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
