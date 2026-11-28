.class public final Lqj/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lqj/i;


# instance fields
.field public final a:Laj/d;

.field public final b:LZi/a;

.field public final c:LVi/s;

.field public final d:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(LYi/l;Laj/d;LZi/a;LVi/s;)V
    .locals 1

    .line 1
    const-string v0, "metadataVersion"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lqj/G;->a:Laj/d;

    .line 10
    .line 11
    iput-object p3, p0, Lqj/G;->b:LZi/a;

    .line 12
    .line 13
    iput-object p4, p0, Lqj/G;->c:LVi/s;

    .line 14
    .line 15
    iget-object p1, p1, LYi/l;->g:Ljava/util/List;

    .line 16
    .line 17
    const-string p2, "getClass_List(...)"

    .line 18
    .line 19
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, Ljava/lang/Iterable;

    .line 23
    .line 24
    const/16 p2, 0xa

    .line 25
    .line 26
    invoke-static {p1, p2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p2}, Lbi/G;->n(I)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    const/16 p3, 0x10

    .line 35
    .line 36
    if-ge p2, p3, :cond_0

    .line 37
    .line 38
    move p2, p3

    .line 39
    :cond_0
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    invoke-direct {p3, p2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    move-object p4, p2

    .line 59
    check-cast p4, LYi/b;

    .line 60
    .line 61
    iget-object v0, p0, Lqj/G;->a:Laj/d;

    .line 62
    .line 63
    iget p4, p4, LYi/b;->e:I

    .line 64
    .line 65
    invoke-static {v0, p4}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-interface {p3, p4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iput-object p3, p0, Lqj/G;->d:Ljava/util/LinkedHashMap;

    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public final a(Ldj/b;)Lqj/h;
    .locals 3

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lqj/G;->d:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LYi/b;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v1, Lqj/h;

    .line 19
    .line 20
    iget-object v2, p0, Lqj/G;->c:LVi/s;

    .line 21
    .line 22
    invoke-virtual {v2, p1}, LVi/s;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object p1, LEi/b0;->a:LEi/b0$a;

    .line 26
    .line 27
    iget-object v2, p0, Lqj/G;->a:Laj/d;

    .line 28
    .line 29
    iget-object p0, p0, Lqj/G;->b:LZi/a;

    .line 30
    .line 31
    invoke-direct {v1, v2, v0, p0, p1}, Lqj/h;-><init>(Laj/c;LYi/b;Laj/a;LEi/b0;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method
