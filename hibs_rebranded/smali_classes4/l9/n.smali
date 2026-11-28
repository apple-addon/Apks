.class public Ll9/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:I = 0x3


# instance fields
.field public a:Ljava/lang/String;

.field public b:C

.field public c:Z

.field public d:Z

.field public e:I

.field public f:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Ll9/j;)V
    .locals 8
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
    iput-object v0, p0, Ll9/n;->a:Ljava/lang/String;

    .line 6
    .line 7
    const/16 v0, 0x2f

    .line 8
    .line 9
    iput-char v0, p0, Ll9/n;->b:C

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ll9/n;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Ll9/n;->d:Z

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    iput v1, p0, Ll9/n;->e:I

    .line 18
    .line 19
    invoke-virtual {p1}, Ll9/j;->I()[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Ljava/util/Vector;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v3, 0x2

    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    :goto_0
    array-length v6, v1

    .line 34
    if-lt v5, v6, :cond_0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_0
    aget-object v6, v1, v5

    .line 38
    .line 39
    const-string v7, "\\Marked"

    .line 40
    .line 41
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    iput v0, p0, Ll9/n;->e:I

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    aget-object v6, v1, v5

    .line 51
    .line 52
    const-string v7, "\\Unmarked"

    .line 53
    .line 54
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_2

    .line 59
    .line 60
    iput v3, p0, Ll9/n;->e:I

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    aget-object v6, v1, v5

    .line 64
    .line 65
    const-string v7, "\\Noselect"

    .line 66
    .line 67
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_3

    .line 72
    .line 73
    iput-boolean v4, p0, Ll9/n;->d:Z

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    aget-object v6, v1, v5

    .line 77
    .line 78
    const-string v7, "\\Noinferiors"

    .line 79
    .line 80
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_4

    .line 85
    .line 86
    iput-boolean v4, p0, Ll9/n;->c:Z

    .line 87
    .line 88
    :cond_4
    :goto_1
    aget-object v6, v1, v5

    .line 89
    .line 90
    invoke-virtual {v2, v6}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v5, v5, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    :goto_2
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    new-array v1, v1, [Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, p0, Ll9/n;->f:[Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    const/16 v2, 0x22

    .line 115
    .line 116
    if-ne v1, v2, :cond_7

    .line 117
    .line 118
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    int-to-char v1, v1

    .line 123
    iput-char v1, p0, Ll9/n;->b:C

    .line 124
    .line 125
    const/16 v2, 0x5c

    .line 126
    .line 127
    if-ne v1, v2, :cond_6

    .line 128
    .line 129
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    int-to-char v1, v1

    .line 134
    iput-char v1, p0, Ll9/n;->b:C

    .line 135
    .line 136
    :cond_6
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_7
    invoke-virtual {p1, v3}, Lj9/m;->B(I)V

    .line 141
    .line 142
    .line 143
    :goto_3
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Lj9/m;->r()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iput-object p1, p0, Ll9/n;->a:Ljava/lang/String;

    .line 151
    .line 152
    invoke-static {p1}, Ll9/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iput-object p1, p0, Ll9/n;->a:Ljava/lang/String;

    .line 157
    .line 158
    return-void
.end method
