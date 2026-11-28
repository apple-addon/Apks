.class public final LOi/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:LOi/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LOi/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LOi/e;->a:LOi/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LEi/D;

    .line 2
    .line 3
    sget-object p0, LOi/f;->a:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p0, "module"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, LOi/d;->b:Ldj/f;

    .line 11
    .line 12
    invoke-interface {p1}, LEi/D;->j()LBi/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v0, LBi/s$a;->t:Ldj/c;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, LL0/a;->l(Ldj/f;LEi/e;)LEi/n0;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0}, LEi/m0;->getType()Luj/z;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-object p0

    .line 36
    :cond_1
    :goto_0
    sget-object p0, Lwj/k;->UNMAPPED_ANNOTATION_TARGET_TYPE:Lwj/k;

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    new-array p1, p1, [Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p0, p1}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
