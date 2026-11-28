.class public final LHi/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LHi/H;


# direct methods
.method public constructor <init>(LHi/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHi/F;->a:LHi/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LHi/F;->a:LHi/H;

    .line 2
    .line 3
    iget-object v0, p0, LHi/H;->c:LHi/N;

    .line 4
    .line 5
    invoke-virtual {v0}, LHi/N;->L0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LHi/N;->l:Lai/t;

    .line 9
    .line 10
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LHi/r;

    .line 15
    .line 16
    iget-object p0, p0, LHi/H;->d:Ldj/c;

    .line 17
    .line 18
    invoke-static {v0, p0}, LEi/N;->e(LEi/J;Ldj/c;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
