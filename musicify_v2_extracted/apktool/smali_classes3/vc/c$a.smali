.class public final Lvc/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvc/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lvc/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvc/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvc/c$a;->a:Lvc/c$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lg3/z;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p0, "$this$Row"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-static {p0}, Lg3/B;->a(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p1, p2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p0}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-static {p3}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    invoke-interface {p1, p3}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance p3, Lvc/a;

    .line 39
    .line 40
    invoke-direct {p3, p2}, Lvc/a;-><init>(LX2/s;)V

    .line 41
    .line 42
    .line 43
    const v1, -0x709fe76c

    .line 44
    .line 45
    .line 46
    const/4 v7, 0x1

    .line 47
    invoke-static {v1, v7, p3, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const/16 v5, 0xc00

    .line 52
    .line 53
    const/4 v6, 0x6

    .line 54
    const/4 v1, 0x0

    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p1, p0}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance p0, Lvc/b;

    .line 72
    .line 73
    invoke-direct {p0, p2}, Lvc/b;-><init>(LX2/s;)V

    .line 74
    .line 75
    .line 76
    const p1, 0x43f3afbd

    .line 77
    .line 78
    .line 79
    invoke-static {p1, v7, p0, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static/range {v0 .. v6}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
