.class public final Lׅ/w20;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:I

.field public final X:Z

.field public x:I

.field public final y:I

.field public final А:I

.field public final В:Ljava/lang/String;

.field public final Х:Z

.field public final х:Z


# direct methods
.method public synthetic constructor <init>(Lׅ/s;Ljava/lang/String;IIZZI)V
    .locals 11

    and-int/lit8 v0, p7, 0x10

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    const/4 v8, 0x0

    goto :goto_0

    :cond_0
    const/4 v8, 0x1

    :goto_0
    and-int/lit8 v0, p7, 0x40

    if-eqz v0, :cond_1

    const/4 v10, 0x1

    goto :goto_1

    :cond_1
    move/from16 v10, p6

    :goto_1
    const/4 v7, 0x1

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move v6, p4

    move/from16 v9, p5

    .line 1
    invoke-direct/range {v2 .. v10}, Lׅ/w20;-><init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V

    return-void
.end method

.method public constructor <init>(Lׅ/s;Ljava/lang/String;IIZZZZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lׅ/w20;->В:Ljava/lang/String;

    .line 4
    iput p3, p0, Lׅ/w20;->B:I

    .line 5
    iput p4, p0, Lׅ/w20;->А:I

    .line 6
    iput-boolean p5, p0, Lׅ/w20;->A:Z

    .line 7
    iput-boolean p6, p0, Lׅ/w20;->х:Z

    .line 8
    iput-boolean p7, p0, Lׅ/w20;->Х:Z

    .line 9
    iput-boolean p8, p0, Lׅ/w20;->X:Z

    .line 10
    iget-object p1, p1, Lׅ/s;->A:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p2

    iput p2, p0, Lׅ/w20;->y:I

    if-eqz p8, :cond_0

    .line 12
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/w20;->x:I

    .line 2
    .line 3
    if-lez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iput-boolean p1, p0, Lׅ/w20;->A:Z

    .line 9
    .line 10
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/w20;->A:Z

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lׅ/w20;->В:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, "="

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/w20;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/w20;->A:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method
