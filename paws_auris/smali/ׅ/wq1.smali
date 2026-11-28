.class public final synthetic Lׅ/wq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lkotlin/jvm/functions/Function1;

.field public final synthetic B:Z

.field public final synthetic H:Lׅ/nr1;

.field public final synthetic K:Z

.field public final synthetic X:Lׅ/ni;

.field public final synthetic x:Z

.field public final synthetic y:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function1;Lׅ/ni;ZLkotlin/jvm/functions/Function1;ZLׅ/nr1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/wq1;->B:Z

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/wq1;->A:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/wq1;->X:Lׅ/ni;

    .line 9
    .line 10
    iput-boolean p4, p0, Lׅ/wq1;->x:Z

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/wq1;->y:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    iput-boolean p6, p0, Lׅ/wq1;->K:Z

    .line 15
    .line 16
    iput-object p7, p0, Lׅ/wq1;->H:Lׅ/nr1;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Landroid/preference/TwoStatePreference;

    .line 2
    .line 3
    iget-boolean v0, p0, Lׅ/wq1;->B:Z

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/wq1;->A:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/wq1;->X:Lׅ/ni;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v2}, Lkotlin/reflect/KProperty0;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    check-cast v0, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p1, v0}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 32
    .line 33
    .line 34
    new-instance v0, Lׅ/er1;

    .line 35
    .line 36
    iget-object v1, p0, Lׅ/wq1;->y:Lkotlin/jvm/functions/Function1;

    .line 37
    .line 38
    iget-boolean v3, p0, Lׅ/wq1;->K:Z

    .line 39
    .line 40
    iget-object v4, p0, Lׅ/wq1;->H:Lׅ/nr1;

    .line 41
    .line 42
    invoke-direct {v0, v1, v2, v3, v4}, Lׅ/er1;-><init>(Lkotlin/jvm/functions/Function1;Lׅ/ni;ZLׅ/nr1;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {p1, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 54
    .line 55
    .line 56
    iget-boolean v0, p0, Lׅ/wq1;->x:Z

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p1, v3}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-interface {v2}, Lkotlin/reflect/KProperty0;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :cond_3
    check-cast v0, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-virtual {p1, v0}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 81
    .line 82
    .line 83
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p1
.end method
