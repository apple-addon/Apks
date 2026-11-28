.class public final Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$b;->a:Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;

    .line 5
    .line 6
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
    const p1, 0x7f1407a7

    .line 29
    .line 30
    .line 31
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget p1, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;->b:I

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$b;->a:Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    move-object v9, p0

    .line 46
    check-cast v9, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 47
    .line 48
    const p0, -0x31b66771

    .line 49
    .line 50
    .line 51
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-nez p0, :cond_2

    .line 63
    .line 64
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne p1, p0, :cond_3

    .line 67
    .line 68
    :cond_2
    new-instance v7, Lcom/apple/android/music/settings2/fragment/w;

    .line 69
    .line 70
    const-string v12, "onDownloadInProgressDialogDismissed()V"

    .line 71
    .line 72
    const/4 v13, 0x0

    .line 73
    const/4 v8, 0x0

    .line 74
    const-class v10, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 75
    .line 76
    const-string v11, "onDownloadInProgressDialogDismissed"

    .line 77
    .line 78
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object p1, v7

    .line 85
    :cond_3
    check-cast p1, Lvi/g;

    .line 86
    .line 87
    invoke-interface {v6}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    move-object v1, p1

    .line 91
    check-cast v1, Loi/a;

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    const/16 v8, 0x1c

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    const-wide/16 v3, 0x0

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 101
    .line 102
    .line 103
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0
.end method
