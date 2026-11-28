.class public final Luj/E;
.super Luj/q0;
.source "MusicApp"


# instance fields
.field public final b:Ltj/c;

.field public final c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Luj/z;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Luj/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ltj/c;Loi/a;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Luj/q0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Luj/E;->b:Ltj/c;

    .line 10
    .line 11
    iput-object p2, p0, Luj/E;->c:Loi/a;

    .line 12
    .line 13
    new-instance v0, Ltj/c$h;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Luj/E;->d:Ltj/i;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final J0(Lvj/g;)Luj/z;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/E;

    .line 7
    .line 8
    new-instance v1, Luj/D;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Luj/D;-><init>(Lvj/g;Luj/E;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Luj/E;->b:Ltj/c;

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, Luj/E;-><init>(Ltj/c;Loi/a;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final L0()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/E;->d:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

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

.method public final M0()Z
    .locals 2

    .line 1
    iget-object p0, p0, Luj/E;->d:Ltj/i;

    .line 2
    .line 3
    check-cast p0, Ltj/c$f;

    .line 4
    .line 5
    iget-object v0, p0, Ltj/c$f;->c:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object v1, Ltj/c$l;->NOT_COMPUTED:Ltj/c$l;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Ltj/c$f;->c:Ljava/lang/Object;

    .line 12
    .line 13
    sget-object v0, Ltj/c$l;->COMPUTING:Ltj/c$l;

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method
