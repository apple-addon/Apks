.class public final synthetic Lׅ/vp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:Lׅ/zp1;

.field public final synthetic x:I

.field public final synthetic y:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(IZLׅ/zp1;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/vp1;->B:I

    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/vp1;->A:Z

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/vp1;->X:Lׅ/zp1;

    .line 9
    .line 10
    iput p4, p0, Lׅ/vp1;->x:I

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/vp1;->y:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/vp1;->X:Lׅ/zp1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    check-cast p1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 6
    .line 7
    new-instance v1, Lׅ/dw1;

    .line 8
    .line 9
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    iget v3, p0, Lׅ/vp1;->B:I

    .line 14
    .line 15
    if-ne v3, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-nez v3, :cond_1

    .line 19
    .line 20
    iget-boolean v2, p0, Lׅ/vp1;->A:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    :goto_0
    const v2, 0x7f080248

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const v2, 0x7f08021a

    .line 29
    .line 30
    .line 31
    :goto_1
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    const-string v2, " - "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    iget v2, p0, Lׅ/vp1;->x:I

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v2, "settings/"

    .line 52
    .line 53
    iget-object v3, p0, Lׅ/vp1;->y:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    new-instance v3, Lׅ/sl;

    .line 60
    .line 61
    invoke-direct {v3, v2}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v0, v3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p1
.end method
