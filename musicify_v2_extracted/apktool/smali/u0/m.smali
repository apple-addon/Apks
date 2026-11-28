.class public final Lu0/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LNj/G;

.field public final b:Lz0/t0;

.field public final c:Lz0/M;

.field public final d:Lz0/C0;

.field public final e:Lz0/z0;

.field public final f:Lz0/z0;

.field public final g:Lz0/z0;

.field public final h:Lz0/z0;

.field public final i:LK/Q0;


# direct methods
.method public constructor <init>(LNj/G;Lz0/t0;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu0/m;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lu0/m;->b:Lz0/t0;

    .line 7
    .line 8
    new-instance p1, LG5/d;

    .line 9
    .line 10
    const/16 p2, 0xb

    .line 11
    .line 12
    invoke-direct {p1, p0, p2}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lu0/m;->c:Lz0/M;

    .line 20
    .line 21
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lu0/m;->d:Lz0/C0;

    .line 28
    .line 29
    new-instance p1, Lz0/z0;

    .line 30
    .line 31
    const/4 p2, 0x0

    .line 32
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lu0/m;->e:Lz0/z0;

    .line 36
    .line 37
    new-instance p1, Lz0/z0;

    .line 38
    .line 39
    invoke-direct {p1, p2}, Lz0/z0;-><init>(F)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lu0/m;->f:Lz0/z0;

    .line 43
    .line 44
    new-instance p1, Lz0/z0;

    .line 45
    .line 46
    invoke-direct {p1, p4}, Lz0/z0;-><init>(F)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lu0/m;->g:Lz0/z0;

    .line 50
    .line 51
    new-instance p1, Lz0/z0;

    .line 52
    .line 53
    invoke-direct {p1, p3}, Lz0/z0;-><init>(F)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lu0/m;->h:Lz0/z0;

    .line 57
    .line 58
    new-instance p1, LK/Q0;

    .line 59
    .line 60
    invoke-direct {p1}, LK/Q0;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lu0/m;->i:LK/Q0;

    .line 64
    .line 65
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 0

    .line 1
    iget-object p0, p0, Lu0/m;->c:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lu0/m;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
