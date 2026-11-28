.class public final synthetic LNj/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNj/y;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-boolean p2, p0, LNj/y;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lei/e;

    .line 2
    .line 3
    check-cast p2, Lei/e$a;

    .line 4
    .line 5
    instance-of v0, p2, LNj/w;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, LNj/y;->a:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    iget-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lei/e;

    .line 19
    .line 20
    invoke-interface {p2}, Lei/e$a;->getKey()Lei/e$b;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v1, v2}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    iget-boolean p0, p0, LNj/y;->b:Z

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    check-cast p2, LNj/w;

    .line 35
    .line 36
    invoke-interface {p2}, LNj/w;->r()LNj/w;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object p0, p2

    .line 42
    check-cast p0, LNj/w;

    .line 43
    .line 44
    :goto_0
    invoke-interface {p1, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_2
    iget-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Lei/e;

    .line 52
    .line 53
    invoke-interface {p2}, Lei/e$a;->getKey()Lei/e$b;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {p0, v1}, Lei/e;->minusKey(Lei/e$b;)Lei/e;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iput-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p2, LNj/w;

    .line 64
    .line 65
    invoke-interface {p2}, LNj/w;->C()Lei/e;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-interface {p1, p0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method
