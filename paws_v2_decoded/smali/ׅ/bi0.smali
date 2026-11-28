.class public final Lׅ/bi0;
.super Lׅ/ce;
.source "_"

# interfaces
.implements Lׅ/ei0;
.implements Lׅ/wk1;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:[I

.field public А:[I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;[I)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Lׅ/ce;-><init>(Lׅ/y10;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lׅ/bi0;->B:[I

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    new-instance p2, Lׅ/О;

    .line 9
    .line 10
    const/16 p4, 0x10

    .line 11
    .line 12
    invoke-direct {p2, p4, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance p4, Lׅ/pi;

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-direct {p4, p0, v0, p3}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, p2, p4}, Lׅ/l30;->В(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, [I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p4}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, [I

    .line 33
    .line 34
    :goto_0
    iput-object p2, p0, Lׅ/bi0;->А:[I

    .line 35
    .line 36
    iput-object p1, p0, Lׅ/bi0;->A:Ljava/lang/String;

    .line 37
    .line 38
    return-void
.end method

.method public static у(Lׅ/bi0;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lׅ/bi0;->B:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, [I

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public final getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi0;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/bi0;->А:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lׅ/bi0;->B:[I

    .line 12
    .line 13
    invoke-static {v1}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, " value="

    .line 18
    .line 19
    const-string v3, " defVal="

    .line 20
    .line 21
    const-string v4, "KeyedIntArrayPref key="

    .line 22
    .line 23
    iget-object v5, p0, Lׅ/bi0;->A:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v4, v5, v2, v0, v3}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi0;->А:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public final y()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi0;->B:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, v0}, Lׅ/bi0;->К([I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final А(Lׅ/iv0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/bi0;->А:[I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    invoke-virtual {p1, v1}, Lׅ/iv0;->A(I)V

    .line 7
    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    aget v3, v0, v2

    .line 14
    .line 15
    invoke-virtual {p1, v3}, Lׅ/iv0;->A(I)V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    const/4 v0, -0x1

    .line 23
    invoke-virtual {p1, v0}, Lׅ/iv0;->A(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final К([I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bi0;->А:[I

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/bi0;->А:[I

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/y10;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/y10;->А()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, [I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, [I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/bi0;->К([I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
