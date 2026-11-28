.class public final Luj/h;
.super Luj/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Luj/U<",
        "Luj/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LFi/g;


# direct methods
.method public constructor <init>(LFi/g;)V
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Luj/U;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Luj/h;->a:LFi/g;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Luj/U;)Luj/h;
    .locals 1

    .line 1
    check-cast p1, Luj/h;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Luj/h;

    .line 7
    .line 8
    iget-object p0, p0, Luj/h;->a:LFi/g;

    .line 9
    .line 10
    iget-object p1, p1, Luj/h;->a:LFi/g;

    .line 11
    .line 12
    invoke-static {p0, p1}, LFi/i;->e(LFi/g;LFi/g;)LFi/g;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Luj/h;-><init>(LFi/g;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final b()Lvi/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lvi/d<",
            "+",
            "Luj/h;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v0, Luj/h;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final c(Luj/U;)Luj/h;
    .locals 0

    .line 1
    check-cast p1, Luj/h;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Luj/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Luj/h;

    .line 8
    .line 9
    iget-object p1, p1, Luj/h;->a:LFi/g;

    .line 10
    .line 11
    iget-object p0, p0, Luj/h;->a:LFi/g;

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Luj/h;->a:LFi/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
