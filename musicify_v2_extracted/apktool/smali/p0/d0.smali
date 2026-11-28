.class public final Lp0/d0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:Lp0/D;

.field public final c:Lp0/B;


# direct methods
.method public constructor <init>(ZLp0/D;Lp0/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lp0/d0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lp0/d0;->b:Lp0/D;

    .line 7
    .line 8
    iput-object p3, p0, Lp0/d0;->c:Lp0/B;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lp0/n;
    .locals 1

    .line 1
    iget-object p0, p0, Lp0/d0;->c:Lp0/B;

    .line 2
    .line 3
    iget v0, p0, Lp0/B;->a:I

    .line 4
    .line 5
    iget p0, p0, Lp0/B;->b:I

    .line 6
    .line 7
    if-ge v0, p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lp0/n;->NOT_CROSSED:Lp0/n;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    if-le v0, p0, :cond_1

    .line 13
    .line 14
    sget-object p0, Lp0/n;->CROSSED:Lp0/n;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    sget-object p0, Lp0/n;->COLLAPSED:Lp0/n;

    .line 18
    .line 19
    return-object p0
.end method

.method public final b(Lp0/d0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lp0/d0;->b:Lp0/D;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lp0/d0;->a:Z

    .line 8
    .line 9
    iget-boolean v1, p1, Lp0/d0;->a:Z

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, Lp0/d0;->c:Lp0/B;

    .line 14
    .line 15
    iget-object p1, p1, Lp0/d0;->c:Lp0/B;

    .line 16
    .line 17
    iget v0, p0, Lp0/B;->a:I

    .line 18
    .line 19
    iget v1, p1, Lp0/B;->a:I

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    iget p0, p0, Lp0/B;->b:I

    .line 24
    .line 25
    iget p1, p1, Lp0/B;->b:I

    .line 26
    .line 27
    if-eq p0, p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SingleSelectionLayout(isStartHandle="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lp0/d0;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", crossed="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lp0/d0;->a()Lp0/n;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ", info=\n\t"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lp0/d0;->c:Lp0/B;

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const/16 p0, 0x29

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
