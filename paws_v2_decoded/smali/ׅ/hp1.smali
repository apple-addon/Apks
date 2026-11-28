.class public final synthetic Lׅ/hp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:Z

.field public final synthetic H:I

.field public final synthetic K:I

.field public final synthetic X:Lׅ/zp1;

.field public final synthetic x:J

.field public final synthetic y:Lׅ/x10;


# direct methods
.method public synthetic constructor <init>(ZZLׅ/zp1;JLׅ/x10;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/hp1;->B:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/hp1;->A:Z

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/hp1;->X:Lׅ/zp1;

    .line 9
    .line 10
    iput-wide p4, p0, Lׅ/hp1;->x:J

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/hp1;->y:Lׅ/x10;

    .line 13
    .line 14
    iput p7, p0, Lׅ/hp1;->K:I

    .line 15
    .line 16
    iput p8, p0, Lׅ/hp1;->H:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iget-boolean v1, p0, Lׅ/hp1;->B:Z

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-boolean v1, p0, Lׅ/hp1;->A:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 16
    :goto_1
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lׅ/hp1;->y:Lׅ/x10;

    .line 20
    .line 21
    iget-object v2, v1, Lׅ/x10;->h:Lׅ/ci0;

    .line 22
    .line 23
    iget v7, v2, Lׅ/zf0;->А:I

    .line 24
    .line 25
    sget-object v2, Lׅ/z10;->Н:Lׅ/z10;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    sget-object v2, Lׅ/z10;->с:Lׅ/mt1;

    .line 31
    .line 32
    iget-boolean v8, v2, Lׅ/hh;->А:Z

    .line 33
    .line 34
    iget-wide v3, p0, Lׅ/hp1;->x:J

    .line 35
    .line 36
    const-wide v5, 0x800000008000000L

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    invoke-static/range {v3 .. v8}, Lׅ/zp1;->d0(JJIZ)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iget-object v3, v1, Lׅ/x10;->e:Lׅ/ci0;

    .line 46
    .line 47
    iget v3, v3, Lׅ/zf0;->А:I

    .line 48
    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    iget v3, p0, Lׅ/hp1;->K:I

    .line 52
    .line 53
    :cond_2
    and-int/lit16 v4, v3, 0x3ff0

    .line 54
    .line 55
    if-nez v4, :cond_3

    .line 56
    .line 57
    or-int/lit8 v3, v3, 0x20

    .line 58
    .line 59
    :cond_3
    iget v4, p0, Lׅ/hp1;->H:I

    .line 60
    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    const v2, -0x3ff00001    # -2.2499998f

    .line 64
    .line 65
    .line 66
    and-int/2addr v4, v2

    .line 67
    :cond_4
    invoke-static {v4}, Ljava/lang/Integer;->bitCount(I)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    new-array v5, v2, [I

    .line 72
    .line 73
    new-array v6, v2, [Ljava/lang/CharSequence;

    .line 74
    .line 75
    invoke-static {v0, v4, v2, v6, v5}, Lׅ/zp1;->e0(ZII[Ljava/lang/CharSequence;[I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v6}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v5}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setValues([I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v3}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValueRaw(I)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Lׅ/pp1;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    iget-object v3, p0, Lׅ/hp1;->X:Lׅ/zp1;

    .line 91
    .line 92
    invoke-direct {v0, v2, v1, v3}, Lׅ/pp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 96
    .line 97
    .line 98
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p1
.end method
