.class public final Lׅ/cb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/x61;
.implements Lׅ/z71;
.implements Lׅ/np;
.implements Lׅ/sb1;


# static fields
.field public static final A:Lׅ/cb0;

.field public static final B:Lׅ/cb0;

.field public static final H:Lׅ/cb0;

.field public static final K:Lׅ/cb0;

.field public static final X:Lׅ/cb0;

.field public static final x:Lׅ/cb0;

.field public static final y:Lׅ/cb0;

.field public static Р:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/cb0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/cb0;->B:Lׅ/cb0;

    .line 7
    .line 8
    new-instance v0, Lׅ/cb0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/cb0;->A:Lׅ/cb0;

    .line 14
    .line 15
    new-instance v0, Lׅ/cb0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/cb0;->X:Lׅ/cb0;

    .line 21
    .line 22
    new-instance v0, Lׅ/cb0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/cb0;->x:Lׅ/cb0;

    .line 28
    .line 29
    new-instance v0, Lׅ/cb0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/cb0;->y:Lׅ/cb0;

    .line 35
    .line 36
    new-instance v0, Lׅ/cb0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/cb0;->K:Lׅ/cb0;

    .line 42
    .line 43
    new-instance v0, Lׅ/cb0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/cb0;->H:Lׅ/cb0;

    .line 49
    .line 50
    return-void
.end method

.method public static final x(Lcom/maxmpz/widget/base/FastTextView;Landroid/database/Cursor;II[ILjava/lang/String;I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->X0:[I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ne p3, p6, :cond_1

    .line 5
    .line 6
    if-nez p5, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, p5}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    :goto_0
    if-eqz p4, :cond_2

    .line 17
    .line 18
    aget p3, p4, p3

    .line 19
    .line 20
    if-eqz p3, :cond_2

    .line 21
    .line 22
    const-string p1, "..."

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/4 p2, 0x0

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/16 p1, 0x8

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public A(Landroid/view/MotionEvent;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public B()V
    .locals 0

    .line 1
    return-void
.end method

.method public X()V
    .locals 0

    .line 1
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lׅ/rv2;

    .line 2
    .line 3
    check-cast p2, Lׅ/b02;

    .line 4
    .line 5
    sget-object v0, Lׅ/hi2;->h:Lׅ/zm0;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, -0x1

    .line 16
    invoke-direct {v0, v3, v3, v1, v2}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lׅ/pe2;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x13

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 39
    .line 40
    .line 41
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public y()V
    .locals 0

    .line 1
    return-void
.end method

.method public А(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public В(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic Х(Lׅ/b22;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    return-void
.end method

.method public у(ILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public х(Landroid/view/MotionEvent;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method
