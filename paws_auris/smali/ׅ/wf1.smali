.class public abstract Lׅ/wf1;
.super Lׅ/xf1;
.source "_"

# interfaces
.implements Lׅ/qh1;


# instance fields
.field public final synthetic Н:I


# direct methods
.method public synthetic constructor <init>(Lׅ/mg1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lׅ/uf1;-><init>(Lׅ/mg1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public C()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    return v0

    .line 8
    :pswitch_0
    const/4 v0, 0x3

    .line 9
    return v0

    .line 10
    nop

    .line 11
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->o0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public F0()I
    .locals 1

    .line 1
    const v0, 0x7f08021d

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->n:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p1, Lׅ/m30;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    const-string p3, "folder_files INNER JOIN folders ON folders._id=folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/wf1;->b()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0, p1}, Lׅ/wf1;->О(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p4, Lׅ/ng1;->B:Ljava/lang/String;

    .line 29
    .line 30
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 31
    .line 32
    return-object p1
.end method

.method public X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lׅ/m30;->O:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    const-string v1, "folder_files INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    const-string v0, "folder_files.cue_folder_id IS NULL AND "

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-static {p1}, Lׅ/n12;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_3

    .line 42
    .line 43
    :cond_2
    const-string p1, "0"

    .line 44
    .line 45
    :cond_3
    const-string v0, "folders._id=?"

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    sget-object p1, Lׅ/m30;->f1:Lׅ/xu1;

    .line 54
    .line 55
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 56
    .line 57
    if-eqz p1, :cond_5

    .line 58
    .line 59
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 60
    .line 61
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    sget-object p1, Lׅ/uf1;->y:[Ljava/lang/String;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    sget-object p1, Lׅ/uf1;->у:[Ljava/lang/String;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    sget-object p1, Lׅ/m30;->с:Lׅ/xu1;

    .line 72
    .line 73
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 74
    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    sget-object p1, Lׅ/uf1;->x:[Ljava/lang/String;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_6
    sget-object p1, Lׅ/uf1;->X:[Ljava/lang/String;

    .line 81
    .line 82
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lׅ/wf1;->b()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    invoke-virtual {p0, p1}, Lׅ/wf1;->О(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 94
    .line 95
    sget-object p1, Lׅ/uf1;->Х:[Ljava/lang/String;

    .line 96
    .line 97
    return-object p1
.end method

.method public Z()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0100df

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :pswitch_0
    const v0, 0x7f0100e1

    .line 11
    .line 12
    .line 13
    return v0

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->n:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/yf0;->o(Lׅ/tf1;Ljava/lang/Object;)Lׅ/tj1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k()I
    .locals 1

    .line 1
    const v0, 0x1000000c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public k1()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/uf1;->k1()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    const-string v0, "track_tag"

    .line 12
    .line 13
    return-object v0

    .line 14
    nop

    .line 15
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final l1()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :pswitch_0
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    nop

    .line 11
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->o0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public О(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wf1;->Н:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    const v0, -0x40000001    # -1.9999999f

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, p1

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    const/high16 v0, 0x40000000    # 2.0f

    .line 18
    .line 19
    and-int/2addr p1, v0

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    const-string p1, "track_number_alt DESC, title_tag COLLATE NOCASE DESC"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p1, "track_number_alt, title_tag COLLATE NOCASE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-super {p0, p1}, Lׅ/uf1;->О(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    return-object p1

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
