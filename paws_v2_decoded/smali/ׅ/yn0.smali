.class public final Lׅ/yn0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Ljava/lang/String;

.field public final X:Z

.field public final x:Lׅ/yo0;

.field public final А:Ljava/lang/String;

.field public final В:Ljava/util/ArrayList;

.field public final Х:I

.field public final х:I


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLׅ/yo0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 3
    iput-object p2, p0, Lׅ/yn0;->B:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lׅ/yn0;->А:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lׅ/yn0;->A:Ljava/lang/String;

    .line 6
    iput p5, p0, Lׅ/yn0;->х:I

    .line 7
    iput p6, p0, Lׅ/yn0;->Х:I

    .line 8
    iput-boolean p7, p0, Lׅ/yn0;->X:Z

    .line 9
    iput-object p8, p0, Lׅ/yn0;->x:Lׅ/yo0;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/ArrayList;ZLׅ/yo0;)V
    .locals 9

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move v7, p2

    move-object v8, p3

    .line 10
    invoke-direct/range {v0 .. v8}, Lׅ/yn0;-><init>(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLׅ/yo0;)V

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yn0;->В:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "Lyrics[lyricsData.size="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, " album="

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lׅ/yn0;->B:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " artist="

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, " title="

    .line 33
    .line 34
    const-string v2, " sync="

    .line 35
    .line 36
    iget-object v3, p0, Lׅ/yn0;->А:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v4, p0, Lׅ/yn0;->A:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v1, v3, v0, v4, v2}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v0, p0, Lׅ/yn0;->X:Z

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, " lengthMs="

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    iget v0, p0, Lׅ/yn0;->х:I

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, " offsetMs="

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, "]"

    .line 64
    .line 65
    iget v2, p0, Lׅ/yn0;->Х:I

    .line 66
    .line 67
    invoke-static {v2, v0, v1}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method
