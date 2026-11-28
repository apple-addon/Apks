.class public final Lcom/google/protobuf/p$r$c;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/p$r$c$b;
    }
.end annotation


# static fields
.field public static final k:Lcom/google/protobuf/p$r$c;

.field public static final l:Lcom/google/protobuf/p$r$c$a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field public a:I

.field public b:Lcom/google/protobuf/K$g;

.field public c:I

.field public d:Lcom/google/protobuf/K$g;

.field public e:I

.field public volatile f:Ljava/io/Serializable;

.field public volatile g:Ljava/io/Serializable;

.field public h:Lcom/google/protobuf/Q;

.field public j:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/p$r$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/p$r$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/p$r$c$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/protobuf/c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/protobuf/p$r$c;->l:Lcom/google/protobuf/p$r$c$a;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$r$c;->c:I

    .line 6
    .line 7
    iput v0, p0, Lcom/google/protobuf/p$r$c;->e:I

    .line 8
    .line 9
    const-string v1, ""

    .line 10
    .line 11
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 12
    .line 13
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 14
    .line 15
    iput-byte v0, p0, Lcom/google/protobuf/p$r$c;->j:B

    .line 16
    .line 17
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 22
    .line 23
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 28
    .line 29
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 30
    .line 31
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 32
    .line 33
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$r$c;->a:I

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

.method public final d()Lcom/google/protobuf/p$r$c$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/p$r$c$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/p$r$c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/google/protobuf/p$r$c$b;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/protobuf/p$r$c$b;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lcom/google/protobuf/p$r$c$b;->f(Lcom/google/protobuf/p$r$c;)V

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
    instance-of v1, p1, Lcom/google/protobuf/p$r$c;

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
    check-cast p1, Lcom/google/protobuf/p$r$c;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 18
    .line 19
    iget-object v2, p1, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 20
    .line 21
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_2
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 31
    .line 32
    iget-object v3, p1, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 33
    .line 34
    invoke-interface {v1, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 42
    .line 43
    and-int/lit8 v3, v1, 0x1

    .line 44
    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    move v3, v0

    .line 48
    goto :goto_0

    .line 49
    :cond_4
    move v3, v2

    .line 50
    :goto_0
    iget v4, p1, Lcom/google/protobuf/p$r$c;->a:I

    .line 51
    .line 52
    and-int/2addr v4, v0

    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    move v4, v0

    .line 56
    goto :goto_1

    .line 57
    :cond_5
    move v4, v2

    .line 58
    :goto_1
    if-eq v3, v4, :cond_6

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_6
    and-int/2addr v1, v0

    .line 62
    if-eqz v1, :cond_7

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1}, Lcom/google/protobuf/p$r$c;->a()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->c()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-virtual {p1}, Lcom/google/protobuf/p$r$c;->c()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eq v1, v3, :cond_8

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->c()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_9

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->b()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p1}, Lcom/google/protobuf/p$r$c;->b()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_9

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_9
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 112
    .line 113
    iget-object v3, p1, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 114
    .line 115
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_a

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_a
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 123
    .line 124
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    if-nez p0, :cond_b

    .line 131
    .line 132
    :goto_2
    return v2

    .line 133
    :cond_b
    :goto_3
    return v0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    return-object p0
.end method

