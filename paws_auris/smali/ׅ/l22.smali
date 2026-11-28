.class public final Lׅ/l22;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n22;
.implements Lׅ/d40;
.implements Lׅ/ed1;


# static fields
.field public static y:Lׅ/l22;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, Lׅ/l22;->B:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lׅ/l22;->A:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lׅ/l22;->X:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/location/LocationManager;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Lׅ/l22;->B:I

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    new-instance v0, Lׅ/j42;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 19
    iput-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 20
    iput-object p2, p0, Lׅ/l22;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/l22;->B:I

    iput-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/l22;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/l22;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    const/16 v0, 0x8

    iput v0, p0, Lׅ/l22;->B:I

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lׅ/vb1;

    const/16 v1, 0x17

    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/vb1;-><init>(IZ)V

    .line 13
    iput-object v0, p0, Lׅ/l22;->X:Ljava/lang/Object;

    iput-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 14
    iput-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/a81;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/l22;->B:I

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 22
    new-instance p1, Landroid/graphics/PointF;

    invoke-direct {p1}, Landroid/graphics/PointF;-><init>()V

    iput-object p1, p0, Lׅ/l22;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/cd1;Lׅ/rm0;[Lcom/google/android/gms/common/Feature;I)V
    .locals 0

    const/4 p4, 0x5

    iput p4, p0, Lׅ/l22;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lׅ/l22;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/l22;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/hd1;)V
    .locals 4

    const/4 v0, 0x7

    iput v0, p0, Lׅ/l22;->B:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/l22;->x:Ljava/lang/Object;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    sget-object v0, Lׅ/xj;->B:Ljava/util/Random;

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    const-wide/32 v2, 0xffff

    and-long/2addr v0, v2

    const-wide/16 v2, 0x2710

    mul-long v0, v0, v2

    .line 10
    invoke-direct {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p1, p0, Lׅ/l22;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v0, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p3, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p3, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p3, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public C(FFFFLandroid/graphics/PointF;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/a81;

    .line 4
    .line 5
    instance-of p2, p1, Landroid/view/View;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, Lׅ/km0;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    check-cast p1, Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-float p1, p1

    .line 23
    iget p4, p5, Landroid/graphics/PointF;->x:F

    .line 24
    .line 25
    sub-float p4, p3, p4

    .line 26
    .line 27
    iget-object p5, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p5, Landroid/graphics/PointF;

    .line 30
    .line 31
    iget p5, p5, Landroid/graphics/PointF;->x:F

    .line 32
    .line 33
    sub-float/2addr p3, p5

    .line 34
    div-float/2addr p4, p1

    .line 35
    div-float/2addr p3, p1

    .line 36
    iget-boolean p1, p2, Lׅ/km0;->B:Z

    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2, p4}, Lׅ/km0;->О(F)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p2, p4, p3}, Lׅ/km0;->p(FF)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/ui2;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lcom/google/android/gms/cast/LaunchOptions;

    .line 12
    .line 13
    check-cast p1, Lׅ/ew2;

    .line 14
    .line 15
    check-cast p2, Lׅ/xz1;

    .line 16
    .line 17
    sget-object v3, Lׅ/ui2;->h:Lׅ/sn0;

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/ui2;->Н()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const-string v4, "Not connected to device"

    .line 24
    .line 25
    invoke-static {v4, v3}, Lׅ/uh;->Р(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    iget-object v3, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 29
    .line 30
    sget-object v3, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 31
    .line 32
    new-instance v3, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, -0x1

    .line 37
    invoke-direct {v3, v6, v6, v4, v5}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lׅ/df2;

    .line 45
    .line 46
    invoke-static {v3}, Lcom/google/android/gms/common/api/ApiMetadata;->у(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v4, v2}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v4, v3}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 61
    .line 62
    .line 63
    const/16 v1, 0xd

    .line 64
    .line 65
    invoke-virtual {p1, v1, v4}, Lׅ/vc2;->h0(ILandroid/os/Parcel;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, v0, Lׅ/ui2;->p:Ljava/lang/Object;

    .line 69
    .line 70
    monitor-enter p1

    .line 71
    :try_start_0
    iget-object v1, v0, Lׅ/ui2;->Р:Lׅ/xz1;

    .line 72
    .line 73
    if-eqz v1, :cond_0

    .line 74
    .line 75
    const/16 v1, 0x9ad

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lׅ/ui2;->x(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception p2

    .line 82
    goto :goto_1

    .line 83
    :cond_0
    :goto_0
    iput-object p2, v0, Lׅ/ui2;->Р:Lׅ/xz1;

    .line 84
    .line 85
    monitor-exit p1

    .line 86
    return-void

    .line 87
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    throw p2
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/km0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/km0;->А()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v1, Lׅ/kc0;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v2, Lׅ/sc0;

    .line 7
    .line 8
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/dn;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/dn;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, Lׅ/eo1;

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/f22;

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/f22;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v4, v0

    .line 31
    check-cast v4, Lׅ/m52;

    .line 32
    .line 33
    iget-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lׅ/s11;

    .line 36
    .line 37
    invoke-virtual {v0}, Lׅ/s11;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v5, v0

    .line 42
    check-cast v5, Lׅ/s11;

    .line 43
    .line 44
    new-instance v0, Lׅ/d42;

    .line 45
    .line 46
    invoke-direct/range {v0 .. v5}, Lׅ/d42;-><init>(Lׅ/om;Lׅ/om;Lׅ/eo1;Lׅ/m52;Lׅ/s11;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/l22;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const/16 v1, 0x20

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v1, 0x7b

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Lׅ/vb1;

    .line 33
    .line 34
    iget-object v1, v1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lׅ/vb1;

    .line 37
    .line 38
    const-string v2, ""

    .line 39
    .line 40
    :goto_0
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v3, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    const/4 v2, 0x1

    .line 60
    new-array v4, v2, [Ljava/lang/Object;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    aput-object v3, v4, v5

    .line 64
    .line 65
    invoke-static {v4}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    add-int/lit8 v4, v4, -0x1

    .line 74
    .line 75
    invoke-virtual {v0, v3, v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    :goto_1
    iget-object v1, v1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, Lׅ/vb1;

    .line 85
    .line 86
    const-string v2, ", "

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const/16 v1, 0x7d

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    return-object v0

    .line 99
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public В(Ljava/lang/String;Lׅ/v00;Lׅ/m32;)Lׅ/dn;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/Set;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v2, Lׅ/dn;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 14
    .line 15
    move-object v3, v0

    .line 16
    check-cast v3, Lׅ/ob;

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v7, v0

    .line 21
    check-cast v7, Lׅ/d42;

    .line 22
    .line 23
    move-object v4, p1

    .line 24
    move-object v5, p2

    .line 25
    move-object v6, p3

    .line 26
    invoke-direct/range {v2 .. v7}, Lׅ/dn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v2

    .line 30
    :cond_0
    move-object v5, p2

    .line 31
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const/4 p2, 0x2

    .line 34
    new-array p2, p2, [Ljava/lang/Object;

    .line 35
    .line 36
    const/4 p3, 0x0

    .line 37
    aput-object v5, p2, p3

    .line 38
    .line 39
    const/4 p3, 0x1

    .line 40
    aput-object v0, p2, p3

    .line 41
    .line 42
    const-string p3, "%s is not supported byt this factory. Supported encodings are: %s."

    .line 43
    .line 44
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public О(FFFFLandroid/graphics/PointF;FF)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/a81;

    .line 4
    .line 5
    instance-of p2, p1, Landroid/view/View;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object p2, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, Lׅ/km0;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Lׅ/km0;->А()V

    .line 18
    .line 19
    .line 20
    :cond_1
    const/4 p2, 0x0

    .line 21
    iput-object p2, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    const/4 p4, 0x1

    .line 25
    cmpg-float p2, p6, p2

    .line 26
    .line 27
    if-gez p2, :cond_2

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 p2, 0x0

    .line 32
    :goto_0
    check-cast p1, Lcom/auris/widget/list/PowerList;

    .line 33
    .line 34
    const-class p6, Lׅ/y71;

    .line 35
    .line 36
    invoke-virtual {p1, p6, p2}, Lcom/auris/widget/list/PowerList;->d0(Ljava/lang/Class;Z)Lׅ/km0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    iget-object p1, p0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Landroid/graphics/PointF;

    .line 47
    .line 48
    invoke-virtual {p1, p5}, Landroid/graphics/PointF;->set(Landroid/graphics/PointF;)V

    .line 49
    .line 50
    .line 51
    return p4

    .line 52
    :cond_3
    :goto_1
    return p3
.end method

.method public Р(FF)V
    .locals 2

    .line 1
    iget-object p2, p0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lׅ/a81;

    .line 4
    .line 5
    instance-of v0, p2, Landroid/view/View;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p2, Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    int-to-float p2, p2

    .line 17
    iget-object v0, p0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/km0;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    neg-float p1, p1

    .line 24
    div-float p2, p1, p2

    .line 25
    .line 26
    iget-boolean v1, v0, Lׅ/km0;->B:Z

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lׅ/km0;->у(FF)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0}, Lׅ/km0;->Х()V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    return-void
.end method
