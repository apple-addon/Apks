.class public final Luj/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:Luj/Y;

.field public final b:Ljava/util/List;

.field public final c:Lnj/l;


# direct methods
.method public constructor <init>(Ljava/util/List;Lnj/l;Luj/W;Luj/Y;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Luj/B;->a:Luj/Y;

    .line 5
    .line 6
    iput-object p1, p0, Luj/B;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p2, p0, Luj/B;->c:Lnj/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lvj/g;

    .line 2
    .line 3
    const-string v0, "kotlinTypeRefiner"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Luj/B;->a:Luj/Y;

    .line 9
    .line 10
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lvj/g;->f(LEi/k;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method
