.class public final LH/b0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LH/M0;

.field public final b:LH/O0;

.field public final c:Lz0/z0;

.field public d:LH/b1;


# direct methods
.method public constructor <init>(LH/M0;LH/O0;)V
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v1, v0}, LH/c;->c(LQj/s;I)LH/b1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LH/b0;->a:LH/M0;

    .line 11
    .line 12
    iput-object p2, p0, LH/b0;->b:LH/O0;

    .line 13
    .line 14
    new-instance p1, Lz0/z0;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LH/b0;->c:Lz0/z0;

    .line 21
    .line 22
    iput-object v0, p0, LH/b0;->d:LH/b1;

    .line 23
    .line 24
    return-void
.end method
