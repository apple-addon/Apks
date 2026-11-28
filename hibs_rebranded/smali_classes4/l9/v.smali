.class public Ll9/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final g:[Ljava/lang/String;


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:J

.field public e:J

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "UIDNEXT"

    .line 2
    .line 3
    const-string v1, "UIDVALIDITY"

    .line 4
    .line 5
    const-string v2, "MESSAGES"

    .line 6
    .line 7
    const-string v3, "RECENT"

    .line 8
    .line 9
    const-string v4, "UNSEEN"

    .line 10
    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Ll9/v;->g:[Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lj9/m;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ll9/v;->a:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Ll9/v;->b:I

    .line 9
    .line 10
    iput v0, p0, Ll9/v;->c:I

    .line 11
    .line 12
    const-wide/16 v1, -0x1

    .line 13
    .line 14
    iput-wide v1, p0, Ll9/v;->d:J

    .line 15
    .line 16
    iput-wide v1, p0, Ll9/v;->e:J

    .line 17
    .line 18
    iput v0, p0, Ll9/v;->f:I

    .line 19
    .line 20
    invoke-virtual {p1}, Lj9/m;->r()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Ll9/v;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/16 v1, 0x28

    .line 34
    .line 35
    if-ne v0, v1, :cond_6

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "MESSAGES"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Ll9/v;->b:I

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const-string v1, "RECENT"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p0, Ll9/v;->c:I

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const-string v1, "UIDNEXT"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    iput-wide v0, p0, Ll9/v;->d:J

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    const-string v1, "UIDVALIDITY"

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p1}, Lj9/m;->v()J

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    iput-wide v0, p0, Ll9/v;->e:J

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_4
    const-string v1, "UNSEEN"

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_5

    .line 108
    .line 109
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, p0, Ll9/v;->f:I

    .line 114
    .line 115
    :cond_5
    :goto_0
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    const/16 v1, 0x29

    .line 120
    .line 121
    if-ne v0, v1, :cond_0

    .line 122
    .line 123
    return-void

    .line 124
    :cond_6
    new-instance p1, Lj9/j;

    .line 125
    .line 126
    const-string v0, "parse error in STATUS"

    .line 127
    .line 128
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p1
.end method

.method public static a(Ll9/v;Ll9/v;)V
    .locals 6

    .line 1
    iget v0, p1, Ll9/v;->b:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iput v0, p0, Ll9/v;->b:I

    .line 7
    .line 8
    :cond_0
    iget v0, p1, Ll9/v;->c:I

    .line 9
    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    iput v0, p0, Ll9/v;->c:I

    .line 13
    .line 14
    :cond_1
    iget-wide v2, p1, Ll9/v;->d:J

    .line 15
    .line 16
    const-wide/16 v4, -0x1

    .line 17
    .line 18
    cmp-long v0, v2, v4

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iput-wide v2, p0, Ll9/v;->d:J

    .line 23
    .line 24
    :cond_2
    iget-wide v2, p1, Ll9/v;->e:J

    .line 25
    .line 26
    cmp-long v0, v2, v4

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iput-wide v2, p0, Ll9/v;->e:J

    .line 31
    .line 32
    :cond_3
    iget p1, p1, Ll9/v;->f:I

    .line 33
    .line 34
    if-eq p1, v1, :cond_4

    .line 35
    .line 36
    iput p1, p0, Ll9/v;->f:I

    .line 37
    .line 38
    :cond_4
    return-void
.end method
