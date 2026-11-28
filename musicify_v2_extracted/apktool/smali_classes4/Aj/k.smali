.class public final LAj/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ldj/f;

.field public final b:LGj/n;

.field public final c:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ldj/f;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LEi/v;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final e:[LAj/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public varargs constructor <init>(Ldj/f;LGj/n;Ljava/util/Collection;Loi/l;[LAj/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "LGj/n;",
            "Ljava/util/Collection<",
            "Ldj/f;",
            ">;",
            "Loi/l<",
            "-",
            "LEi/v;",
            "Ljava/lang/String;",
            ">;[",
            "LAj/f;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LAj/k;->a:Ldj/f;

    .line 3
    iput-object p2, p0, LAj/k;->b:LGj/n;

    .line 4
    iput-object p3, p0, LAj/k;->c:Ljava/util/Collection;

    .line 5
    iput-object p4, p0, LAj/k;->d:Loi/l;

    .line 6
    iput-object p5, p0, LAj/k;->e:[LAj/f;

    return-void
.end method

.method public synthetic constructor <init>(Ldj/f;[LAj/f;)V
    .locals 1

    .line 7
    sget-object v0, LAj/h;->a:LAj/h;

    invoke-direct {p0, p1, p2, v0}, LAj/k;-><init>(Ldj/f;[LAj/f;Loi/l;)V

    return-void
.end method

.method public constructor <init>(Ldj/f;[LAj/f;Loi/l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "[",
            "LAj/f;",
            "Loi/l<",
            "-",
            "LEi/v;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    move-object v5, p2

    check-cast v5, [LAj/f;

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, LAj/k;-><init>(Ldj/f;LGj/n;Ljava/util/Collection;Loi/l;[LAj/f;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Collection;[LAj/f;Loi/l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ldj/f;",
            ">;[",
            "LAj/f;",
            "Loi/l<",
            "-",
            "LEi/v;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "nameList"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    move-object v5, p2

    check-cast v5, [LAj/f;

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move-object v3, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, LAj/k;-><init>(Ldj/f;LGj/n;Ljava/util/Collection;Loi/l;[LAj/f;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Set;[LAj/f;)V
    .locals 1

    .line 9
    sget-object v0, LAj/j;->a:LAj/j;

    invoke-direct {p0, p1, p2, v0}, LAj/k;-><init>(Ljava/util/Collection;[LAj/f;Loi/l;)V

    return-void
.end method
