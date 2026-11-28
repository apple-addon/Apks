.class public final synthetic Lcom/apple/android/music/settings2/fragment/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;Lz0/t0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/k;->a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/k;->b:Lz0/t0;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/settings2/fragment/k;->c:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 4
    .line 5
    const-string v0, "$this$LazyColumn"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/k;->a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, LH0/h;

    .line 18
    .line 19
    const v3, 0x767253f

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-direct {v2, v3, v0, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v3, 0x3

    .line 28
    invoke-static {p1, v0, v2, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$b;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/apple/android/music/settings2/fragment/k;->b:Lz0/t0;

    .line 34
    .line 35
    invoke-direct {v2, v1, v5}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;Lz0/t0;)V

    .line 36
    .line 37
    .line 38
    new-instance v6, LH0/h;

    .line 39
    .line 40
    const v7, 0x73072a68

    .line 41
    .line 42
    .line 43
    invoke-direct {v6, v7, v2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1, v0, v6, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 54
    .line 55
    iget-boolean v2, v2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->d:Z

    .line 56
    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;

    .line 60
    .line 61
    iget p0, p0, Lcom/apple/android/music/settings2/fragment/k;->c:F

    .line 62
    .line 63
    invoke-direct {v2, v5, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$c;-><init>(Lz0/t0;F)V

    .line 64
    .line 65
    .line 66
    new-instance v5, LH0/h;

    .line 67
    .line 68
    const v6, 0x4667dec4

    .line 69
    .line 70
    .line 71
    invoke-direct {v5, v6, v2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1, v0, v5, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 75
    .line 76
    .line 77
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;

    .line 78
    .line 79
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$d;-><init>(FLcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V

    .line 80
    .line 81
    .line 82
    new-instance p0, LH0/h;

    .line 83
    .line 84
    const v1, -0x5d9bb53

    .line 85
    .line 86
    .line 87
    invoke-direct {p0, v1, v2, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 88
    .line 89
    .line 90
    invoke-static {p1, v0, p0, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 91
    .line 92
    .line 93
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
