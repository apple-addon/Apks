.class public abstract Lcom/maxmpz/audioplayer/preference/PrefBase;
.super Landroid/preference/Preference;
.source "_"

# interfaces
.implements Lׅ/m2;
.implements Lׅ/gv;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic K:[Lkotlin/reflect/KProperty;


# instance fields
.field public final A:Lׅ/ls0;

.field public final B:Z

.field public X:Landroid/preference/PreferenceGroup;

.field public x:Z

.field public y:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    .line 2
    .line 3
    const-string v1, "target"

    .line 4
    .line 5
    const-string v2, "getTarget()Ljava/lang/String;"

    .line 6
    .line 7
    const-class v3, Lcom/maxmpz/audioplayer/preference/PrefBase;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Lkotlin/jvm/internal/MutablePropertyReference1Impl;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Lkotlin/reflect/KProperty;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v0, v1, v2

    .line 17
    .line 18
    sput-object v1, Lcom/maxmpz/audioplayer/preference/PrefBase;->K:[Lkotlin/reflect/KProperty;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-boolean p3, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->B:Z

    .line 2
    new-instance p1, Lׅ/ls0;

    invoke-direct {p1, p0}, Lׅ/ls0;-><init>(Landroid/preference/Preference;)V

    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->A:Lׅ/ls0;

    .line 3
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/PrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    return-void
.end method


# virtual methods
.method public B()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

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

.method public final getParentGroup()Landroid/preference/PreferenceGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->X:Landroid/preference/PreferenceGroup;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTarget()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/preference/PrefBase;->K:[Lkotlin/reflect/KProperty;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->A:Lׅ/ls0;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/lang/String;

    .line 11
    .line 12
    return-object v0
.end method

.method public onActivityDestroy()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 10
    .line 11
    :cond_0
    return-void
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

.method public onAttachedToActivity()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/preference/Preference;->onAttachedToActivity()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onParentChanged(Landroid/preference/Preference;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/preference/Preference;->onParentChanged(Landroid/preference/Preference;Z)V

    .line 2
    .line 3
    .line 4
    instance-of p2, p1, Landroid/preference/PreferenceGroup;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Landroid/preference/PreferenceGroup;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->X:Landroid/preference/PreferenceGroup;

    .line 13
    .line 14
    return-void
.end method

.method public final onPrepareForRemoval()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->x:Z

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->onPrepareForRemoval()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->X:Landroid/preference/PreferenceGroup;

    .line 16
    .line 17
    return-void
.end method

.method public final removePreference()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->X:Landroid/preference/PreferenceGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setTarget(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/preference/PrefBase;->K:[Lkotlin/reflect/KProperty;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->A:Lׅ/ls0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/ls0;->V(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public В()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f0d04a6

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
