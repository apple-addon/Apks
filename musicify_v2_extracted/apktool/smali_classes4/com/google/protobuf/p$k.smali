.class public final Lcom/google/protobuf/p$k;
.super Lcom/google/protobuf/I$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/p$k$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$e<",
        "Lcom/google/protobuf/p$k;",
        ">;"
    }
.end annotation


# static fields
.field public static final j:Lcom/google/protobuf/p$k;

.field public static final k:Lcom/google/protobuf/p$k$a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field public b:I

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public h:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/p$k;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/p$k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/p$k$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/protobuf/c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/protobuf/p$k;->k:Lcom/google/protobuf/p$k$a;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/protobuf/p$k;->c:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/google/protobuf/p$k;->d:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/google/protobuf/p$k;->e:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/google/protobuf/p$k;->f:Z

    .line 12
    .line 13
    const/4 v0, -0x1

    .line 14
    iput-byte v0, p0, Lcom/google/protobuf/p$k;->h:B

    .line 15
    .line 16
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$k;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$k;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$k;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final e()Lcom/google/protobuf/p$k$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/p$k$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/p$k$b;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/google/protobuf/p$k$b;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/protobuf/p$k$b;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lcom/google/protobuf/p$k$b;->m(Lcom/google/protobuf/p$k;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/google/protobuf/p$k;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    check-cast p1, Lcom/google/protobuf/p$k;

    .line 16
    .line 17
    iget v1, p0, Lcom/google/protobuf/p$k;->b:I

    .line 18
    .line 19
    and-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move v2, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move v2, v3

    .line 27
    :goto_0
    iget v4, p1, Lcom/google/protobuf/p$k;->b:I

    .line 28
    .line 29
    and-int/2addr v4, v0

    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    move v4, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    move v4, v3

    .line 35
    :goto_1
    if-eq v2, v4, :cond_4

    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_4
    and-int/2addr v1, v0

    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->c:Z

    .line 43
    .line 44
    iget-boolean v2, p1, Lcom/google/protobuf/p$k;->c:Z

    .line 45
    .line 46
    if-eq v1, v2, :cond_5

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->d()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {p1}, Lcom/google/protobuf/p$k;->d()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eq v1, v2, :cond_6

    .line 59
    .line 60
    goto/16 :goto_2

    .line 61
    .line 62
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->d()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_7

    .line 67
    .line 68
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->d:Z

    .line 69
    .line 70
    iget-boolean v2, p1, Lcom/google/protobuf/p$k;->d:Z

    .line 71
    .line 72
    if-eq v1, v2, :cond_7

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->b()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {p1}, Lcom/google/protobuf/p$k;->b()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eq v1, v2, :cond_8

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->b()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_9

    .line 91
    .line 92
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->e:Z

    .line 93
    .line 94
    iget-boolean v2, p1, Lcom/google/protobuf/p$k;->e:Z

    .line 95
    .line 96
    if-eq v1, v2, :cond_9

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->c()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    invoke-virtual {p1}, Lcom/google/protobuf/p$k;->c()Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eq v1, v2, :cond_a

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_a
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->c()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_b

    .line 115
    .line 116
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->f:Z

    .line 117
    .line 118
    iget-boolean v2, p1, Lcom/google/protobuf/p$k;->f:Z

    .line 119
    .line 120
    if-eq v1, v2, :cond_b

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_b
    iget-object v1, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 124
    .line 125
    iget-object v2, p1, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_c

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_c
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 135
    .line 136
    iget-object v2, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_d

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_d
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    iget-object p1, p1, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p0, p1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-nez p0, :cond_e

    .line 162
    .line 163
    :goto_2
    return v3

    .line 164
    :cond_e
    :goto_3
    return v0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    return-object p0
.end method

.method public final getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/google/protobuf/p$k;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/p$k;->k:Lcom/google/protobuf/p$k$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/google/protobuf/p$k;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v0, v2

    .line 20
    :goto_0
    iget v1, p0, Lcom/google/protobuf/p$k;->b:I

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    and-int/2addr v1, v3

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    add-int/2addr v0, v1

    .line 31
    :cond_2
    iget v1, p0, Lcom/google/protobuf/p$k;->b:I

    .line 32
    .line 33
    and-int/lit8 v1, v1, 0x4

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    add-int/2addr v0, v1

    .line 43
    :cond_3
    iget v1, p0, Lcom/google/protobuf/p$k;->b:I

    .line 44
    .line 45
    and-int/lit8 v1, v1, 0x8

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/4 v1, 0x7

    .line 50
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/2addr v0, v1

    .line 55
    :cond_4
    :goto_1
    iget-object v1, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-ge v2, v1, :cond_5

    .line 62
    .line 63
    iget-object v1, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/google/protobuf/g0;

    .line 70
    .line 71
    const/16 v3, 0x3e7

    .line 72
    .line 73
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v0, v1

    .line 78
    add-int/lit8 v2, v2, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/google/protobuf/D;->k()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v1, v0

    .line 88
    iget-object v0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    add-int/2addr v0, v1

    .line 95
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 96
    .line 97
    return v0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    sget-object v0, Lcom/google/protobuf/p;->A:Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/lit16 v0, v0, 0x30b

    .line 13
    .line 14
    iget v1, p0, Lcom/google/protobuf/p$k;->b:I

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    and-int/2addr v1, v2

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    move v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    const/16 v3, 0x35

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const/16 v1, 0x25

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->c:Z

    .line 34
    .line 35
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->d()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v2, 0x2

    .line 49
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->d:Z

    .line 54
    .line 55
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    add-int/2addr v0, v1

    .line 60
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->b()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    const/16 v1, 0x25

    .line 67
    .line 68
    const/4 v2, 0x3

    .line 69
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->e:Z

    .line 74
    .line 75
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    add-int/2addr v0, v1

    .line 80
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->c()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_5

    .line 85
    .line 86
    const/16 v1, 0x25

    .line 87
    .line 88
    const/4 v2, 0x7

    .line 89
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-boolean v1, p0, Lcom/google/protobuf/p$k;->f:Z

    .line 94
    .line 95
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-lez v1, :cond_6

    .line 107
    .line 108
    const/16 v1, 0x25

    .line 109
    .line 110
    const/16 v2, 0x3e7

    .line 111
    .line 112
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    iget-object v1, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 117
    .line 118
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    add-int/2addr v0, v1

    .line 123
    :cond_6
    iget-object v1, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 124
    .line 125
    invoke-virtual {v1}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v0, v1}, Lcom/google/protobuf/a;->hashFields(ILjava/util/Map;)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    mul-int/lit8 v0, v0, 0x1d

    .line 134
    .line 135
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    add-int/2addr v1, v0

    .line 142
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 143
    .line 144
    return v1
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->B:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$k;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$k$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Lcom/google/protobuf/p$k;->h:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    move v0, v2

    .line 12
    :goto_0
    iget-object v3, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v0, v3, :cond_3

    .line 19
    .line 20
    iget-object v3, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/google/protobuf/p$s;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/google/protobuf/p$s;->isInitialized()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    iput-byte v2, p0, Lcom/google/protobuf/p$k;->h:B

    .line 35
    .line 36
    return v2

    .line 37
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/google/protobuf/D;->m()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    iput-byte v2, p0, Lcom/google/protobuf/p$k;->h:B

    .line 49
    .line 50
    return v2

    .line 51
    :cond_4
    iput-byte v1, p0, Lcom/google/protobuf/p$k;->h:B

    .line 52
    .line 53
    return v1
