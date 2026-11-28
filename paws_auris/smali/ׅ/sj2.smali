.class public final Lׅ/sj2;
.super Lׅ/zi2;
.source "_"


# instance fields
.field public final transient X:[Ljava/lang/Object;

.field public final transient x:I

.field public final transient y:I


# direct methods
.method public constructor <init>(II[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/sj2;->X:[Ljava/lang/Object;

    .line 5
    .line 6
    iput p1, p0, Lׅ/sj2;->x:I

    .line 7
    .line 8
    iput p2, p0, Lׅ/sj2;->y:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sj2;->y:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/v80;->Х(II)V

    .line 4
    .line 5
    .line 6
    add-int/2addr p1, p1

    .line 7
    iget v0, p0, Lׅ/sj2;->x:I

    .line 8
    .line 9
    add-int/2addr p1, v0

    .line 10
    iget-object v0, p0, Lׅ/sj2;->X:[Ljava/lang/Object;

    .line 11
    .line 12
    aget-object p1, v0, p1

    .line 13
    .line 14
    return-object p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sj2;->y:I

    .line 2
    .line 3
    return v0
.end method

.method public final Х()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
