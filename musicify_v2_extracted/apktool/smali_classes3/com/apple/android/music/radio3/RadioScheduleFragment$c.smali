.class public final Lcom/apple/android/music/radio3/RadioScheduleFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio3/RadioScheduleFragment;->u1(ILjava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio3/RadioScheduleFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$c;->a:Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LU/d;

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
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-object p2, LRb/n;->c:Lz0/E1;

    .line 37
    .line 38
    invoke-interface {v5, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Lbc/l;

    .line 43
    .line 44
    iget p2, p2, Lbc/l;->b:F

    .line 45
    .line 46
    const/4 p3, 0x0

    .line 47
    const/4 v0, 0x2

    .line 48
    invoke-static {p1, p2, p3, v0}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$c;->a:Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    const-string p1, "titleOfPage"

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 p0, 0x0

    .line 68
    :goto_1
    const p1, -0x49caf6ef

    .line 69
    .line 70
    .line 71
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 72
    .line 73
    .line 74
    if-nez p0, :cond_3

    .line 75
    .line 76
    const p0, 0x7f140858

    .line 77
    .line 78
    .line 79
    invoke-static {v5, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :cond_3
    move-object v1, p0

    .line 84
    invoke-interface {v5}, Lz0/n;->J()V

    .line 85
    .line 86
    .line 87
    const/16 v6, 0x180

    .line 88
    .line 89
    const/16 v7, 0x18

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v4, 0x0

    .line 94
    invoke-static/range {v0 .. v7}, LSb/T3;->a(LO0/i;Ljava/lang/String;ZZLmh/w;Lz0/n;II)V

    .line 95
    .line 96
    .line 97
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
