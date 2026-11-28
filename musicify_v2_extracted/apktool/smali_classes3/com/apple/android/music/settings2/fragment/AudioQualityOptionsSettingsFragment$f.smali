.class public final Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

.field public final synthetic b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;->a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;->b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    move-object/from16 p1, p2

    .line 5
    .line 6
    check-cast p1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    and-int/lit8 p1, p1, 0x3

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;->a:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 29
    .line 30
    iget p1, p1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;->c:I

    .line 31
    .line 32
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget p1, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;->b:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    const p0, 0x4f8822cd    # 4.567964E9f

    .line 45
    .line 46
    .line 47
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p0, :cond_2

    .line 59
    .line 60
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 61
    .line 62
    if-ne p1, p0, :cond_3

    .line 63
    .line 64
    :cond_2
    new-instance v7, Lcom/apple/android/music/settings2/fragment/l;

    .line 65
    .line 66
    const-string v12, "onConfirmationAccepted()V"

    .line 67
    .line 68
    const/4 v13, 0x0

    .line 69
    const/4 v8, 0x0

    .line 70
    const-class v10, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 71
    .line 72
    const-string v11, "onConfirmationAccepted"

    .line 73
    .line 74
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    move-object p1, v7

    .line 81
    :cond_3
    check-cast p1, Lvi/g;

    .line 82
    .line 83
    invoke-interface {v6}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    move-object v1, p1

    .line 87
    check-cast v1, Loi/a;

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    const/16 v8, 0x1c

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    const-wide/16 v3, 0x0

    .line 94
    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
