.class public final LH/p0$b;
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
        "LI/p;",
        "LV0/l0;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LH/p0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/p0$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/p0$b;->a:LH/p0$b;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LI/p;

    .line 2
    .line 3
    iget p0, p1, LI/p;->a:F

    .line 4
    .line 5
    iget p1, p1, LI/p;->b:F

    .line 6
    .line 7
    invoke-static {p0, p1}, LV0/q;->a(FF)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    new-instance v0, LV0/l0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LV0/l0;-><init>(J)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
