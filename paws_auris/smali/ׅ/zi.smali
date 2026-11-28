.class public final Lׅ/zi;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Ljava/lang/Object;

.field public final X:Ljava/lang/Object;

.field public final x:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public final В:Ljava/lang/Object;

.field public final Х:Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    const-class v0, Lcom/google/android/material/datepicker/H;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f010b3c

    .line 15
    invoke-static {v1, p1, v0}, Lׅ/uh;->b0(ILandroid/content/Context;Ljava/lang/String;)I

    move-result v0

    .line 16
    sget-object v1, Lׅ/va1;->P:[I

    .line 17
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v1, 0x3

    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 19
    invoke-static {p1, v1}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v1

    iput-object v1, p0, Lׅ/zi;->В:Ljava/lang/Object;

    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 21
    invoke-static {p1, v1}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v1

    iput-object v1, p0, Lׅ/zi;->X:Ljava/lang/Object;

    const/4 v1, 0x2

    .line 22
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 23
    invoke-static {p1, v1}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v1

    iput-object v1, p0, Lׅ/zi;->B:Ljava/lang/Object;

    const/4 v1, 0x4

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    .line 25
    invoke-static {p1, v1}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v1

    iput-object v1, p0, Lׅ/zi;->А:Ljava/lang/Object;

    const/4 v1, 0x6

    .line 26
    invoke-static {v1, p1, v0}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    move-result-object v1

    const/16 v3, 0x8

    .line 27
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    .line 28
    invoke-static {p1, v3}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v3

    iput-object v3, p0, Lׅ/zi;->A:Ljava/lang/Object;

    const/4 v3, 0x7

    .line 29
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    .line 30
    invoke-static {p1, v3}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object v3

    iput-object v3, p0, Lׅ/zi;->х:Ljava/lang/Object;

    const/16 v3, 0x9

    .line 31
    invoke-virtual {v0, v3, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    .line 32
    invoke-static {p1, v2}, Lׅ/e3;->х(Landroid/content/Context;I)Lׅ/e3;

    move-result-object p1

    iput-object p1, p0, Lׅ/zi;->Х:Ljava/lang/Object;

    .line 33
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lׅ/zi;->x:Ljava/lang/Object;

    .line 34
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 35
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/n;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x100

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lׅ/zi;->A:Ljava/lang/Object;

    .line 3
    new-instance v0, Landroid/database/CharArrayBuffer;

    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    iput-object v0, p0, Lׅ/zi;->х:Ljava/lang/Object;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/zi;->А:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Lׅ/zi;->В:Ljava/lang/Object;

    .line 6
    const-string p2, "__RestProvider"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/auris/audioplayer/rest/RestProvider;

    iput-object p2, p0, Lׅ/zi;->B:Ljava/lang/Object;

    .line 7
    new-instance p2, Lׅ/oa0;

    const/4 v0, 0x1

    .line 8
    invoke-direct {p2, p1, v0}, Lׅ/oa0;-><init>(Landroid/content/Context;Z)V

    .line 9
    iput-object p2, p0, Lׅ/zi;->X:Ljava/lang/Object;

    .line 10
    new-instance p2, Lׅ/sl1;

    invoke-direct {p2}, Lׅ/sl1;-><init>()V

    iput-object p2, p0, Lׅ/zi;->x:Ljava/lang/Object;

    .line 11
    new-instance v0, Lׅ/h12;

    invoke-direct {v0, p1, p2}, Lׅ/h12;-><init>(Landroid/content/Context;Lׅ/sl1;)V

    iput-object v0, p0, Lׅ/zi;->Х:Ljava/lang/Object;

    return-void
.end method
