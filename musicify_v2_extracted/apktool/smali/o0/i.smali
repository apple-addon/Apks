.class public final Lo0/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c1;


# instance fields
.field public final a:J

.field public final b:Lp0/Z;

.field public final c:J

.field public d:Lo0/m;

.field public final e:LO0/i;


# direct methods
.method public constructor <init>(JLp0/Z;J)V
    .locals 6

    .line 1
    sget-object v0, Lo0/m;->c:Lo0/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, Lo0/i;->a:J

    .line 7
    .line 8
    iput-object p3, p0, Lo0/i;->b:Lp0/Z;

    .line 9
    .line 10
    iput-wide p4, p0, Lo0/i;->c:J

    .line 11
    .line 12
    iput-object v0, p0, Lo0/i;->d:Lo0/m;

    .line 13
    .line 14
    new-instance p4, LF7/c;

    .line 15
    .line 16
    const/16 p5, 0xc

    .line 17
    .line 18
    invoke-direct {p4, p0, p5}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance v2, Lo0/k;

    .line 22
    .line 23
    invoke-direct {v2, p4, p3, p1, p2}, Lo0/k;-><init>(LF7/c;Lp0/Z;J)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lo0/l;

    .line 27
    .line 28
    invoke-direct {v1, p4, p3, p1, p2}, Lo0/l;-><init>(LF7/c;Lp0/Z;J)V

    .line 29
    .line 30
    .line 31
    new-instance v4, Lo0/j;

    .line 32
    .line 33
    invoke-direct {v4, v1, v2}, Lo0/j;-><init>(Lo0/l;Lo0/k;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Li1/M;->a:Li1/o;

    .line 37
    .line 38
    new-instance v0, Li1/L;

    .line 39
    .line 40
    const/4 v5, 0x4

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct/range {v0 .. v5}, Li1/L;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;I)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Li1/t;->a:Li1/t$a;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object p1, Li1/v;->b:Li1/b;

    .line 51
    .line 52
    invoke-static {v0, p1}, LQd/b;->h(LO0/i;Li1/b;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lo0/i;->e:LO0/i;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 0

    .line 1
    iget-object p0, p0, Lo0/i;->b:Lp0/Z;

    .line 2
    .line 3
    invoke-interface {p0}, Lp0/Z;->e()Lp0/A;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method

.method public final f()V
    .locals 0

    .line 1
    return-void
.end method
