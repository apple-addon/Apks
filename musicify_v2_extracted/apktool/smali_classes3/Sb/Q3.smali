.class public final LSb/Q3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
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
.field public final synthetic a:LRb/A;

.field public final synthetic b:LO0/i;

.field public final synthetic c:F

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRb/A;LO0/i;FILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRb/A;",
            "LO0/i;",
            "FI",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/Q3;->a:LRb/A;

    .line 5
    .line 6
    iput-object p2, p0, LSb/Q3;->b:LO0/i;

    .line 7
    .line 8
    iput p3, p0, LSb/Q3;->c:F

    .line 9
    .line 10
    iput p4, p0, LSb/Q3;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LSb/Q3;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-object p6, p0, LSb/Q3;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LSb/Q3;->g:Loi/q;

    .line 17
    .line 18
    iput-object p8, p0, LSb/Q3;->h:Loi/p;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    move-result v2

    .line 9
    check-cast p3, Lz0/n;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const-string p4, "$this$items"

    .line 18
    .line 19
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 p1, p2, 0x30

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    invoke-interface {p3, v2}, Lz0/n;->e(I)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/16 p1, 0x20

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/16 p1, 0x10

    .line 36
    .line 37
    :goto_0
    or-int/2addr p2, p1

    .line 38
    :cond_1
    and-int/lit16 p1, p2, 0x91

    .line 39
    .line 40
    const/16 p2, 0x90

    .line 41
    .line 42
    if-ne p1, p2, :cond_3

    .line 43
    .line 44
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {p3}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    sget-object p1, LRb/n;->o:Lz0/E1;

    .line 56
    .line 57
    iget-object p2, p0, LSb/Q3;->a:LRb/A;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v0, LSb/P3;

    .line 64
    .line 65
    iget-object v1, p0, LSb/Q3;->b:LO0/i;

    .line 66
    .line 67
    iget-object v7, p0, LSb/Q3;->g:Loi/q;

    .line 68
    .line 69
    iget-object v8, p0, LSb/Q3;->h:Loi/p;

    .line 70
    .line 71
    iget v3, p0, LSb/Q3;->c:F

    .line 72
    .line 73
    iget v4, p0, LSb/Q3;->d:I

    .line 74
    .line 75
    iget-object v5, p0, LSb/Q3;->e:Ljava/util/List;

    .line 76
    .line 77
    iget-object v6, p0, LSb/Q3;->f:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct/range {v0 .. v8}, LSb/P3;-><init>(LO0/i;IFILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 80
    .line 81
    .line 82
    const p0, -0x565e91ea

    .line 83
    .line 84
    .line 85
    const/4 p2, 0x1

    .line 86
    invoke-static {p0, p2, v0, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const/16 p2, 0x38

    .line 91
    .line 92
    invoke-static {p1, p0, p3, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 93
    .line 94
    .line 95
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
