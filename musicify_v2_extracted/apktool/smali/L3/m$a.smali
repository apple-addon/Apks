.class public final LL3/m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/M;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final f:Lz3/r;

.field public static final g:Lz3/r;


# instance fields
.field public final a:LZ3/M;

.field public final b:Lz3/r;

.field public c:Lz3/r;

.field public d:[B

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz3/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "application/id3"

    .line 7
    .line 8
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v1, Lz3/r;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LL3/m$a;->f:Lz3/r;

    .line 20
    .line 21
    new-instance v0, Lz3/r$a;

    .line 22
    .line 23
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v1, "application/x-emsg"

    .line 27
    .line 28
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 33
    .line 34
    new-instance v1, Lz3/r;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 37
    .line 38
    .line 39
    sput-object v1, LL3/m$a;->g:Lz3/r;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(LZ3/M;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL3/m$a;->a:LZ3/M;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-eq p2, p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    if-ne p2, p1, :cond_0

    .line 11
    .line 12
    sget-object p1, LL3/m$a;->g:Lz3/r;

    .line 13
    .line 14
    iput-object p1, p0, LL3/m$a;->b:Lz3/r;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "Unknown metadataType: "

    .line 20
    .line 21
    invoke-static {p2, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    sget-object p1, LL3/m$a;->f:Lz3/r;

    .line 30
    .line 31
    iput-object p1, p0, LL3/m$a;->b:Lz3/r;

    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x0

    .line 34
    new-array p2, p1, [B

    .line 35
    .line 36
    iput-object p2, p0, LL3/m$a;->d:[B

    .line 37
    .line 38
    iput p1, p0, LL3/m$a;->e:I

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final c(Lz3/m;IZ)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LL3/m$a;->e:I

    .line 2
    .line 3
    add-int/2addr v0, p2

    .line 4
    iget-object v1, p0, LL3/m$a;->d:[B

    .line 5
    .line 6
    array-length v2, v1

    .line 7
    if-ge v2, v0, :cond_0

    .line 8
    .line 9
    div-int/lit8 v2, v0, 0x2

    .line 10
    .line 11
    add-int/2addr v2, v0

    .line 12
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LL3/m$a;->d:[B

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LL3/m$a;->d:[B

    .line 19
    .line 20
    iget v1, p0, LL3/m$a;->e:I

    .line 21
    .line 22
    invoke-interface {p1, v0, v1, p2}, Lz3/m;->read([BII)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 p2, -0x1

    .line 27
    if-ne p1, p2, :cond_2

    .line 28
    .line 29
    if-eqz p3, :cond_1

    .line 30
    .line 31
    return p2

    .line 32
    :cond_1
    new-instance p0, Ljava/io/EOFException;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/io/EOFException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_2
    iget p2, p0, LL3/m$a;->e:I

    .line 39
    .line 40
    add-int/2addr p2, p1

    .line 41
    iput p2, p0, LL3/m$a;->e:I

    .line 42
    .line 43
    return p1
.end method

.method public final d(LC3/K;II)V
    .locals 2

    .line 1
    iget p3, p0, LL3/m$a;->e:I

    .line 2
    .line 3
    add-int/2addr p3, p2

    .line 4
    iget-object v0, p0, LL3/m$a;->d:[B

    .line 5
    .line 6
    array-length v1, v0

    .line 7
    if-ge v1, p3, :cond_0

    .line 8
    .line 9
    div-int/lit8 v1, p3, 0x2

    .line 10
    .line 11
    add-int/2addr v1, p3

    .line 12
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iput-object p3, p0, LL3/m$a;->d:[B

    .line 17
    .line 18
    :cond_0
    iget-object p3, p0, LL3/m$a;->d:[B

    .line 19
    .line 20
    iget v0, p0, LL3/m$a;->e:I

    .line 21
    .line 22
    invoke-virtual {p1, p3, v0, p2}, LC3/K;->k([BII)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, LL3/m$a;->e:I

    .line 26
    .line 27
    add-int/2addr p1, p2

    .line 28
    iput p1, p0, LL3/m$a;->e:I

    .line 29
    .line 30
    return-void
.end method

.method public final e(JIIILZ3/M$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, LL3/m$a;->c:Lz3/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, LL3/m$a;->e:I

    .line 7
    .line 8
    sub-int/2addr v0, p5

    .line 9
    sub-int p4, v0, p4

    .line 10
    .line 11
    iget-object v1, p0, LL3/m$a;->d:[B

    .line 12
    .line 13
    invoke-static {v1, p4, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    new-instance v1, LC3/K;

    .line 18
    .line 19
    invoke-direct {v1, p4}, LC3/K;-><init>([B)V

    .line 20
    .line 21
    .line 22
    iget-object p4, p0, LL3/m$a;->d:[B

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {p4, v0, p4, v2, p5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    iput p5, p0, LL3/m$a;->e:I

    .line 29
    .line 30
    iget-object p4, p0, LL3/m$a;->c:Lz3/r;

    .line 31
    .line 32
    iget-object p4, p4, Lz3/r;->o:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p5, p0, LL3/m$a;->b:Lz3/r;

    .line 35
    .line 36
    iget-object v0, p5, Lz3/r;->o:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p4, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p4

    .line 42
    if-eqz p4, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p4, p0, LL3/m$a;->c:Lz3/r;

    .line 46
    .line 47
    iget-object p4, p4, Lz3/r;->o:Ljava/lang/String;

    .line 48
    .line 49
    const-string v0, "application/x-emsg"

    .line 50
    .line 51
    invoke-virtual {v0, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    if-eqz p4, :cond_2

    .line 56
    .line 57
    invoke-static {v1}, Lk4/b;->h1(LC3/K;)Lk4/a;

    .line 58
    .line 59
    .line 60
    move-result-object p4

    .line 61
    invoke-virtual {p4}, Lk4/a;->getWrappedMetadataFormat()Lz3/r;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object p5, p5, Lz3/r;->o:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v0, v0, Lz3/r;->o:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p5, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    new-instance v1, LC3/K;

    .line 78
    .line 79
    invoke-virtual {p4}, Lk4/a;->getWrappedMetadataBytes()[B

    .line 80
    .line 81
    .line 82
    move-result-object p4

    .line 83
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-direct {v1, p4}, LC3/K;-><init>([B)V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {v1}, LC3/K;->a()I

    .line 90
    .line 91
    .line 92
    move-result p4

    .line 93
    iget-object p0, p0, LL3/m$a;->a:LZ3/M;

    .line 94
    .line 95
    invoke-interface {p0, p4, v1}, LZ3/M;->b(ILC3/K;)V

    .line 96
    .line 97
    .line 98
    const/4 p5, 0x0

    .line 99
    invoke-interface/range {p0 .. p6}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_1
    invoke-virtual {p4}, Lk4/a;->getWrappedMetadataFormat()Lz3/r;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance p1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string p2, "Ignoring EMSG. Expected it to contain wrapped "

    .line 110
    .line 111
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string p2, " but actual wrapped format: "

    .line 118
    .line 119
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string p2, "Ignoring sample for unsupported format: "

    .line 136
    .line 137
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object p0, p0, LL3/m$a;->c:Lz3/r;

    .line 141
    .line 142
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final f(Lz3/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL3/m$a;->c:Lz3/r;

    .line 2
    .line 3
    iget-object p1, p0, LL3/m$a;->a:LZ3/M;

    .line 4
    .line 5
    iget-object p0, p0, LL3/m$a;->b:Lz3/r;

    .line 6
    .line 7
    invoke-interface {p1, p0}, LZ3/M;->f(Lz3/r;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
