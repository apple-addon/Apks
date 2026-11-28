.class public final Luj/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Luj/V;


# static fields
.field public static final a:Luj/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luj/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luj/m;->a:Luj/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LFi/g;)Luj/W;
    .locals 1

    .line 1
    invoke-interface {p1}, LFi/g;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Luj/W;->b:Luj/W$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p0, Luj/W;->c:Luj/W;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object p0, Luj/W;->b:Luj/W$a;

    .line 16
    .line 17
    new-instance v0, Luj/h;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Luj/h;-><init>(LFi/g;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Luj/W$a;->j(Ljava/util/List;)Luj/W;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
