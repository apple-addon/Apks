.class public Lcom/maxmpz/audioplayer/preference/PowerampLogoPreference;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Lׅ/o71;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const p1, 0x7f04011f

    .line 2
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    const/4 p1, 0x0

    .line 3
    invoke-static {p0, p1}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, 0x7f04011f

    .line 5
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    const/4 p1, 0x0

    .line 6
    invoke-static {p0, p1}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    return-void
.end method


# virtual methods
.method public onBindView(Landroid/view/View;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingSuperCall"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    const v0, 0x7f0d01de

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/ImageView;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0102e2

    .line 23
    .line 24
    .line 25
    invoke-static {v2, v3}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const v0, 0x7f0d02f4

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const v1, 0x7f0803f2

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    const v0, 0x7f0d02f7

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/maxmpz/audioplayer/preference/PreferenceMilkViewWrapper;

    .line 61
    .line 62
    iput-object p0, p1, Lcom/maxmpz/audioplayer/preference/PreferenceMilkViewWrapper;->B:Lcom/maxmpz/audioplayer/preference/PowerampLogoPreference;

    .line 63
    .line 64
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public onWrapperAttached(Lcom/maxmpz/audioplayer/preference/PreferenceMilkViewWrapper;Lׅ/iu0;)V
    .locals 0

    .line 1
    return-void
.end method
