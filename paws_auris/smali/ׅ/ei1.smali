.class public final synthetic Lׅ/ei1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic B:Lׅ/mg1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/mg1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ei1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ei1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/mg1;->getRecentlyAdded()Lׅ/yi1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :pswitch_0
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/mg1;->getRecentlyPlayed()Lׅ/zi1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :pswitch_1
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/mg1;->getLowRated()Lׅ/ii1;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :pswitch_2
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/mg1;->getTopRated()Lׅ/sj1;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0

    .line 34
    :pswitch_3
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 35
    .line 36
    invoke-virtual {v0}, Lׅ/mg1;->getMostPlayed()Lׅ/oi1;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :pswitch_4
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/mg1;->getBookmarks()Lׅ/ef1;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    :pswitch_5
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :pswitch_6
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/mg1;->getStreamFiles()Lׅ/rj1;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    return-object v0

    .line 62
    :pswitch_7
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 63
    .line 64
    invoke-virtual {v0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    return-object v0

    .line 69
    :pswitch_8
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 70
    .line 71
    invoke-virtual {v0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    return-object v0

    .line 76
    :pswitch_9
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 77
    .line 78
    invoke-virtual {v0}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0

    .line 83
    :pswitch_a
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 84
    .line 85
    invoke-virtual {v0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0

    .line 90
    :pswitch_b
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 91
    .line 92
    invoke-virtual {v0}, Lׅ/mg1;->getAlbumsByArtist()Lׅ/ue1;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :pswitch_c
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 98
    .line 99
    invoke-virtual {v0}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    return-object v0

    .line 104
    :pswitch_d
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 105
    .line 106
    invoke-virtual {v0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :pswitch_e
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 112
    .line 113
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0

    .line 118
    :pswitch_f
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 119
    .line 120
    invoke-virtual {v0}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    return-object v0

    .line 125
    :pswitch_10
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 126
    .line 127
    invoke-virtual {v0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    return-object v0

    .line 132
    :pswitch_11
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 133
    .line 134
    invoke-virtual {v0}, Lׅ/mg1;->getLong()Lׅ/hi1;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    return-object v0

    .line 139
    :pswitch_12
    iget-object v0, p0, Lׅ/ei1;->B:Lׅ/mg1;

    .line 140
    .line 141
    invoke-virtual {v0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
