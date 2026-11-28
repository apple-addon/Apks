.class public final Luj/M;
.super Luj/e0;
.source "MusicApp"


# instance fields
.field public final a:Luj/H;


# direct methods
.method public constructor <init>(LBi/m;)V
    .locals 1

    .line 1
    const-string v0, "kotlinBuiltIns"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Luj/e0;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LBi/m;->p()Luj/H;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "getNullableAnyType(...)"

    .line 14
    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Luj/M;->a:Luj/H;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lvj/g;)Luj/d0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final c()Luj/p0;
    .locals 0

    .line 1
    sget-object p0, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/M;->a:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method
