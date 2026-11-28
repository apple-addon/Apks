.class public final Lcom/apple/android/music/widget/charts/a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/charts/a;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;

.field public final synthetic b:Lcom/apple/android/music/widget/charts/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;Lcom/apple/android/music/widget/charts/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/a$b;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/a$b;->b:Lcom/apple/android/music/widget/charts/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    check-cast p3, Lz0/n;

    .line 9
    .line 10
    check-cast p4, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const-string p4, "$this$stickyHeader"

    .line 17
    .line 18
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit16 p1, p2, 0x81

    .line 22
    .line 23
    const/16 p2, 0x80

    .line 24
    .line 25
    if-ne p1, p2, :cond_1

    .line 26
    .line 27
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {p3}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/widget/charts/a$b;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;

    .line 39
    .line 40
    iget-object p2, p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;->b:Ljava/lang/Integer;

    .line 41
    .line 42
    const p4, 0x19974977

    .line 43
    .line 44
    .line 45
    invoke-interface {p3, p4}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    if-nez p2, :cond_2

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-static {p3, p2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    :goto_1
    invoke-interface {p3}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    iget-object p2, p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;->a:Ljava/lang/String;

    .line 66
    .line 67
    if-nez p2, :cond_3

    .line 68
    .line 69
    const-string p2, ""

    .line 70
    .line 71
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/a$b;->b:Lcom/apple/android/music/widget/charts/a;

    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-virtual {p0, p2, p3, p1}, Lcom/apple/android/music/widget/charts/a;->f1(Ljava/lang/String;Lz0/n;I)V

    .line 75
    .line 76
    .line 77
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
