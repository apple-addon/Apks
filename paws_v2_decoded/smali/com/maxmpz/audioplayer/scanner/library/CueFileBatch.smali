.class public final Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:Lׅ/sp;

.field public H:I

.field public K:Ljava/lang/String;

.field public P:I

.field public X:J

.field public x:I

.field public y:Ljava/lang/String;

.field public А:Ljava/lang/String;

.field public В:J

.field public К:Ljava/lang/String;

.field public Н:I

.field public Р:Ljava/lang/String;

.field public Х:Ljava/lang/String;

.field public р:Ljava/lang/String;

.field public у:Ljava/lang/String;

.field public х:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 12

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->В:J

    .line 6
    .line 7
    iget-object v3, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->А:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Х:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->Р:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->B:Lׅ/sp;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->y:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->у:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->К:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, p0, Lcom/maxmpz/audioplayer/scanner/library/CueFileBatch;->K:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v11, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, " sourceFileId="

    .line 32
    .line 33
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v11, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, " resolvedFileName="

    .line 40
    .line 41
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, " title="

    .line 45
    .line 46
    const-string v1, " meta="

    .line 47
    .line 48
    invoke-static {v11, v3, v0, v4, v1}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, " cueFolder="

    .line 55
    .line 56
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, "  artist="

    .line 63
    .line 64
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, " albumArtist="

    .line 68
    .line 69
    const-string v1, " album="

    .line 70
    .line 71
    invoke-static {v11, v7, v0, v8, v1}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v0, " genre="

    .line 75
    .line 76
    invoke-static {v11, v9, v0, v10}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0
.end method
