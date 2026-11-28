.class public Ll9/q$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll9/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:C


# direct methods
.method public constructor <init>(Lj9/m;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x28

    .line 9
    .line 10
    if-ne v0, v1, :cond_7

    .line 11
    .line 12
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ll9/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Ll9/q$a;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/16 v1, 0x22

    .line 30
    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    int-to-char v0, v0

    .line 41
    iput-char v0, p0, Ll9/q$a;->b:C

    .line 42
    .line 43
    const/16 v2, 0x5c

    .line 44
    .line 45
    if-ne v0, v2, :cond_0

    .line 46
    .line 47
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    int-to-char v0, v0

    .line 52
    iput-char v0, p0, Ll9/q$a;->b:C

    .line 53
    .line 54
    :cond_0
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-ne v0, v1, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance p1, Lj9/l;

    .line 62
    .line 63
    const-string v0, "Missing \'\"\' at end of QUOTED_CHAR"

    .line 64
    .line 65
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1

    .line 69
    :cond_2
    invoke-virtual {p1}, Lj9/m;->p()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    const-string v1, "NIL"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_5

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    iput-char v0, p0, Ll9/q$a;->b:C

    .line 85
    .line 86
    :goto_0
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/16 v1, 0x29

    .line 91
    .line 92
    if-eq v0, v1, :cond_3

    .line 93
    .line 94
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Lj9/m;->z()[Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    :cond_3
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-ne p1, v1, :cond_4

    .line 111
    .line 112
    return-void

    .line 113
    :cond_4
    new-instance p1, Lj9/l;

    .line 114
    .line 115
    const-string v0, "Missing \')\' at end of Namespace"

    .line 116
    .line 117
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1

    .line 121
    :cond_5
    new-instance p1, Lj9/l;

    .line 122
    .line 123
    new-instance v1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    const-string v2, "Expected NIL, got "

    .line 126
    .line 127
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p1

    .line 141
    :cond_6
    new-instance p1, Lj9/l;

    .line 142
    .line 143
    const-string v0, "Expected NIL, got null"

    .line 144
    .line 145
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p1

    .line 149
    :cond_7
    new-instance p1, Lj9/l;

    .line 150
    .line 151
    const-string v0, "Missing \'(\' at start of Namespace"

    .line 152
    .line 153
    invoke-direct {p1, v0}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p1
.end method
