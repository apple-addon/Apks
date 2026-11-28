.class public final Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/String;

.field public B:I

.field public H:I

.field public K:Z

.field public O:Z

.field public P:I

.field public X:Ljava/lang/String;

.field public o:Z

.field public p:I

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public А:Ljava/lang/String;

.field public В:J

.field public К:Ljava/lang/String;

.field public Н:I

.field public О:I

.field public Р:I

.field public Х:Ljava/lang/String;

.field public о:[F

.field public р:I

.field public у:I

.field public х:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->B:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->K:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-wide v2, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 8
    .line 9
    iget-object v4, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->у:I

    .line 12
    .line 13
    iget v6, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    .line 14
    .line 15
    iget v7, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    .line 16
    .line 17
    iget v8, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->р:I

    .line 18
    .line 19
    iget v9, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->p:I

    .line 20
    .line 21
    iget v10, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->О:I

    .line 22
    .line 23
    iget-object v11, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->А:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->A:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->х:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v14, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->X:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v15, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->x:Ljava/lang/String;

    .line 32
    .line 33
    move-object/from16 v16, v14

    .line 34
    .line 35
    iget-boolean v14, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->o:Z

    .line 36
    .line 37
    move/from16 v17, v14

    .line 38
    .line 39
    iget-object v14, v0, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->y:Ljava/lang/String;

    .line 40
    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, " id="

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, " title_tag="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v1, " duration_ms="

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, " track_tag="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v1, " track_number="

    .line 79
    .line 80
    const-string v2, " disc="

    .line 81
    .line 82
    invoke-static {v0, v6, v1, v7, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, " aa_status="

    .line 86
    .line 87
    const-string v2, " year="

    .line 88
    .line 89
    invoke-static {v0, v8, v1, v9, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, " artist_tag="

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, " album_artist_tag="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v1, " album_tag="

    .line 109
    .line 110
    const-string v2, " genre_tag="

    .line 111
    .line 112
    invoke-static {v0, v12, v1, v13, v2}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string v1, " composer_tag="

    .line 116
    .line 117
    const-string v2, " has_lyrics_tag="

    .line 118
    .line 119
    move-object/from16 v3, v16

    .line 120
    .line 121
    invoke-static {v0, v3, v1, v15, v2}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    move/from16 v1, v17

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v1, " meta="

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    return-object v0
.end method
