.class public final LX/d;
.super LX/U;
.source "MusicApp"


# static fields
.field public static final K:LL0/u;


# instance fields
.field public final J:Lz0/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LX/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LX/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LX/c;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, v2}, LX/c;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v0}, LL0/a;->q(Loi/l;Loi/p;)LL0/u;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LX/d;->K:LL0/u;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(IFLoi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Loi/a<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, LX/U;-><init>(IF)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LX/d;->J:Lz0/C0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final o()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/d;->J:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loi/a;

    .line 8
    .line 9
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method
