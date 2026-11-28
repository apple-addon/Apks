.class public abstract Lׅ/fy;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Ljava/lang/Object;

.field public final А:Ljava/lang/Object;

.field public В:I


# direct methods
.method public constructor <init>(Lׅ/jy;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lׅ/fy;->В:I

    .line 7
    new-instance v0, Lׅ/rr;

    invoke-direct {v0}, Lׅ/rr;-><init>()V

    iput-object v0, p0, Lׅ/fy;->А:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lׅ/fy;->B:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/za1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x80000000

    .line 2
    iput v0, p0, Lׅ/fy;->В:I

    .line 3
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lׅ/fy;->А:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lׅ/fy;->B:Ljava/lang/Object;

    return-void
.end method

.method public static В(Lׅ/za1;I)Lׅ/fy;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Lׅ/hz0;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, p0, v0}, Lׅ/hz0;-><init>(Lׅ/za1;I)V

    .line 10
    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string p1, "invalid orientation"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :cond_1
    new-instance p1, Lׅ/hz0;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p1, p0, v0}, Lׅ/hz0;-><init>(Lׅ/za1;I)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method


# virtual methods
.method public abstract A(Landroid/view/View;)I
.end method

.method public abstract B(Landroid/view/View;)I
.end method

.method public abstract H(Landroid/view/View;)I
.end method

.method public abstract K()I
.end method

.method public abstract X()I
.end method

.method public abstract x()I
.end method

.method public abstract y()I
.end method

.method public abstract А(Landroid/view/View;)I
.end method

.method public abstract К()I
.end method

.method public abstract Н(Landroid/view/View;)I
.end method

.method public abstract Р(I)V
.end method

.method public abstract Х()I
.end method

.method public abstract у()I
.end method

.method public abstract х(Landroid/view/View;)I
.end method
