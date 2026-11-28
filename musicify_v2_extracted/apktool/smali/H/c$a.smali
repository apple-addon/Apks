.class public final LH/c$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LH/q<",
        "TS;>;",
        "LH/b0;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LH/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/c$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH/c$a;->a:LH/c$a;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LH/q;

    .line 2
    .line 3
    const/16 p0, 0xdc

    .line 4
    .line 5
    const/16 p1, 0x5a

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-static {p0, p1, v0, v1}, LI/m;->f(IILI/B;I)LI/R0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-static {v2, v3}, LH/p0;->e(LI/E;I)LH/N0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p0, p1, v0, v1}, LI/m;->f(IILI/B;I)LI/R0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const v1, 0x3f6b851f    # 0.92f

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v1}, LH/p0;->g(LI/E;F)LH/N0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v2, p0}, LH/M0;->b(LH/M0;)LH/N0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x6

    .line 35
    invoke-static {p1, v1, v0, v2}, LI/m;->f(IILI/B;I)LI/R0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, v3}, LH/p0;->f(LI/E;I)LH/P0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sget v0, LH/c;->b:I

    .line 44
    .line 45
    new-instance v0, LH/b0;

    .line 46
    .line 47
    invoke-direct {v0, p0, p1}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method
