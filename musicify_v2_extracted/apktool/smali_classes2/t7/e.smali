.class public final Lt7/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LSa/o;

.field public final b:LSa/p;

.field public final c:Lz0/M;

.field public final d:Lz0/M;

.field public final e:Lz0/M;

.field public final f:Lt7/a;


# direct methods
.method public constructor <init>(LU/L;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSa/o;

    .line 5
    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lt7/e;->a:LSa/o;

    .line 12
    .line 13
    new-instance v0, LSa/p;

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    invoke-direct {v0, p0, v1}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lt7/e;->b:LSa/p;

    .line 21
    .line 22
    new-instance v0, LSb/K4;

    .line 23
    .line 24
    invoke-direct {v0, p2, p0}, LSb/K4;-><init>(ZLt7/e;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lt7/e;->c:Lz0/M;

    .line 32
    .line 33
    new-instance v0, LSa/r;

    .line 34
    .line 35
    const/16 v1, 0x9

    .line 36
    .line 37
    invoke-direct {v0, p1, v1}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lt7/e;->d:Lz0/M;

    .line 45
    .line 46
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/o1;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-direct {v0, p1, v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/o1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lt7/e;->e:Lz0/M;

    .line 57
    .line 58
    if-eqz p2, :cond_0

    .line 59
    .line 60
    sget-object p1, Lt7/a;->Uber:Lt7/a;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    sget-object p1, Lt7/a;->Standard:Lt7/a;

    .line 64
    .line 65
    :goto_0
    iput-object p1, p0, Lt7/e;->f:Lt7/a;

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 0

    .line 1
    iget-object p0, p0, Lt7/e;->d:Lz0/M;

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
