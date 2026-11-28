.class public final synthetic Lׅ/np1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/np1;->B:I

    .line 2
    .line 3
    iput p1, p0, Lׅ/np1;->A:I

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/np1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lׅ/np1;->x:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/np1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/np1;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/CharSequence;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/np1;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget v2, p0, Lׅ/np1;->A:I

    .line 21
    .line 22
    add-int/2addr v2, p1

    .line 23
    if-ltz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-le v2, v3, :cond_1

    .line 30
    .line 31
    :cond_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    :cond_1
    invoke-interface {v0, p1, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :pswitch_0
    iget-object v0, p0, Lׅ/np1;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lׅ/zp1;

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/np1;->x:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Lׅ/x10;

    .line 51
    .line 52
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 53
    .line 54
    iget v2, p0, Lׅ/np1;->A:I

    .line 55
    .line 56
    if-nez v2, :cond_2

    .line 57
    .line 58
    const/high16 v2, 0x100000

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/high16 v3, 0x15500000

    .line 62
    .line 63
    and-int/2addr v2, v3

    .line 64
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    new-array v4, v3, [I

    .line 69
    .line 70
    new-array v5, v3, [Ljava/lang/CharSequence;

    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-static {v6, v2, v3, v5, v4}, Lׅ/zp1;->e0(ZII[Ljava/lang/CharSequence;[I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v5}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v4}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 80
    .line 81
    .line 82
    iget-object v3, v1, Lׅ/x10;->j:Lׅ/ci0;

    .line 83
    .line 84
    iget v3, v3, Lׅ/zf0;->А:I

    .line 85
    .line 86
    invoke-virtual {p1, v3}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValueRaw(I)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Lׅ/sp1;

    .line 90
    .line 91
    invoke-direct {v3, v2, v1, v0}, Lׅ/sp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 95
    .line 96
    .line 97
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p1

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
