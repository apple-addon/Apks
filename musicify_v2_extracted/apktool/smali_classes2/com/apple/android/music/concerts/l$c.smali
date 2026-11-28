.class public final Lcom/apple/android/music/concerts/l$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/concerts/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/concerts/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/time/LocalDateTime;

.field public final c:Ljava/time/LocalDateTime;

.field public final d:Ljava/time/ZoneId;

.field public final e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lcom/apple/android/music/mediaapi/models/DataProvider;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/DataProvider;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 23
    .line 24
    iput-object p11, p0, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p12, p0, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p13, p0, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/concerts/l$c;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/concerts/l$c;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 26
    .line 27
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_4

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 50
    .line 51
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_5

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_6

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_7

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_8

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    .line 97
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_9

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 105
    .line 106
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 107
    .line 108
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_a

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 116
    .line 117
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 118
    .line 119
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_b

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 127
    .line 128
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 129
    .line 130
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_c

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_d

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_d
    iget-object p0, p0, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 149
    .line 150
    iget-object p1, p1, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-nez p0, :cond_e

    .line 157
    .line 158
    :goto_0
    const/4 p0, 0x0

    .line 159
    return p0

    .line 160
    :cond_e
    :goto_1
    const/4 p0, 0x1

    .line 161
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move v1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    :goto_0
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/time/LocalDateTime;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v2, v1

    .line 21
    mul-int/lit8 v2, v2, 0x1f

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/time/LocalDateTime;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v2

    .line 30
    mul-int/lit8 v1, v1, 0x1f

    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/time/ZoneId;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v1

    .line 39
    mul-int/lit8 v2, v2, 0x1f

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v1, v2

    .line 48
    mul-int/lit8 v1, v1, 0x1f

    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    add-int/2addr v2, v1

    .line 57
    mul-int/lit8 v2, v2, 0x1f

    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 60
    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    move v1, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    :goto_1
    add-int/2addr v2, v1

    .line 70
    mul-int/lit8 v2, v2, 0x1f

    .line 71
    .line 72
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    if-nez v1, :cond_2

    .line 75
    .line 76
    move v1, v0

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    :goto_2
    add-int/2addr v2, v1

    .line 83
    mul-int/lit8 v2, v2, 0x1f

    .line 84
    .line 85
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 86
    .line 87
    if-nez v1, :cond_3

    .line 88
    .line 89
    move v1, v0

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    :goto_3
    add-int/2addr v2, v1

    .line 96
    mul-int/lit8 v2, v2, 0x1f

    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 99
    .line 100
    if-nez v1, :cond_4

    .line 101
    .line 102
    move v1, v0

    .line 103
    goto :goto_4

    .line 104
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    :goto_4
    add-int/2addr v2, v1

    .line 109
    mul-int/lit8 v2, v2, 0x1f

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 112
    .line 113
    if-nez v1, :cond_5

    .line 114
    .line 115
    move v1, v0

    .line 116
    goto :goto_5

    .line 117
    :cond_5
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    :goto_5
    add-int/2addr v2, v1

    .line 122
    mul-int/lit8 v2, v2, 0x1f

    .line 123
    .line 124
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 125
    .line 126
    if-nez v1, :cond_6

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_6
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    :goto_6
    add-int/2addr v2, v0

    .line 134
    mul-int/lit8 v2, v2, 0x1f

    .line 135
    .line 136
    iget-object p0, p0, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    add-int/2addr p0, v2

    .line 143
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Success(concertTitle="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", startLocalDateTime="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", endLocalDateTime="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->c:Ljava/time/LocalDateTime;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", zoneId="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->d:Ljava/time/ZoneId;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", artist="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", venue="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", artistStation="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", setList="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", tickets="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", vendor="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", concertId="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", shareUrl="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", sortedViews="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string p0, ")"

    .line 134
    .line 135
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0
.end method
