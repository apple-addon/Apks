.class public final Lgk/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgk/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lgk/d;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lgk/f;

.field public static final b:Lgk/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/f;->a:Lgk/f;

    .line 7
    .line 8
    sget-object v0, Lgk/f$a;->b:Lgk/f$a;

    .line 9
    .line 10
    sput-object v0, Lgk/f;->b:Lgk/f$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LO2/j;->b(Lek/c;)Lgk/k;

    .line 7
    .line 8
    .line 9
    new-instance p0, Lgk/d;

    .line 10
    .line 11
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 12
    .line 13
    new-instance v1, Lfk/e;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Lfk/e;-><init>(Lbk/c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lfk/a;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/util/List;

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lgk/f;->b:Lgk/f$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p2, Lgk/d;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, LO2/j;->c(Lek/d;)Lgk/p;

    .line 14
    .line 15
    .line 16
    sget-object p0, Lgk/n;->a:Lgk/n;

    .line 17
    .line 18
    new-instance v0, Lfk/d;

    .line 19
    .line 20
    invoke-interface {p0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Lfk/d;-><init>(Ldk/e;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-interface {p1, v0}, Lek/d;->t(Ldk/e;)Lek/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const/4 v2, 0x0

    .line 40
    :goto_0
    if-ge v2, v1, :cond_0

    .line 41
    .line 42
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {p1, v0, v2, p0, v3}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-interface {p1, v0}, Lek/b;->c(Ldk/e;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
