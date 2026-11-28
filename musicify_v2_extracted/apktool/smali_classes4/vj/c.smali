.class public final Lvj/c;
.super Luj/X$b$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lvj/b;

.field public final synthetic b:Luj/k0;


# direct methods
.method public constructor <init>(Lvj/b;Luj/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvj/c;->a:Lvj/b;

    .line 2
    .line 3
    iput-object p2, p0, Lvj/c;->b:Luj/k0;

    .line 4
    .line 5
    invoke-direct {p0}, Luj/X$b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Luj/X;Lxj/f;)Lxj/g;
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "type"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lvj/c;->a:Lvj/b;

    .line 12
    .line 13
    invoke-interface {p1, p2}, Lxj/m;->s(Lxj/f;)Luj/H;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    sget-object v0, Luj/p0;->INVARIANT:Luj/p0;

    .line 18
    .line 19
    iget-object p0, p0, Lvj/c;->b:Luj/k0;

    .line 20
    .line 21
    invoke-virtual {p0, p2, v0}, Luj/k0;->h(Luj/z;Luj/p0;)Luj/z;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p1, p0}, Lvj/b;->b(Luj/z;)Luj/H;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method