.end method

.method public final newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->e()Lcom/google/protobuf/p$k$b;

    move-result-object p0

    return-object p0
.end method

.method public final newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    new-instance p0, Lcom/google/protobuf/p$k$b;

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 5
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/google/protobuf/p$k$b;->g:Ljava/util/List;

    return-object p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$k;->j:Lcom/google/protobuf/p$k;

    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->e()Lcom/google/protobuf/p$k$b;

    move-result-object p0

    return-object p0
.end method

.method public final newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/protobuf/p$k;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/p$k;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->e()Lcom/google/protobuf/p$k$b;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$k;->e()Lcom/google/protobuf/p$k$b;

    move-result-object p0

    return-object p0
.end method

.method public final writeTo(Lcom/google/protobuf/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/D;->p()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/Map$Entry;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v2

    .line 22
    :goto_0
    iget v3, p0, Lcom/google/protobuf/p$k;->b:I

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    and-int/2addr v3, v4

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-boolean v3, p0, Lcom/google/protobuf/p$k;->c:Z

    .line 29
    .line 30
    invoke-virtual {p1, v4, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget v3, p0, Lcom/google/protobuf/p$k;->b:I

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    and-int/2addr v3, v4

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    iget-boolean v3, p0, Lcom/google/protobuf/p$k;->d:Z

    .line 40
    .line 41
    invoke-virtual {p1, v4, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget v3, p0, Lcom/google/protobuf/p$k;->b:I

    .line 45
    .line 46
    and-int/lit8 v3, v3, 0x4

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    iget-boolean v4, p0, Lcom/google/protobuf/p$k;->e:Z

    .line 52
    .line 53
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget v3, p0, Lcom/google/protobuf/p$k;->b:I

    .line 57
    .line 58
    and-int/lit8 v3, v3, 0x8

    .line 59
    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/4 v3, 0x7

    .line 63
    iget-boolean v4, p0, Lcom/google/protobuf/p$k;->f:Z

    .line 64
    .line 65
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 66
    .line 67
    .line 68
    :cond_4
    const/4 v3, 0x0

    .line 69
    :goto_1
    iget-object v4, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-ge v3, v4, :cond_5

    .line 76
    .line 77
    iget-object v4, p0, Lcom/google/protobuf/p$k;->g:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lcom/google/protobuf/g0;

    .line 84
    .line 85
    const/16 v5, 0x3e7

    .line 86
    .line 87
    invoke-virtual {p1, v5, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_5
    :goto_2
    if-eqz v1, :cond_7

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 100
    .line 101
    iget-object v3, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 102
    .line 103
    iget v3, v3, Lcom/google/protobuf/p$g;->c:I

    .line 104
    .line 105
    const/high16 v4, 0x20000000

    .line 106
    .line 107
    if-ge v3, v4, :cond_7

    .line 108
    .line 109
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 114
    .line 115
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v3, v1, p1}, Lcom/google/protobuf/D;->w(Lcom/google/protobuf/D$c;Ljava/lang/Object;Lcom/google/protobuf/k;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eqz v1, :cond_6

    .line 127
    .line 128
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    check-cast v1, Ljava/util/Map$Entry;

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_6
    move-object v1, v2

    .line 136
    goto :goto_2

    .line 137
    :cond_7
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 138
    .line 139
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method
