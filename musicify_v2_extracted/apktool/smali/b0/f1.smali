.class public final Lb0/f1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lz0/t0;

.field public final b:Lb0/b1;

.field public final c:Lb0/c1;

.field public final d:LO0/i;

.field public final e:LPj/c;


# direct methods
.method public constructor <init>(Lz0/t0;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/f1;->a:Lz0/t0;

    .line 5
    .line 6
    new-instance p1, Lb0/b1;

    .line 7
    .line 8
    new-instance v0, Lb0/e1;

    .line 9
    .line 10
    const-string v5, "scheduleHide()V"

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    const-class v3, Lb0/f1;

    .line 15
    .line 16
    const-string v4, "scheduleHide"

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, v0}, Lb0/b1;-><init>(Lb0/e1;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, v2, Lb0/f1;->b:Lb0/b1;

    .line 26
    .line 27
    new-instance p0, Lb0/c1;

    .line 28
    .line 29
    invoke-direct {p0, v2}, Lb0/c1;-><init>(Lb0/f1;)V

    .line 30
    .line 31
    .line 32
    iput-object p0, v2, Lb0/f1;->c:Lb0/c1;

    .line 33
    .line 34
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    new-instance p1, LE8/a;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-direct {p1, v2, v0}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, p1}, LT0/e;->a(LO0/i;Loi/l;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iput-object p0, v2, Lb0/f1;->d:LO0/i;

    .line 47
    .line 48
    const/4 p0, 0x6

    .line 49
    const p1, 0x7fffffff

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-static {p1, p0, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iput-object p0, v2, Lb0/f1;->e:LPj/c;

    .line 58
    .line 59
    return-void
.end method
