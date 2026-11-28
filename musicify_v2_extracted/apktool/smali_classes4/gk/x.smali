.class public final Lgk/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lgk/w;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lgk/x;

.field public static final b:Ldk/f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lgk/x;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/x;->a:Lgk/x;

    .line 7
    .line 8
    sget-object v0, Ldk/i$b;->a:Ldk/i$b;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    new-array v1, v1, [Ldk/e;

    .line 12
    .line 13
    new-instance v2, LVb/N;

    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    invoke-direct {v2, v3}, LVb/N;-><init>(I)V

    .line 17
    .line 18
    .line 19
    const-string v3, "kotlinx.serialization.json.JsonNull"

    .line 20
    .line 21
    invoke-static {v3, v0, v1, v2}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lgk/x;->b:Ldk/f;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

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
    invoke-interface {p1}, Lek/c;->t0()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Lhk/u;

    .line 19
    .line 20
    const-string p1, "Expected \'null\' literal"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lgk/x;->b:Ldk/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lgk/w;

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
    invoke-interface {p1}, Lek/d;->b0()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
