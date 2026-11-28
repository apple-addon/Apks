.class public final LX/M;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LX/U;

.field public final b:Lz0/A0;

.field public final c:Lz0/z0;

.field public d:Z

.field public e:Ljava/lang/Object;

.field public final f:LW/a0;


# direct methods
.method public constructor <init>(IFLX/U;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LX/M;->a:LX/U;

    .line 5
    .line 6
    new-instance p3, Lz0/A0;

    .line 7
    .line 8
    invoke-direct {p3, p1}, Lz0/A0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p3, p0, LX/M;->b:Lz0/A0;

    .line 12
    .line 13
    new-instance p3, Lz0/z0;

    .line 14
    .line 15
    invoke-direct {p3, p2}, Lz0/z0;-><init>(F)V

    .line 16
    .line 17
    .line 18
    iput-object p3, p0, LX/M;->c:Lz0/z0;

    .line 19
    .line 20
    new-instance p2, LW/a0;

    .line 21
    .line 22
    const/16 p3, 0x1e

    .line 23
    .line 24
    const/16 v0, 0x64

    .line 25
    .line 26
    invoke-direct {p2, p1, p3, v0}, LW/a0;-><init>(III)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, LX/M;->f:LW/a0;

    .line 30
    .line 31
    return-void
.end method
