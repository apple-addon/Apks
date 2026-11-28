.class public final Ll0/i1$a;
.super LM0/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll0/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public c:Lk0/b;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/c$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public e:Lz1/W;

.field public f:Lz1/X;

.field public g:Z

.field public h:Z

.field public i:F

.field public j:F

.field public k:LO1/n;

.field public l:LD1/f$a;

.field public m:J

.field public n:Lz1/Q;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM0/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 5
    .line 6
    iput v0, p0, Ll0/i1$a;->i:F

    .line 7
    .line 8
    iput v0, p0, Ll0/i1$a;->j:F

    .line 9
    .line 10
    const/16 v0, 0xf

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v1, v1, v0}, LO1/b;->b(III)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Ll0/i1$a;->m:J

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LM0/y;)V
    .locals 2

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ll0/i1$a;

    .line 7
    .line 8
    iget-object v0, p1, Ll0/i1$a;->c:Lk0/b;

    .line 9
    .line 10
    iput-object v0, p0, Ll0/i1$a;->c:Lk0/b;

    .line 11
    .line 12
    iget-object v0, p1, Ll0/i1$a;->d:Ljava/util/List;

    .line 13
    .line 14
    iput-object v0, p0, Ll0/i1$a;->d:Ljava/util/List;

    .line 15
    .line 16
    iget-object v0, p1, Ll0/i1$a;->e:Lz1/W;

    .line 17
    .line 18
    iput-object v0, p0, Ll0/i1$a;->e:Lz1/W;

    .line 19
    .line 20
    iget-object v0, p1, Ll0/i1$a;->f:Lz1/X;

    .line 21
    .line 22
    iput-object v0, p0, Ll0/i1$a;->f:Lz1/X;

    .line 23
    .line 24
    iget-boolean v0, p1, Ll0/i1$a;->g:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Ll0/i1$a;->g:Z

    .line 27
    .line 28
    iget-boolean v0, p1, Ll0/i1$a;->h:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Ll0/i1$a;->h:Z

    .line 31
    .line 32
    iget v0, p1, Ll0/i1$a;->i:F

    .line 33
    .line 34
    iput v0, p0, Ll0/i1$a;->i:F

    .line 35
    .line 36
    iget v0, p1, Ll0/i1$a;->j:F

    .line 37
    .line 38
    iput v0, p0, Ll0/i1$a;->j:F

    .line 39
    .line 40
    iget-object v0, p1, Ll0/i1$a;->k:LO1/n;

    .line 41
    .line 42
    iput-object v0, p0, Ll0/i1$a;->k:LO1/n;

    .line 43
    .line 44
    iget-object v0, p1, Ll0/i1$a;->l:LD1/f$a;

    .line 45
    .line 46
    iput-object v0, p0, Ll0/i1$a;->l:LD1/f$a;

    .line 47
    .line 48
    iget-wide v0, p1, Ll0/i1$a;->m:J

    .line 49
    .line 50
    iput-wide v0, p0, Ll0/i1$a;->m:J

    .line 51
    .line 52
    iget-object p1, p1, Ll0/i1$a;->n:Lz1/Q;

    .line 53
    .line 54
    iput-object p1, p0, Ll0/i1$a;->n:Lz1/Q;

    .line 55
    .line 56
    return-void
.end method

.method public final b()LM0/y;
    .locals 0

    .line 1
    new-instance p0, Ll0/i1$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ll0/i1$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "CacheRecord(visualText="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ll0/i1$a;->c:Lk0/b;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", annotations="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll0/i1$a;->d:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", composition="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Ll0/i1$a;->e:Lz1/W;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", textStyle="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Ll0/i1$a;->f:Lz1/X;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", singleLine="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Ll0/i1$a;->g:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", softWrap="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-boolean v1, p0, Ll0/i1$a;->h:Z

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", densityValue="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Ll0/i1$a;->i:F

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", fontScale="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget v1, p0, Ll0/i1$a;->j:F

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", layoutDirection="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Ll0/i1$a;->k:LO1/n;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", fontFamilyResolver="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Ll0/i1$a;->l:LD1/f$a;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", constraints="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-wide v1, p0, Ll0/i1$a;->m:J

    .line 109
    .line 110
    invoke-static {v1, v2}, LO1/a;->k(J)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, ", layoutResult="

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Ll0/i1$a;->n:Lz1/Q;

    .line 123
    .line 124
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const/16 p0, 0x29

    .line 128
    .line 129
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    return-object p0
.end method
