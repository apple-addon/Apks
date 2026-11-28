.class public final Lb0/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# static fields
.field public static final a:Lb0/E0;

.field public static final b:LI/f1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb0/E0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb0/E0;->a:Lb0/E0;

    .line 7
    .line 8
    new-instance v0, LI/f1;

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-direct {v0, v1}, LI/f1;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lb0/E0;->b:LI/f1;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    invoke-static {p3, p4}, LO1/a;->h(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p3, p4}, LO1/a;->g(J)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sget-object p3, Lb0/E0;->b:LI/f1;

    .line 10
    .line 11
    sget-object p4, Lbi/y;->a:Lbi/y;

    .line 12
    .line 13
    invoke-interface {p1, p0, p2, p4, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
