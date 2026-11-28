.class public final synthetic Lׅ/ip1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/util/ArrayList;

.field public final synthetic B:Lׅ/cx;

.field public final synthetic H:Z

.field public final synthetic K:Z

.field public final synthetic P:Lׅ/zp1;

.field public final synthetic X:Z

.field public final synthetic x:Z

.field public final synthetic y:I

.field public final synthetic Р:Lׅ/x10;


# direct methods
.method public synthetic constructor <init>(Lׅ/cx;Ljava/util/ArrayList;ZZIZZZLׅ/x10;Lׅ/zp1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ip1;->B:Lׅ/cx;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ip1;->A:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/ip1;->X:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lׅ/ip1;->x:Z

    .line 11
    .line 12
    iput p5, p0, Lׅ/ip1;->y:I

    .line 13
    .line 14
    iput-boolean p7, p0, Lׅ/ip1;->K:Z

    .line 15
    .line 16
    iput-boolean p8, p0, Lׅ/ip1;->H:Z

    .line 17
    .line 18
    iput-object p9, p0, Lׅ/ip1;->Р:Lׅ/x10;

    .line 19
    .line 20
    iput-object p10, p0, Lׅ/ip1;->P:Lׅ/zp1;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ip1;->B:Lׅ/cx;

    .line 4
    .line 5
    iget v1, v0, Lׅ/cx;->B:I

    .line 6
    .line 7
    new-array v2, v1, [I

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/cx;->В:[I

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 16
    .line 17
    .line 18
    new-array v0, v3, [Ljava/lang/CharSequence;

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/ip1;->A:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, [Ljava/lang/CharSequence;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p0, Lׅ/ip1;->X:Z

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-boolean v0, p0, Lׅ/ip1;->x:Z

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    const/4 v0, -0x2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget v0, p0, Lׅ/ip1;->y:I

    .line 44
    .line 45
    :goto_0
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 46
    .line 47
    .line 48
    iget-boolean v0, p0, Lׅ/ip1;->K:Z

    .line 49
    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iget-boolean v0, p0, Lׅ/ip1;->H:Z

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    :cond_2
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Lׅ/pp1;

    .line 61
    .line 62
    const/4 v1, 0x3

    .line 63
    iget-object v2, p0, Lׅ/ip1;->Р:Lׅ/x10;

    .line 64
    .line 65
    iget-object v3, p0, Lׅ/ip1;->P:Lׅ/zp1;

    .line 66
    .line 67
    invoke-direct {v0, v1, v2, v3}, Lׅ/pp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p1
.end method
