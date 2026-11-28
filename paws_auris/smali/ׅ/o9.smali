.class public final Lׅ/o9;
.super Lׅ/kc;
.source "_"

# interfaces
.implements Lׅ/d31;


# instance fields
.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;III)V
    .locals 0

    .line 2
    iput p6, p0, Lׅ/o9;->k:I

    invoke-direct/range {p0 .. p5}, Lׅ/kc;-><init>(Lׅ/h31;Lׅ/tj1;Lׅ/w21;II)V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/pd;IZI)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/o9;->k:I

    invoke-direct {p0, p1, p2, p3}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    return-void
.end method


# virtual methods
.method public D0([Ljava/lang/String;)I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/o9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/pd;->D0([Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 14
    .line 15
    const-string v1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestComposers"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Lׅ/hf1;

    .line 21
    .line 22
    sget-object v0, Lׅ/m30;->Q:Lׅ/ti0;

    .line 23
    .line 24
    iget v0, v0, Lׅ/qg0;->А:I

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    sget-object v0, Lׅ/m30;->О:Lׅ/xu1;

    .line 29
    .line 30
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const-string v0, "SUBSTR(composer_sort,1,1) AS _composer_sort_az"

    .line 37
    .line 38
    const/4 v1, 0x4

    .line 39
    aput-object v0, p1, v1

    .line 40
    .line 41
    const/4 p1, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p1, -0x1

    .line 44
    :goto_0
    return p1

    .line 45
    :pswitch_1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 46
    .line 47
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 48
    .line 49
    const-string v1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestArtistsBase"

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v0, Lׅ/cf1;

    .line 55
    .line 56
    invoke-interface {v0}, Lׅ/rh1;->b()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    sget-object v1, Lׅ/m30;->О:Lׅ/xu1;

    .line 63
    .line 64
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 65
    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    const/4 p1, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    invoke-virtual {v0}, Lׅ/cf1;->Z0()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/4 v1, 0x4

    .line 75
    aput-object v0, p1, v1

    .line 76
    .line 77
    const/4 p1, 0x4

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const/4 p1, -0x1

    .line 80
    :goto_1
    return p1

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d0(Lׅ/x61;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/o9;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    check-cast p2, Lcom/auris/widget/base/FastLayout;

    .line 8
    .line 9
    const p1, 0x7f0d0372

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/o9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/o9;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, p0, p1, p2, v1}, Lׅ/o9;-><init>(Lׅ/pd;IZI)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :pswitch_0
    new-instance v0, Lׅ/o9;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {v0, p0, p1, p2, v1}, Lׅ/o9;-><init>(Lׅ/pd;IZI)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_1
    new-instance v0, Lׅ/o9;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, p1, p2, v1}, Lׅ/o9;-><init>(Lׅ/pd;IZI)V

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public t()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/o9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/sd;->t()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0

    .line 11
    :pswitch_0
    const v0, 0x7f0400b9

    .line 12
    .line 13
    .line 14
    return v0

    .line 15
    :pswitch_1
    const v0, 0x7f0400b9

    .line 16
    .line 17
    .line 18
    return v0

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Н(I)Lׅ/em0;
    .locals 9

    .line 1
    iget v0, p0, Lׅ/o9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lׅ/kc;->S0(I)[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v1, Lׅ/jc;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 14
    .line 15
    iget-object v3, v0, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 18
    .line 19
    invoke-interface {v0}, Lׅ/h31;->B0()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {p0, v2}, Lׅ/pd;->D0([Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    const/4 v4, 0x1

    .line 28
    move v5, p1

    .line 29
    invoke-direct/range {v1 .. v7}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    return-object v1

    .line 33
    :pswitch_0
    move v6, p1

    .line 34
    const/4 p1, 0x1

    .line 35
    invoke-virtual {p0, p1}, Lׅ/kc;->S0(I)[Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    new-instance v2, Lׅ/jc;

    .line 40
    .line 41
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 42
    .line 43
    iget-object v4, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 44
    .line 45
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 46
    .line 47
    invoke-interface {p1}, Lׅ/h31;->B0()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {p0, v3}, Lׅ/o9;->D0([Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    const/4 v5, 0x1

    .line 56
    invoke-direct/range {v2 .. v8}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    return-object v2

    .line 60
    :pswitch_1
    move v6, p1

    .line 61
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 62
    .line 63
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 64
    .line 65
    xor-int/lit8 p1, p1, 0x1

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lׅ/kc;->S0(I)[Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v2, Lׅ/jc;

    .line 72
    .line 73
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 74
    .line 75
    iget-object v4, p1, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 76
    .line 77
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 78
    .line 79
    invoke-interface {p1}, Lׅ/h31;->B0()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-virtual {p0, v3}, Lׅ/o9;->D0([Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    const/4 v5, 0x1

    .line 88
    invoke-direct/range {v2 .. v8}, Lׅ/em0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    return-object v2

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
