.class public abstract Lgk/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgk/c$a;
    }
.end annotation


# static fields
.field public static final d:Lgk/c$a;


# instance fields
.field public final a:Lgk/i;

.field public final b:Lik/c;

.field public final c:Lhk/s;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Lgk/c$a;

    .line 2
    .line 3
    new-instance v1, Lgk/i;

    .line 4
    .line 5
    sget-object v11, Lgk/a;->POLYMORPHIC:Lgk/a;

    .line 6
    .line 7
    const-string v9, "type"

    .line 8
    .line 9
    const/4 v10, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x1

    .line 15
    const-string v7, "    "

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    invoke-direct/range {v1 .. v11}, Lgk/i;-><init>(ZZZZZLjava/lang/String;ZLjava/lang/String;ZLgk/a;)V

    .line 19
    .line 20
    .line 21
    sget-object v2, Lik/f;->a:Lik/c;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Lgk/c;-><init>(Lgk/i;Lik/c;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lgk/c;->d:Lgk/c$a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lgk/i;Lik/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgk/c;->a:Lgk/i;

    .line 5
    .line 6
    iput-object p2, p0, Lgk/c;->b:Lik/c;

    .line 7
    .line 8
    new-instance p1, Lhk/s;

    .line 9
    .line 10
    invoke-direct {p1}, Lhk/s;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lgk/c;->c:Lhk/s;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lbk/b;Lgk/l;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/b<",
            "+TT;>;",
            "Lgk/l;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "deserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "element"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p2, Lgk/y;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Lhk/I;

    .line 17
    .line 18
    check-cast p2, Lgk/y;

    .line 19
    .line 20
    const/16 v2, 0xc

    .line 21
    .line 22
    invoke-direct {v0, p0, p2, v1, v2}, Lhk/I;-><init>(Lgk/c;Lgk/y;Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    instance-of v0, p2, Lgk/d;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Lhk/K;

    .line 31
    .line 32
    check-cast p2, Lgk/d;

    .line 33
    .line 34
    invoke-direct {v0, p0, p2}, Lhk/K;-><init>(Lgk/c;Lgk/d;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    instance-of v0, p2, Lgk/t;

    .line 39
    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    sget-object v0, Lgk/w;->INSTANCE:Lgk/w;

    .line 43
    .line 44
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance p0, Lai/n;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_3
    :goto_0
    new-instance v0, Lhk/D;

    .line 58
    .line 59
    check-cast p2, Lgk/B;

    .line 60
    .line 61
    invoke-direct {v0, p0, p2, v1}, Lhk/D;-><init>(Lgk/c;Lgk/l;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-virtual {v0, p1}, Lhk/b;->a0(Lbk/b;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public final b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "deserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "string"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v4, Lhk/X;

    .line 12
    .line 13
    invoke-direct {v4, p2}, Lhk/X;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lhk/U;

    .line 17
    .line 18
    sget-object v3, Lhk/a0;->OBJ:Lhk/a0;

    .line 19
    .line 20
    invoke-interface {p1}, Lbk/b;->getDescriptor()Ldk/e;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v2, p0

    .line 26
    invoke-direct/range {v1 .. v6}, Lhk/U;-><init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1}, Lhk/U;->a0(Lbk/b;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v4}, Lhk/a;->p()V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public final c(Lbk/c;Ljava/lang/Object;)Lgk/l;
    .locals 1

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p2, p1}, Lhk/Z;->a(Lgk/c;Ljava/lang/Object;Lbk/j;)Lgk/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "array"

    .line 2
    .line 3
    const-string v1, "serializer"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lhk/H;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lhk/j;->c:Lhk/j;

    .line 14
    .line 15
    const/16 v3, 0x80

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Lhk/k;->b(I)[C

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iput-object v3, v1, Lhk/H;->a:[C

    .line 22
    .line 23
    :try_start_0
    invoke-static {p0, v1, p1, p2}, Lhk/G;->b(Lgk/c;Lhk/H;Lbk/c;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Lhk/H;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    iget-object p1, v1, Lhk/H;->a:[C

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, p1}, Lhk/k;->a([C)V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    sget-object p1, Lhk/j;->c:Lhk/j;

    .line 44
    .line 45
    iget-object p2, v1, Lhk/H;->a:[C

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Lhk/k;->a([C)V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final e(Ljava/lang/String;)Lgk/l;
    .locals 1

    .line 1
    const-string v0, "string"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lgk/l;

    .line 13
    .line 14
    return-object p0
.end method
