.class public final Lla/H1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lla/H1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "Lmh/w;",
        "Lla/c;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lla/H1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lla/H1$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lla/H1$a;->a:Lla/H1$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lmh/w;

    .line 2
    .line 3
    check-cast p2, Lla/c;

    .line 4
    .line 5
    check-cast p3, Lz0/n;

    .line 6
    .line 7
    check-cast p4, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const-string p4, "hazeState"

    .line 14
    .line 15
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p4, "geometry"

    .line 19
    .line 20
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    and-int/lit8 p4, p0, 0x6

    .line 24
    .line 25
    if-nez p4, :cond_1

    .line 26
    .line 27
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    const/4 p4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p4, 0x2

    .line 36
    :goto_0
    or-int/2addr p4, p0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move p4, p0

    .line 39
    :goto_1
    and-int/lit8 p0, p0, 0x30

    .line 40
    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    invoke-interface {p3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    const/16 p0, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 p0, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr p4, p0

    .line 55
    :cond_3
    and-int/lit16 p0, p4, 0x93

    .line 56
    .line 57
    const/16 v0, 0x92

    .line 58
    .line 59
    if-ne p0, v0, :cond_5

    .line 60
    .line 61
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-interface {p3}, Lz0/n;->I()V

    .line 69
    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    :goto_3
    and-int/lit8 p0, p4, 0x7e

    .line 73
    .line 74
    invoke-static {p1, p2, p3, p0}, Lla/p0;->b(Lmh/w;Lla/c;Lz0/n;I)V

    .line 75
    .line 76
    .line 77
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
