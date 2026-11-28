.class public final LS/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS/p;


# static fields
.field public static final a:LS/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS/q;->a:LS/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LO0/i;LO0/e;)LO0/i;
    .locals 2

    .line 1
    new-instance p0, LS/h;

    .line 2
    .line 3
    sget-object v0, Lp1/G0;->a:Lp1/G0$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, p2, v1, v0}, LS/h;-><init>(LO0/e;ZLp1/G0$a;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final b()LO0/i;
    .locals 3

    .line 1
    new-instance p0, LS/h;

    .line 2
    .line 3
    sget-object v0, LO0/c$a;->e:LO0/e;

    .line 4
    .line 5
    sget-object v1, Lp1/G0;->a:Lp1/G0$a;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {p0, v0, v2, v1}, LS/h;-><init>(LO0/e;ZLp1/G0$a;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