.method public final getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/google/protobuf/p$r$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/p$r$c;->l:Lcom/google/protobuf/p$r$c$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSerializedSize()I
    .locals 5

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
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    iget-object v3, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 11
    .line 12
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v1, v3, :cond_1

    .line 17
    .line 18
    iget-object v3, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 19
    .line 20
    check-cast v3, Lcom/google/protobuf/J;

    .line 21
    .line 22
    invoke-virtual {v3, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, Lcom/google/protobuf/k;->l(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    add-int/2addr v2, v3

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    add-int/lit8 v1, v2, 0x1

    .line 43
    .line 44
    invoke-static {v2}, Lcom/google/protobuf/k;->l(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    add-int/2addr v3, v1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v3, v2

    .line 51
    :goto_1
    iput v2, p0, Lcom/google/protobuf/p$r$c;->c:I

    .line 52
    .line 53
    move v1, v0

    .line 54
    move v2, v1

    .line 55
    :goto_2
    iget-object v4, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 56
    .line 57
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-ge v1, v4, :cond_3

    .line 62
    .line 63
    iget-object v4, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 64
    .line 65
    check-cast v4, Lcom/google/protobuf/J;

    .line 66
    .line 67
    invoke-virtual {v4, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-static {v4}, Lcom/google/protobuf/k;->l(I)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    add-int/2addr v2, v4

    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    add-int/2addr v3, v2

    .line 80
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    add-int/lit8 v3, v3, 0x1

    .line 89
    .line 90
    invoke-static {v2}, Lcom/google/protobuf/k;->l(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    add-int/2addr v3, v1

    .line 95
    :cond_4
    iput v2, p0, Lcom/google/protobuf/p$r$c;->e:I

    .line 96
    .line 97
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 98
    .line 99
    and-int/lit8 v1, v1, 0x1

    .line 100
    .line 101
    if-eqz v1, :cond_5

    .line 102
    .line 103
    const/4 v1, 0x3

    .line 104
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 105
    .line 106
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    add-int/2addr v3, v1

    .line 111
    :cond_5
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 112
    .line 113
    and-int/lit8 v1, v1, 0x2

    .line 114
    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    const/4 v1, 0x4

    .line 118
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 119
    .line 120
    invoke-static {v1, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    add-int/2addr v3, v1

    .line 125
    :cond_6
    move v1, v0

    .line 126
    :goto_3
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 127
    .line 128
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-ge v0, v2, :cond_7

    .line 133
    .line 134
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 135
    .line 136
    invoke-interface {v2, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v2}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    add-int/2addr v1, v2

    .line 145
    add-int/lit8 v0, v0, 0x1

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_7
    add-int/2addr v3, v1

    .line 149
    iget-object v0, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    add-int/2addr v0, v3

    .line 156
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    add-int/2addr v1, v0

    .line 163
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 164
    .line 165
    return v1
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
    .locals 5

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
    sget-object v0, Lcom/google/protobuf/p;->U:Lcom/google/protobuf/q$b;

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
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    const/16 v3, 0x35

    .line 22
    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x25

    .line 26
    .line 27
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-lez v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    invoke-static {v0, v1, v4, v3}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    add-int/2addr v0, v1

    .line 60
    :cond_2
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 61
    .line 62
    and-int/2addr v1, v2

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    const/16 v1, 0x25

    .line 66
    .line 67
    const/4 v2, 0x3

    .line 68
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->a()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    add-int/2addr v0, v1

    .line 81
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->c()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    const/16 v1, 0x25

    .line 88
    .line 89
    const/4 v2, 0x4

    .line 90
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->b()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    add-int/2addr v0, v1

    .line 103
    :cond_4
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 104
    .line 105
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-lez v1, :cond_5

    .line 110
    .line 111
    const/16 v1, 0x25

    .line 112
    .line 113
    const/4 v2, 0x6

    .line 114
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    add-int/2addr v0, v1

    .line 125
    :cond_5
    mul-int/lit8 v0, v0, 0x1d

    .line 126
    .line 127
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    add-int/2addr v1, v0

    .line 134
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 135
    .line 136
    return v1
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->V:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$r$c;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$r$c$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/google/protobuf/p$r$c;->j:B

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
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/google/protobuf/p$r$c;->j:B

    .line 12
    .line 13
    return v1
.end method

.method public final newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->d()Lcom/google/protobuf/p$r$c$b;

    move-result-object p0

    return-object p0
.end method

.method public final newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    new-instance p0, Lcom/google/protobuf/p$r$c$b;

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 5
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/p$r$c$b;->b:Lcom/google/protobuf/K$g;

    .line 6
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/p$r$c$b;->c:Lcom/google/protobuf/K$g;

    .line 7
    const-string p1, ""

    iput-object p1, p0, Lcom/google/protobuf/p$r$c$b;->d:Ljava/io/Serializable;

    .line 8
    iput-object p1, p0, Lcom/google/protobuf/p$r$c$b;->e:Ljava/io/Serializable;

    .line 9
    sget-object p1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object p1, p0, Lcom/google/protobuf/p$r$c$b;->f:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$r$c;->k:Lcom/google/protobuf/p$r$c;

    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->d()Lcom/google/protobuf/p$r$c$b;

    move-result-object p0

    return-object p0
.end method

.method public final newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/protobuf/p$r$c;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/p$r$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->d()Lcom/google/protobuf/p$r$c$b;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->d()Lcom/google/protobuf/p$r$c$b;

    move-result-object p0

    return-object p0
.end method

.method public final writeTo(Lcom/google/protobuf/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$r$c;->getSerializedSize()I

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0xa

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/google/protobuf/k;->S(I)V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lcom/google/protobuf/p$r$c;->c:I

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/google/protobuf/k;->S(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move v1, v0

    .line 24
    :goto_0
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-ge v1, v2, :cond_1

    .line 31
    .line 32
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->b:Lcom/google/protobuf/K$g;

    .line 33
    .line 34
    check-cast v2, Lcom/google/protobuf/J;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {p1, v2}, Lcom/google/protobuf/k;->I(I)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-lez v1, :cond_2

    .line 53
    .line 54
    const/16 v1, 0x12

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Lcom/google/protobuf/k;->S(I)V

    .line 57
    .line 58
    .line 59
    iget v1, p0, Lcom/google/protobuf/p$r$c;->e:I

    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lcom/google/protobuf/k;->S(I)V

    .line 62
    .line 63
    .line 64
    :cond_2
    move v1, v0

    .line 65
    :goto_1
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 66
    .line 67
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-ge v1, v2, :cond_3

    .line 72
    .line 73
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->d:Lcom/google/protobuf/K$g;

    .line 74
    .line 75
    check-cast v2, Lcom/google/protobuf/J;

    .line 76
    .line 77
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {p1, v2}, Lcom/google/protobuf/k;->I(I)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v1, v1, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 88
    .line 89
    and-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    if-eqz v1, :cond_4

    .line 92
    .line 93
    const/4 v1, 0x3

    .line 94
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->f:Ljava/io/Serializable;

    .line 95
    .line 96
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    iget v1, p0, Lcom/google/protobuf/p$r$c;->a:I

    .line 100
    .line 101
    and-int/lit8 v1, v1, 0x2

    .line 102
    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    const/4 v1, 0x4

    .line 106
    iget-object v2, p0, Lcom/google/protobuf/p$r$c;->g:Ljava/io/Serializable;

    .line 107
    .line 108
    invoke-static {p1, v1, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    :goto_2
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-ge v0, v1, :cond_6

    .line 118
    .line 119
    iget-object v1, p0, Lcom/google/protobuf/p$r$c;->h:Lcom/google/protobuf/Q;

    .line 120
    .line 121
    invoke-interface {v1, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/4 v2, 0x6

    .line 126
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    add-int/lit8 v0, v0, 0x1

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_6
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method
