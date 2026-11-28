.class public final synthetic Lla/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LY0/e;

.field public final synthetic b:J

.field public final synthetic c:Loi/a;

.field public final synthetic d:LY0/e;


# direct methods
.method public synthetic constructor <init>(LY0/e;JLoi/a;LY0/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/R0;->a:LY0/e;

    .line 5
    .line 6
    iput-wide p2, p0, Lla/R0;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lla/R0;->c:Loi/a;

    .line 9
    .line 10
    iput-object p5, p0, Lla/R0;->d:LY0/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LX0/c;

    .line 2
    .line 3
    const-string v0, "$this$onDrawWithContent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LS/M0;

    .line 9
    .line 10
    const/16 v1, 0xf

    .line 11
    .line 12
    invoke-direct {v0, p1, v1}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lla/R0;->a:LY0/e;

    .line 16
    .line 17
    iget-wide v2, p0, Lla/R0;->b:J

    .line 18
    .line 19
    invoke-interface {p1, v2, v3, v1, v0}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lla/R0;->c:Loi/a;

    .line 23
    .line 24
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    new-instance v0, LO4/D;

    .line 37
    .line 38
    const/16 v4, 0xa

    .line 39
    .line 40
    invoke-direct {v0, p1, v4}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lla/R0;->d:LY0/e;

    .line 44
    .line 45
    invoke-interface {p1, v2, v3, p0, v0}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {p1, v1}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
