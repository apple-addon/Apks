.class public final synthetic Lׅ/mp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/ni;

.field public final synthetic B:Z

.field public final synthetic X:Lׅ/xp1;

.field public final synthetic x:Lׅ/zp1;


# direct methods
.method public synthetic constructor <init>(ZLׅ/ni;Lׅ/xp1;Lׅ/zp1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/mp1;->B:Z

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/mp1;->A:Lׅ/ni;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/mp1;->X:Lׅ/xp1;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/mp1;->x:Lׅ/zp1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 2
    .line 3
    iget-boolean v0, p0, Lׅ/mp1;->B:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/mp1;->A:Lׅ/ni;

    .line 9
    .line 10
    invoke-interface {v0}, Lkotlin/reflect/KProperty0;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {p1, v2}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIntValue(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lׅ/op1;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    iget-object v3, p0, Lׅ/mp1;->X:Lׅ/xp1;

    .line 30
    .line 31
    iget-object v4, p0, Lׅ/mp1;->x:Lׅ/zp1;

    .line 32
    .line 33
    invoke-direct {v1, v3, v4, v0, v2}, Lׅ/op1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 45
    .line 46
    .line 47
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p1
.end method
