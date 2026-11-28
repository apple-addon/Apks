.class public final synthetic Lׅ/rp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic A:Lׅ/zp1;

.field public final synthetic B:Lׅ/ni;

.field public final synthetic А:Z

.field public final synthetic В:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lׅ/ni;ZLׅ/zp1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rp1;->В:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/rp1;->B:Lׅ/ni;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/rp1;->А:Z

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/rp1;->A:Lׅ/zp1;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    move-object v0, p2

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/rp1;->В:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1

    .line 29
    :cond_1
    :goto_0
    iget-object v1, p0, Lׅ/rp1;->B:Lׅ/ni;

    .line 30
    .line 31
    invoke-interface {v1, v0}, Lkotlin/reflect/KMutableProperty0;->set(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-boolean v0, p0, Lׅ/rp1;->А:Z

    .line 35
    .line 36
    iget-object v1, p0, Lׅ/rp1;->A:Lׅ/zp1;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v0, v1, Lׅ/zp1;->Y:Lׅ/jp1;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    iget-object v0, v1, Lׅ/zp1;->a0:Lׅ/jp1;

    .line 44
    .line 45
    :goto_1
    invoke-interface {v0, p1, p2}, Landroid/preference/Preference$OnPreferenceChangeListener;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    return v2
.end method
