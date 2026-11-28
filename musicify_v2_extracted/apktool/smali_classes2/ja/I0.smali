.class public final Lja/I0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/I0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lja/I0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/I0;->a:Lja/I0;

    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 21
    .line 22
    new-instance v2, Lja/I0$a;

    .line 23
    .line 24
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static final a(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    new-instance v1, Lja/F0;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lja/F0;-><init>(LO2/e$a;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    sget-object v3, Lja/I0;->a:Lja/I0;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 24
    .line 25
    sget-object v3, LXj/b;->b:LXj/b;

    .line 26
    .line 27
    new-instance v4, Lja/H0;

    .line 28
    .line 29
    invoke-direct {v4, p0, v0, v1, v2}, Lja/H0;-><init>(LO2/e$a;Ljava/lang/Object;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v3, v4}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method public static final b(LO2/e$a;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lja/G0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lja/G0;-><init>(LO2/e$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    sget-object v2, Lja/I0;->a:Lja/I0;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 18
    .line 19
    sget-object v2, LXj/b;->b:LXj/b;

    .line 20
    .line 21
    new-instance v3, Lja/H0;

    .line 22
    .line 23
    invoke-direct {v3, p0, v1, v0, v1}, Lja/H0;-><init>(LO2/e$a;Ljava/lang/Object;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2, v3}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Ljava/lang/String;

    .line 31
    .line 32
    return-object p0
.end method
