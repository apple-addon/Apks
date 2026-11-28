.class public final Luj/W;
.super LAj/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luj/W$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LAj/e<",
        "Luj/U<",
        "*>;",
        "Luj/U<",
        "*>;>;"
    }
.end annotation


# static fields
.field public static final b:Luj/W$a;

.field public static final c:Luj/W;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Luj/W$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LAj/C;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Luj/W;->b:Luj/W$a;

    .line 8
    .line 9
    new-instance v0, Luj/W;

    .line 10
    .line 11
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Luj/W;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Luj/W;->c:Luj/W;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Luj/U<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LAj/l;->a:LAj/l;

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v0, p0, LAj/e;->a:LAj/c;

    .line 4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Luj/U;

    .line 5
    invoke-virtual {v0}, Luj/U;->b()Lvi/d;

    move-result-object v1

    .line 6
    const-string v2, "tClass"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    sget-object v2, Luj/W;->b:Luj/W$a;

    iget-object v3, v2, LAj/C;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v4, LAj/B;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5}, LAj/B;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v3, v1, v4}, Luj/W$a;->k(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;LAj/B;)I

    move-result v1

    .line 9
    iget-object v2, p0, LAj/e;->a:LAj/c;

    invoke-virtual {v2}, LAj/c;->d()I

    move-result v2

    if-eqz v2, :cond_2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_0

    goto :goto_1

    .line 10
    :cond_0
    iget-object v2, p0, LAj/e;->a:LAj/c;

    .line 11
    :try_start_0
    const-string v4, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>"

    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, v2

    check-cast v4, LAj/r;

    iget v2, v4, LAj/r;->b:I
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    if-ne v2, v1, :cond_1

    .line 12
    new-instance v2, LAj/r;

    invoke-direct {v2, v1, v0}, LAj/r;-><init>(ILuj/U;)V

    iput-object v2, p0, LAj/e;->a:LAj/c;

    goto :goto_0

    .line 13
    :cond_1
    new-instance v3, LAj/d;

    const/16 v5, 0x14

    .line 14
    new-array v5, v5, [Ljava/lang/Object;

    .line 15
    invoke-direct {v3}, LAj/c;-><init>()V

    .line 16
    iput-object v5, v3, LAj/d;->a:[Ljava/lang/Object;

    const/4 v5, 0x0

    .line 17
    iput v5, v3, LAj/d;->b:I

    .line 18
    iput-object v3, p0, LAj/e;->a:LAj/c;

    .line 19
    iget-object v4, v4, LAj/r;->a:Luj/U;

    invoke-virtual {v3, v2, v4}, LAj/d;->e(ILuj/U;)V

    .line 20
    :goto_1
    iget-object v2, p0, LAj/e;->a:LAj/c;

    invoke-virtual {v2, v1, v0}, LAj/c;->e(ILuj/U;)V

    goto :goto_0

    :catch_0
    move-exception p0

    .line 21
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "OneElementArrayMap"

    invoke-static {v2, v3, v0}, LAj/e;->e(LAj/c;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 23
    invoke-direct {p1, v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 24
    :cond_2
    iget-object v2, p0, LAj/e;->a:LAj/c;

    .line 25
    instance-of v3, v2, LAj/l;

    if-eqz v3, :cond_3

    .line 26
    new-instance v2, LAj/r;

    invoke-direct {v2, v1, v0}, LAj/r;-><init>(ILuj/U;)V

    iput-object v2, p0, LAj/e;->a:LAj/c;

    goto/16 :goto_0

    .line 27
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    const/4 p1, 0x0

    const-string v0, "EmptyArrayMap"

    invoke-static {v2, p1, v0}, LAj/e;->e(LAj/c;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    return-void
.end method
