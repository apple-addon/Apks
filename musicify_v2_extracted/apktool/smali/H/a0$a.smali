.class public final LH/a0$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LW0/c;",
        "LI/S0<",
        "LV0/y;",
        "LI/r;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final a:LH/a0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/a0$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/a0$a;->a:LH/a0$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LW0/c;

    .line 2
    .line 3
    new-instance p0, LH/Z;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LH/Z;-><init>(LW0/c;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, LI/T0;

    .line 9
    .line 10
    sget-object v0, LH/Y;->a:LH/Y;

    .line 11
    .line 12
    invoke-direct {p1, v0, p0}, LI/T0;-><init>(Loi/l;Loi/l;)V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method
