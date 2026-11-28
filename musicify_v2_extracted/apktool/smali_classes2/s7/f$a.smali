.class public final Ls7/f$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls7/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ls7/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ls7/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ls7/f$a;->a:Ls7/f$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const-string p2, "it"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p0, p0, 0x11

    .line 18
    .line 19
    const/16 p1, 0x10

    .line 20
    .line 21
    if-ne p0, p1, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const p0, 0x7f080802

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x6

    .line 38
    invoke-static {p0, v5, p1}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {v5, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lbc/a;

    .line 49
    .line 50
    iget-wide v3, p0, Lbc/a;->l:J

    .line 51
    .line 52
    const/16 v6, 0x38

    .line 53
    .line 54
    const/4 v7, 0x4

    .line 55
    const-string v1, ""

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-static/range {v0 .. v7}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
