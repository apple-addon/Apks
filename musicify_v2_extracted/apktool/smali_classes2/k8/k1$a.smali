.class public final Lk8/k1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/k1;->a(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/s<",
        "LS/A;",
        "LO1/f;",
        "Loi/a<",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lj8/c;


# direct methods
.method public constructor <init>(Lj8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/k1$a;->a:Lj8/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    check-cast p2, LO1/f;

    .line 4
    .line 5
    iget v2, p2, LO1/f;->a:F

    .line 6
    .line 7
    move-object v3, p3

    .line 8
    check-cast v3, Loi/a;

    .line 9
    .line 10
    move-object v4, p4

    .line 11
    check-cast v4, Lz0/n;

    .line 12
    .line 13
    check-cast p5, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const-string p3, "$this$ModalBottomSheetDialog"

    .line 20
    .line 21
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "requestDismiss"

    .line 25
    .line 26
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    and-int/lit8 p1, p2, 0x30

    .line 30
    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    invoke-interface {v4, v2}, Lz0/n;->d(F)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const/16 p1, 0x20

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 p1, 0x10

    .line 43
    .line 44
    :goto_0
    or-int/2addr p1, p2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move p1, p2

    .line 47
    :goto_1
    and-int/lit16 p2, p2, 0x180

    .line 48
    .line 49
    if-nez p2, :cond_3

    .line 50
    .line 51
    invoke-interface {v4, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_2

    .line 56
    .line 57
    const/16 p2, 0x100

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 p2, 0x80

    .line 61
    .line 62
    :goto_2
    or-int/2addr p1, p2

    .line 63
    :cond_3
    and-int/lit16 p2, p1, 0x491

    .line 64
    .line 65
    const/16 p3, 0x490

    .line 66
    .line 67
    if-ne p2, p3, :cond_5

    .line 68
    .line 69
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-nez p2, :cond_4

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    invoke-interface {v4}, Lz0/n;->I()V

    .line 77
    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_5
    :goto_3
    shl-int/lit8 p1, p1, 0x3

    .line 81
    .line 82
    and-int/lit16 p2, p1, 0x380

    .line 83
    .line 84
    or-int/lit8 p2, p2, 0x30

    .line 85
    .line 86
    and-int/lit16 p1, p1, 0x1c00

    .line 87
    .line 88
    or-int v5, p2, p1

    .line 89
    .line 90
    iget-object v0, p0, Lk8/k1$a;->a:Lj8/c;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-static/range {v0 .. v5}, Lk8/W0;->a(Lj8/c;ZFLoi/a;Lz0/n;I)V

    .line 94
    .line 95
    .line 96
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0
.end method
