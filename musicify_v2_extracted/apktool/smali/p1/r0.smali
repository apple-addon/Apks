.class public final Lp1/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LL0/n;


# instance fields
.field public final synthetic a:LL0/o;

.field public final b:Lp1/t0;


# direct methods
.method public constructor <init>(LL0/o;Lp1/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/r0;->a:LL0/o;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/r0;->b:Lp1/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/r0;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL0/o;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b(Ljava/lang/String;Loi/a;)LL0/n$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "LL0/n$a;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lp1/r0;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LL0/o;->b(Ljava/lang/String;Loi/a;)LL0/n$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lp1/r0;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0}, LL0/o;->c()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/r0;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL0/o;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
