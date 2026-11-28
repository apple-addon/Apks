.class public final LDi/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LDi/t;

.field public final b:Ltj/c;


# direct methods
.method public constructor <init>(LDi/t;Ltj/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/l;->a:LDi/t;

    .line 5
    .line 6
    iput-object p2, p0, LDi/l;->b:Ltj/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LDi/l;->a:LDi/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LDi/t;->g()LDi/k$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, LDi/k$b;->a:LHi/N;

    .line 8
    .line 9
    sget-object v2, LDi/g;->d:LDi/g$a;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v2, LDi/g;->h:Ldj/b;

    .line 15
    .line 16
    new-instance v3, LEi/H;

    .line 17
    .line 18
    invoke-virtual {v0}, LDi/t;->g()LDi/k$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v0, v0, LDi/k$b;->a:LHi/N;

    .line 23
    .line 24
    iget-object p0, p0, LDi/l;->b:Ltj/c;

    .line 25
    .line 26
    invoke-direct {v3, p0, v0}, LEi/H;-><init>(Ltj/c;LEi/D;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1, v2, v3}, LEi/u;->c(LEi/D;Ldj/b;LEi/H;)LEi/e;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method
