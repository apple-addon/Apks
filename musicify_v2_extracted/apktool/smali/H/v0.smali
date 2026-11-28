.class public final LH/v0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LI/C0$b<",
        "LH/m0;",
        ">;",
        "LI/E<",
        "LV0/l0;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final a:LH/v0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/v0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/v0;->a:LH/v0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LI/C0$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    const/4 p1, 0x0

    .line 5
    const/4 v0, 0x7

    .line 6
    invoke-static {p0, p0, p1, v0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
