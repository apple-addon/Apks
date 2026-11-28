.class public Lcom/maxmpz/audioplayer/preference/RedirectPreference;
.super Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.source "_"


# instance fields
.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setDependencyRaw(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/RedirectPreference;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public В()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RedirectPreference;->h:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setDependency(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
