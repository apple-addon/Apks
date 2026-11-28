.class public final Luj/O;
.super Luj/e0;
.source "MusicApp"


# instance fields
.field public final a:LEi/g0;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LEi/g0;)V
    .locals 1

    .line 1
    const-string v0, "typeParameter"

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
    iput-object p1, p0, Luj/O;->a:LEi/g0;

    .line 10
    .line 11
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    .line 12
    .line 13
    new-instance v0, Luj/N;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Luj/N;-><init>(Luj/O;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Luj/O;->b:Ljava/lang/Object;

    .line 23
    .line 24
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
    iget-object p0, p0, Luj/O;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Luj/z;

    .line 8
    .line 9
    return-object p0
.end method
