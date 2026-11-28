.class public final Lׅ/nb1;
.super Lׅ/jr0;
.source "_"

# interfaces
.implements Lׅ/kb1;


# instance fields
.field public A:Z

.field public final B:Ljava/lang/String;

.field public X:Lׅ/jb1;

.field public x:I

.field public final synthetic y:Lׅ/ob1;

.field public final А:Lׅ/kr0;

.field public final В:Ljava/lang/String;

.field public Х:I

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/ob1;Ljava/lang/String;Ljava/lang/String;Lׅ/kr0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/nb1;->y:Lׅ/ob1;

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lׅ/nb1;->х:I

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/nb1;->В:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, Lׅ/nb1;->B:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p4, p0, Lׅ/nb1;->А:Lׅ/kr0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/nb1;->y:Lׅ/ob1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ob1;->К:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/nb1;->B()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/ob1;->K()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final B()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v3, p0, Lׅ/nb1;->x:I

    .line 6
    .line 7
    iget v2, v0, Lׅ/jb1;->A:I

    .line 8
    .line 9
    add-int/lit8 v1, v2, 0x1

    .line 10
    .line 11
    iput v1, v0, Lׅ/jb1;->A:I

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-virtual/range {v0 .. v5}, Lׅ/jb1;->B(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lׅ/nb1;->x:I

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final X()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/nb1;->x(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final x(I)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/nb1;->A:Z

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget v4, p0, Lׅ/nb1;->x:I

    .line 9
    .line 10
    new-instance v6, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v0, "unselectReason"

    .line 16
    .line 17
    invoke-virtual {v6, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    iget v3, v1, Lׅ/jb1;->A:I

    .line 21
    .line 22
    add-int/lit8 p1, v3, 0x1

    .line 23
    .line 24
    iput p1, v1, Lׅ/jb1;->A:I

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v2, 0x6

    .line 28
    invoke-virtual/range {v1 .. v6}, Lׅ/jb1;->B(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final y(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/nb1;->x:I

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lׅ/jb1;->A(II)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget v0, p0, Lׅ/nb1;->Х:I

    .line 12
    .line 13
    add-int/2addr v0, p1

    .line 14
    iput v0, p0, Lׅ/nb1;->Х:I

    .line 15
    .line 16
    return-void
.end method

.method public final А(Lׅ/jb1;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 2
    .line 3
    iget v3, p1, Lׅ/jb1;->х:I

    .line 4
    .line 5
    add-int/lit8 v0, v3, 0x1

    .line 6
    .line 7
    iput v0, p1, Lׅ/jb1;->х:I

    .line 8
    .line 9
    new-instance v5, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "routeId"

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/nb1;->В:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "routeGroupId"

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/nb1;->B:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v5, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "routeControllerOptions"

    .line 29
    .line 30
    iget-object v1, p0, Lׅ/nb1;->А:Lׅ/kr0;

    .line 31
    .line 32
    iget-object v1, v1, Lׅ/kr0;->В:Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-virtual {v5, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 35
    .line 36
    .line 37
    iget v2, p1, Lׅ/jb1;->A:I

    .line 38
    .line 39
    add-int/lit8 v0, v2, 0x1

    .line 40
    .line 41
    iput v0, p1, Lׅ/jb1;->A:I

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v1, 0x3

    .line 45
    move-object v0, p1

    .line 46
    invoke-virtual/range {v0 .. v5}, Lׅ/jb1;->B(IIILandroid/os/Bundle;Landroid/os/Bundle;)Z

    .line 47
    .line 48
    .line 49
    iput v3, p0, Lׅ/nb1;->x:I

    .line 50
    .line 51
    iget-boolean p1, p0, Lׅ/nb1;->A:Z

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0, v3}, Lׅ/jb1;->В(I)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, Lׅ/nb1;->х:I

    .line 59
    .line 60
    if-ltz p1, :cond_0

    .line 61
    .line 62
    iget v1, p0, Lׅ/nb1;->x:I

    .line 63
    .line 64
    invoke-virtual {v0, v1, p1}, Lׅ/jb1;->А(II)V

    .line 65
    .line 66
    .line 67
    const/4 p1, -0x1

    .line 68
    iput p1, p0, Lׅ/nb1;->х:I

    .line 69
    .line 70
    :cond_0
    iget p1, p0, Lׅ/nb1;->Х:I

    .line 71
    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    iget v1, p0, Lׅ/nb1;->x:I

    .line 75
    .line 76
    invoke-virtual {v0, v1, p1}, Lׅ/jb1;->A(II)V

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    iput p1, p0, Lׅ/nb1;->Х:I

    .line 81
    .line 82
    :cond_1
    return-void
.end method

.method public final В()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/nb1;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final Х(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/nb1;->x:I

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lׅ/jb1;->А(II)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput p1, p0, Lׅ/nb1;->х:I

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lׅ/nb1;->Х:I

    .line 15
    .line 16
    return-void
.end method

.method public final х()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/nb1;->A:Z

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/nb1;->X:Lׅ/jb1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v1, p0, Lׅ/nb1;->x:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lׅ/jb1;->В(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
