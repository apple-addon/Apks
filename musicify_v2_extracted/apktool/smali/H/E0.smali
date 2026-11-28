.class public final LH/E0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LO1/l;",
        "LO1/l;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LH/E0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/E0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/E0;->a:LH/E0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LO1/l;

    .line 2
    .line 3
    iget-wide p0, p1, LO1/l;->a:J

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    int-to-long p0, p0

    .line 7
    const/16 v0, 0x20

    .line 8
    .line 9
    shl-long v0, p0, v0

    .line 10
    .line 11
    const-wide v2, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr p0, v2

    .line 17
    or-long/2addr p0, v0

    .line 18
    new-instance v0, LO1/l;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, LO1/l;-><init>(J)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
