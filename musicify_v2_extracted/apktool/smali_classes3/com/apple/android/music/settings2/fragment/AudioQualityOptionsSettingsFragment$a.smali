.class public final Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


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
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$a;->a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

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
    invoke-interface {v3}, Lz0/n;->j()Z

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
    invoke-interface {v3}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 35
    .line 36
    sget p1, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$a;->a:Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->getScreenTitleRes()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-static {v3, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const/4 v2, 0x0

    .line 53
    const/16 v4, 0x180

    .line 54
    .line 55
    const/4 v5, 0x2

    .line 56
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 57
    .line 58
    .line 59
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
