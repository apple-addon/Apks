.class public final Lׅ/tn2;
.super Lׅ/in2;
.source "_"


# instance fields
.field public final synthetic y:Lׅ/un2;


# direct methods
.method public constructor <init>(Lׅ/un2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/tn2;->y:Lׅ/un2;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lׅ/fe2;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/tn2;->y:Lׅ/un2;

    .line 2
    .line 3
    iget v1, v0, Lׅ/un2;->Р:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Lׅ/lz1;->K(II)V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, Lׅ/un2;->H:[Ljava/lang/Object;

    .line 9
    .line 10
    add-int/2addr p1, p1

    .line 11
    aget-object v1, v0, p1

    .line 12
    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    aget-object p1, v0, p1

    .line 16
    .line 17
    new-instance v0, Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 18
    .line 19
    invoke-direct {v0, v1, p1}, Ljava/util/AbstractMap$SimpleImmutableEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/tn2;->y:Lׅ/un2;

    .line 2
    .line 3
    iget v0, v0, Lׅ/un2;->Р:I

    .line 4
    .line 5
    return v0
.end method
