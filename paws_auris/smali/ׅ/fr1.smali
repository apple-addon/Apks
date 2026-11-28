.class public final synthetic Lׅ/fr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/j30;

.field public final synthetic А:Lׅ/nr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILׅ/j30;Lׅ/nr1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/fr1;->В:I

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/fr1;->B:Lׅ/j30;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/fr1;->А:Lׅ/nr1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 v0, 0x1

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    iget p2, p0, Lׅ/fr1;->В:I

    .line 16
    .line 17
    const v1, 0x3ff03ff0

    .line 18
    .line 19
    .line 20
    and-int v2, p2, v1

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    const/4 p2, -0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    :goto_0
    shl-int p2, v0, p2

    .line 31
    .line 32
    and-int/2addr p2, v1

    .line 33
    invoke-static {p2}, Lׅ/u31;->j(I)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    :cond_1
    iget-object v1, p0, Lׅ/fr1;->B:Lׅ/j30;

    .line 38
    .line 39
    iget-object v1, v1, Lׅ/j30;->i:Lׅ/ti0;

    .line 40
    .line 41
    invoke-virtual {v1, p2}, Lׅ/qg0;->у(I)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lׅ/fr1;->А:Lׅ/nr1;

    .line 45
    .line 46
    iget-object v1, v1, Lׅ/nr1;->V:Lׅ/yq1;

    .line 47
    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {v1, p1, p2}, Lׅ/yq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return v0
.end method
