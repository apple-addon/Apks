.class public final LKi/E;
.super LKi/G;
.source "MusicApp"

# interfaces
.implements LUi/u;


# instance fields
.field public final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lbi/x;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKi/G;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKi/E;->a:Ljava/lang/Class;

    .line 5
    .line 6
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    iput-object p1, p0, LKi/E;->b:Lbi/x;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final H()Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    iget-object p0, p0, LKi/E;->a:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAnnotations()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LUi/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LKi/E;->b:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()LBi/p;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    iget-object p0, p0, LKi/E;->a:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Llj/c;->g(Ljava/lang/String;)Llj/c;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Llj/c;->p()LBi/p;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
