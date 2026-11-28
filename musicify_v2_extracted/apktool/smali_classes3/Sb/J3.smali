.class public final LSb/J3;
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/q;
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

.field public final synthetic d:Loi/p;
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

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/J3;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LSb/J3;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/J3;->c:Loi/q;

    .line 9
    .line 10
    iput-object p4, p0, LSb/J3;->d:Loi/p;

    .line 11
    .line 12
    iput-boolean p5, p0, LSb/J3;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LU/d;

    .line 3
    .line 4
    move-object/from16 v1, p2

    .line 5
    .line 6
    check-cast v1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    move-object/from16 v12, p3

    .line 13
    .line 14
    check-cast v12, Lz0/n;

    .line 15
    .line 16
    move-object/from16 v1, p4

    .line 17
    .line 18
    check-cast v1, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const-string v2, "$this$items"

    .line 25
    .line 26
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    and-int/lit8 v0, v1, 0x30

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-interface {v12, v4}, Lz0/n;->e(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 v0, 0x10

    .line 43
    .line 44
    :goto_0
    or-int/2addr v1, v0

    .line 45
    :cond_1
    and-int/lit16 v0, v1, 0x91

    .line 46
    .line 47
    const/16 v2, 0x90

    .line 48
    .line 49
    if-ne v0, v2, :cond_3

    .line 50
    .line 51
    invoke-interface {v12}, Lz0/n;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-interface {v12}, Lz0/n;->I()V

    .line 59
    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_3
    :goto_1
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 63
    .line 64
    invoke-interface {v12, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    move-object v2, v0

    .line 69
    check-cast v2, LZb/g;

    .line 70
    .line 71
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    sget-object v6, LW8/d;->Stacked:LW8/d;

    .line 74
    .line 75
    if-lez v4, :cond_4

    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    :goto_2
    move v7, v0

    .line 79
    goto :goto_3

    .line 80
    :cond_4
    const/4 v0, 0x0

    .line 81
    goto :goto_2

    .line 82
    :goto_3
    and-int/lit8 v0, v1, 0x70

    .line 83
    .line 84
    or-int/lit16 v13, v0, 0xc06

    .line 85
    .line 86
    iget-object v8, p0, LSb/J3;->b:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v9, p0, LSb/J3;->c:Loi/q;

    .line 89
    .line 90
    iget-object v5, p0, LSb/J3;->a:Ljava/util/List;

    .line 91
    .line 92
    iget-object v10, p0, LSb/J3;->d:Loi/p;

    .line 93
    .line 94
    iget-boolean v11, p0, LSb/J3;->e:Z

    .line 95
    .line 96
    invoke-interface/range {v2 .. v13}, LZb/g;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 97
    .line 98
    .line 99
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
