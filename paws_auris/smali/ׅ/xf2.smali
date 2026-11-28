.class public final Lׅ/xf2;
.super Lׅ/qf2;
.source "_"


# static fields
.field public static final H:Lׅ/xf2;


# instance fields
.field public final transient K:I

.field public final transient y:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/xf2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/xf2;-><init>(I[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/xf2;->H:Lׅ/xf2;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(I[Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/te2;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lׅ/xf2;->y:[Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lׅ/xf2;->K:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/xf2;->y:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final X([Ljava/lang/Object;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/xf2;->y:[Ljava/lang/Object;

    .line 3
    .line 4
    iget v2, p0, Lׅ/xf2;->K:I

    .line 5
    .line 6
    invoke-static {v1, v0, p1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 7
    .line 8
    .line 9
    return v2
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xf2;->K:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/u12;->К(II)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xf2;->y:[Ljava/lang/Object;

    .line 7
    .line 8
    aget-object p1, v0, p1

    .line 9
    .line 10
    return-object p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xf2;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/xf2;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public final х()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
