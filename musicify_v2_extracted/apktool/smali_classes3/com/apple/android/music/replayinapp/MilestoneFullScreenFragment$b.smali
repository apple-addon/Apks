.class public final Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$b;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 27
    .line 28
    sget p1, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment$b;->a:Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 31
    .line 32
    const p1, -0x28da4441

    .line 33
    .line 34
    .line 35
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 36
    .line 37
    .line 38
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 39
    .line 40
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroid/content/res/Resources;

    .line 45
    .line 46
    const p2, 0x5be7f8f2

    .line 47
    .line 48
    .line 49
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-nez p2, :cond_2

    .line 61
    .line 62
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-ne v1, p2, :cond_3

    .line 65
    .line 66
    :cond_2
    new-instance v6, LBa/C$d;

    .line 67
    .line 68
    const p2, 0x7f1409a4

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    const-string p1, "getString(...)"

    .line 76
    .line 77
    invoke-static {v7, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v11, LF7/n;

    .line 81
    .line 82
    const/16 p1, 0xa

    .line 83
    .line 84
    invoke-direct {v11, p0, p1}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    const v8, 0x7f0804d5

    .line 88
    .line 89
    .line 90
    const/16 v12, 0xc

    .line 91
    .line 92
    const/4 v9, 0x0

    .line 93
    const/4 v10, 0x0

    .line 94
    invoke-direct/range {v6 .. v12}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 95
    .line 96
    .line 97
    invoke-static {v6}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    check-cast v1, Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {v5}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    invoke-interface {v5}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    const/16 v6, 0x6000

    .line 113
    .line 114
    const/16 v7, 0xe

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    const/4 v3, 0x0

    .line 118
    const/4 v4, 0x0

    .line 119
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 120
    .line 121
    .line 122
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method
