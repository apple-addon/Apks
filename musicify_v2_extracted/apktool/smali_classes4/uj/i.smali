.class public final Luj/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LAj/q;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lkotlin/jvm/internal/x;

    .line 3
    .line 4
    const-class v2, Luj/i;

    .line 5
    .line 6
    const-string v3, "annotationsAttribute"

    .line 7
    .line 8
    const-string v4, "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    invoke-direct {v1, v2, v3, v4, v5}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-array v3, v5, [Lvi/l;

    .line 21
    .line 22
    aput-object v1, v3, v0

    .line 23
    .line 24
    sput-object v3, Luj/i;->a:[Lvi/l;

    .line 25
    .line 26
    sget-object v1, Luj/W;->b:Luj/W$a;

    .line 27
    .line 28
    const-class v3, Luj/h;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    new-instance v3, LAj/q;

    .line 38
    .line 39
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v4, v1, LAj/C;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v4, Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    new-instance v5, LAj/B;

    .line 51
    .line 52
    invoke-direct {v5, v1, v0}, LAj/B;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v4, v2, v5}, Luj/W$a;->k(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;LAj/B;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-direct {v3, v0}, LAj/a$a;-><init>(I)V

    .line 60
    .line 61
    .line 62
    sput-object v3, Luj/i;->b:LAj/q;

    .line 63
    .line 64
    return-void
.end method

.method public static final a(Luj/W;)LFi/g;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Luj/i;->a:[Lvi/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 10
    .line 11
    sget-object v1, Luj/i;->b:LAj/q;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-string v2, "property"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LAj/e;->d()LAj/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget v0, v1, LAj/a$a;->a:I

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LAj/c;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Luj/h;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    iget-object p0, p0, Luj/h;->a:LFi/g;

    .line 36
    .line 37
    if-nez p0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-object p0

    .line 41
    :cond_1
    :goto_0
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 42
    .line 43
    return-object p0
.end method
