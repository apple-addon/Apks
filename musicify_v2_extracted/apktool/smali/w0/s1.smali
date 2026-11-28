.class public final Lw0/s1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw0/w;


# static fields
.field public static final a:Lw0/s1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/s1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/s1;->a:Lw0/s1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lw0/x;Lz0/n;I)V
    .locals 4

    .line 1
    const v0, 0x5d549e6c

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    or-int/2addr v0, p3

    .line 19
    and-int/lit8 v2, v0, 0x3

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v2, v1, :cond_1

    .line 23
    .line 24
    move v1, v3

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    :goto_1
    and-int/2addr v0, v3

    .line 28
    invoke-virtual {p2, v0, v1}, Lz0/q;->s(IZ)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    new-instance v0, Lw0/s1$a;

    .line 35
    .line 36
    invoke-direct {v0, p1}, Lw0/s1$a;-><init>(Lw0/x;)V

    .line 37
    .line 38
    .line 39
    const v1, 0x455a0383

    .line 40
    .line 41
    .line 42
    invoke-static {v1, v3, v0, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/16 v1, 0x180

    .line 47
    .line 48
    iget-object v2, p1, Lw0/x;->c:LS1/H;

    .line 49
    .line 50
    iget-object v3, p1, Lw0/x;->a:Loi/a;

    .line 51
    .line 52
    invoke-static {v3, v2, v0, p2, v1}, LS1/j;->a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    :goto_2
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    new-instance v0, Lw0/r1;

    .line 66
    .line 67
    invoke-direct {v0, p0, p1, p3}, Lw0/r1;-><init>(Lw0/s1;Lw0/x;I)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 71
    .line 72
    :cond_3
    return-void
.end method
