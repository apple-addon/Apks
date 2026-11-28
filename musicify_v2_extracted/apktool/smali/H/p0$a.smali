.class public final LH/p0$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LV0/l0;",
        "LI/p;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LH/p0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/p0$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/p0$a;->a:LH/p0$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LV0/l0;

    .line 2
    .line 3
    iget-wide p0, p1, LV0/l0;->a:J

    .line 4
    .line 5
    new-instance v0, LI/p;

    .line 6
    .line 7
    invoke-static {p0, p1}, LV0/l0;->b(J)F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {p0, p1}, LV0/l0;->c(J)F

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-direct {v0, v1, p0}, LI/p;-><init>(FF)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
