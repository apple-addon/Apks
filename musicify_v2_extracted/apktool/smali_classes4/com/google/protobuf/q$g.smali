.class public final Lcom/google/protobuf/q$g;
.super Lcom/google/protobuf/q$i;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;
.implements Lcom/google/protobuf/D$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/q$g$b;,
        Lcom/google/protobuf/q$g$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/q$i;",
        "Ljava/lang/Comparable<",
        "Lcom/google/protobuf/q$g;",
        ">;",
        "Lcom/google/protobuf/D$c<",
        "Lcom/google/protobuf/q$g;",
        ">;"
    }
.end annotation


# static fields
.field public static final y:[Lcom/google/protobuf/T0$b;


# instance fields
.field public final a:I

.field public final b:Lcom/google/protobuf/p$g;

.field public final c:Ljava/lang/String;

.field public final d:Lcom/google/protobuf/q$h;

.field public final e:Lcom/google/protobuf/q$b;

.field public final f:Z

.field public g:Lcom/google/protobuf/q$g$c;

.field public h:Lcom/google/protobuf/q$b;

.field public j:Lcom/google/protobuf/q$b;

.field public final k:Lcom/google/protobuf/q$k;

.field public l:Lcom/google/protobuf/q$e;

.field public x:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/google/protobuf/T0$b;->values()[Lcom/google/protobuf/T0$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/google/protobuf/q$g;->y:[Lcom/google/protobuf/T0$b;

    .line 6
    .line 7
    invoke-static {}, Lcom/google/protobuf/q$g$c;->a()[Lcom/google/protobuf/q$g$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v0, v0

    .line 12
    invoke-static {}, Lcom/google/protobuf/p$g$d;->values()[Lcom/google/protobuf/p$g$d;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v1, v1

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 21
    .line 22
    const-string v1, "descriptor.proto has a new declared type but Descriptors.java wasn\'t updated."

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public constructor <init>(Lcom/google/protobuf/p$g;Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;IZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/q$i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p4, p0, Lcom/google/protobuf/q$g;->a:I

    .line 5
    .line 6
    iput-object p1, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    invoke-static {p2, p3, p4}, Lcom/google/protobuf/q;->a(Lcom/google/protobuf/q$h;Lcom/google/protobuf/q$b;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p4

    .line 16
    iput-object p4, p0, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->hasType()Z

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    if-eqz p4, :cond_1

    .line 25
    .line 26
    iget p4, p1, Lcom/google/protobuf/p$g;->e:I

    .line 27
    .line 28
    invoke-static {p4}, Lcom/google/protobuf/p$g$d;->a(I)Lcom/google/protobuf/p$g$d;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    if-nez p4, :cond_0

    .line 33
    .line 34
    sget-object p4, Lcom/google/protobuf/p$g$d;->TYPE_DOUBLE:Lcom/google/protobuf/p$g$d;

    .line 35
    .line 36
    :cond_0
    invoke-static {p4}, Lcom/google/protobuf/q$g$c;->g(Lcom/google/protobuf/p$g$d;)Lcom/google/protobuf/q$g$c;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    iput-object p4, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 41
    .line 42
    :cond_1
    iget-boolean p4, p1, Lcom/google/protobuf/p$g;->x:Z

    .line 43
    .line 44
    iput-boolean p4, p0, Lcom/google/protobuf/q$g;->f:Z

    .line 45
    .line 46
    iget p4, p1, Lcom/google/protobuf/p$g;->c:I

    .line 47
    .line 48
    if-lez p4, :cond_9

    .line 49
    .line 50
    const/4 p4, 0x0

    .line 51
    if-eqz p5, :cond_5

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->g()Z

    .line 54
    .line 55
    .line 56
    move-result p5

    .line 57
    if-eqz p5, :cond_4

    .line 58
    .line 59
    iput-object p4, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 60
    .line 61
    if-eqz p3, :cond_2

    .line 62
    .line 63
    iput-object p3, p0, Lcom/google/protobuf/q$g;->e:Lcom/google/protobuf/q$b;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iput-object p4, p0, Lcom/google/protobuf/q$g;->e:Lcom/google/protobuf/q$b;

    .line 67
    .line 68
    :goto_0
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->j()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_3

    .line 73
    .line 74
    iput-object p4, p0, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    new-instance p1, Lcom/google/protobuf/q$d;

    .line 78
    .line 79
    const-string p2, "FieldDescriptorProto.oneof_index set for extension field."

    .line 80
    .line 81
    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_4
    new-instance p1, Lcom/google/protobuf/q$d;

    .line 86
    .line 87
    const-string p2, "FieldDescriptorProto.extendee not set for extension field."

    .line 88
    .line 89
    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->g()Z

    .line 94
    .line 95
    .line 96
    move-result p5

    .line 97
    if-nez p5, :cond_8

    .line 98
    .line 99
    iput-object p3, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/google/protobuf/p$g;->j()Z

    .line 102
    .line 103
    .line 104
    move-result p5

    .line 105
    if-eqz p5, :cond_7

    .line 106
    .line 107
    iget p5, p1, Lcom/google/protobuf/p$g;->j:I

    .line 108
    .line 109
    if-ltz p5, :cond_6

    .line 110
    .line 111
    iget-object v0, p3, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 112
    .line 113
    iget-object v0, v0, Lcom/google/protobuf/p$a;->h:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-ge p5, v0, :cond_6

    .line 120
    .line 121
    invoke-virtual {p3}, Lcom/google/protobuf/q$b;->u()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    iget p1, p1, Lcom/google/protobuf/p$g;->j:I

    .line 126
    .line 127
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Lcom/google/protobuf/q$k;

    .line 132
    .line 133
    iput-object p1, p0, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 134
    .line 135
    iget p3, p1, Lcom/google/protobuf/q$k;->f:I

    .line 136
    .line 137
    add-int/lit8 p3, p3, 0x1

    .line 138
    .line 139
    iput p3, p1, Lcom/google/protobuf/q$k;->f:I

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    new-instance p1, Lcom/google/protobuf/q$d;

    .line 143
    .line 144
    new-instance p2, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    const-string p4, "FieldDescriptorProto.oneof_index is out of range for type "

    .line 147
    .line 148
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object p3, p3, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 152
    .line 153
    invoke-virtual {p3}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p1

    .line 168
    :cond_7
    iput-object p4, p0, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 169
    .line 170
    :goto_1
    iput-object p4, p0, Lcom/google/protobuf/q$g;->e:Lcom/google/protobuf/q$b;

    .line 171
    .line 172
    :goto_2
    iget-object p1, p2, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 173
    .line 174
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$c;->b(Lcom/google/protobuf/q$i;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_8
    new-instance p1, Lcom/google/protobuf/q$d;

    .line 179
    .line 180
    const-string p2, "FieldDescriptorProto.extendee set for non-extension field."

    .line 181
    .line 182
    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p1

    .line 186
    :cond_9
    new-instance p1, Lcom/google/protobuf/q$d;

    .line 187
    .line 188
    const-string p2, "Field numbers must be positive integers."

    .line 189
    .line 190
    invoke-direct {p1, p0, p2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p1
.end method

.method public static o(Lcom/google/protobuf/q$g;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/q$d;
        }
    .end annotation

    .line 1
    const-string v0, "Couldn\'t parse default value: "

    .line 2
    .line 3
    const-string v1, "Unknown enum default value: \""

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 6
    .line 7
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x1

    .line 12
    const-string v5, "\" is not a message type."

    .line 13
    .line 14
    iget-object v6, p0, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    const-string v7, "\""

    .line 17
    .line 18
    if-eqz v3, :cond_3

    .line 19
    .line 20
    iget-object v3, v6, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    sget-object v9, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 27
    .line 28
    invoke-virtual {v3, v8, p0, v9}, Lcom/google/protobuf/q$c;->e(Ljava/lang/String;Lcom/google/protobuf/q$i;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    instance-of v8, v3, Lcom/google/protobuf/q$b;

    .line 33
    .line 34
    if-eqz v8, :cond_2

    .line 35
    .line 36
    check-cast v3, Lcom/google/protobuf/q$b;

    .line 37
    .line 38
    iput-object v3, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 39
    .line 40
    iget v8, v2, Lcom/google/protobuf/p$g;->c:I

    .line 41
    .line 42
    iget-object v9, v3, Lcom/google/protobuf/q$b;->k:[I

    .line 43
    .line 44
    invoke-static {v9, v8}, Ljava/util/Arrays;->binarySearch([II)I

    .line 45
    .line 46
    .line 47
    move-result v9

    .line 48
    if-gez v9, :cond_0

    .line 49
    .line 50
    not-int v9, v9

    .line 51
    sub-int/2addr v9, v4

    .line 52
    :cond_0
    if-ltz v9, :cond_1

    .line 53
    .line 54
    iget-object v3, v3, Lcom/google/protobuf/q$b;->l:[I

    .line 55
    .line 56
    aget v3, v3, v9

    .line 57
    .line 58
    if-ge v8, v3, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 62
    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 69
    .line 70
    iget-object v3, v3, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v3, "\" does not declare "

    .line 76
    .line 77
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget v2, v2, Lcom/google/protobuf/p$g;->c:I

    .line 81
    .line 82
    const-string v3, " as an extension number."

    .line 83
    .line 84
    invoke-static {v2, v3, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v0

    .line 92
    :cond_2
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 93
    .line 94
    new-instance v1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->b()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v0

    .line 117
    :cond_3
    :goto_0
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->l()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_c

    .line 122
    .line 123
    iget-object v3, v6, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->e()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    sget-object v8, Lcom/google/protobuf/q$c$b;->TYPES_ONLY:Lcom/google/protobuf/q$c$b;

    .line 130
    .line 131
    invoke-virtual {v3, v6, p0, v8}, Lcom/google/protobuf/q$c;->e(Ljava/lang/String;Lcom/google/protobuf/q$i;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->hasType()Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-nez v6, :cond_6

    .line 140
    .line 141
    instance-of v6, v3, Lcom/google/protobuf/q$b;

    .line 142
    .line 143
    if-eqz v6, :cond_4

    .line 144
    .line 145
    sget-object v6, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 146
    .line 147
    iput-object v6, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_4
    instance-of v6, v3, Lcom/google/protobuf/q$e;

    .line 151
    .line 152
    if-eqz v6, :cond_5

    .line 153
    .line 154
    sget-object v6, Lcom/google/protobuf/q$g$c;->ENUM:Lcom/google/protobuf/q$g$c;

    .line 155
    .line 156
    iput-object v6, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_5
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 160
    .line 161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->e()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v2, "\" is not a type."

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_6
    :goto_1
    iget-object v6, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 187
    .line 188
    invoke-virtual {v6}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    sget-object v8, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 193
    .line 194
    if-ne v6, v8, :cond_9

    .line 195
    .line 196
    instance-of v6, v3, Lcom/google/protobuf/q$b;

    .line 197
    .line 198
    if-eqz v6, :cond_8

    .line 199
    .line 200
    check-cast v3, Lcom/google/protobuf/q$b;

    .line 201
    .line 202
    iput-object v3, p0, Lcom/google/protobuf/q$g;->j:Lcom/google/protobuf/q$b;

    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->f()Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    if-nez v3, :cond_7

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_7
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 212
    .line 213
    const-string v1, "Messages can\'t have default values."

    .line 214
    .line 215
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw v0

    .line 219
    :cond_8
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 220
    .line 221
    new-instance v1, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->e()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw v0

    .line 244
    :cond_9
    iget-object v5, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 245
    .line 246
    invoke-virtual {v5}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    sget-object v6, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 251
    .line 252
    if-ne v5, v6, :cond_b

    .line 253
    .line 254
    instance-of v5, v3, Lcom/google/protobuf/q$e;

    .line 255
    .line 256
    if-eqz v5, :cond_a

    .line 257
    .line 258
    check-cast v3, Lcom/google/protobuf/q$e;

    .line 259
    .line 260
    iput-object v3, p0, Lcom/google/protobuf/q$g;->l:Lcom/google/protobuf/q$e;

    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_a
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 264
    .line 265
    new-instance v1, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->e()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    const-string v2, "\" is not an enum type."

    .line 278
    .line 279
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    throw v0

    .line 290
    :cond_b
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 291
    .line 292
    const-string v1, "Field with primitive type has type_name."

    .line 293
    .line 294
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v0

    .line 298
    :cond_c
    iget-object v3, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 299
    .line 300
    invoke-virtual {v3}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    sget-object v5, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 305
    .line 306
    if-eq v3, v5, :cond_1f

    .line 307
    .line 308
    iget-object v3, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 309
    .line 310
    invoke-virtual {v3}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    sget-object v5, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 315
    .line 316
    if-eq v3, v5, :cond_1f

    .line 317
    .line 318
    :goto_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->d()Lcom/google/protobuf/p$h;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    iget-boolean v3, v3, Lcom/google/protobuf/p$h;->d:Z

    .line 323
    .line 324
    if-eqz v3, :cond_e

    .line 325
    .line 326
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->u()Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-eqz v3, :cond_d

    .line 331
    .line 332
    goto :goto_3

    .line 333
    :cond_d
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 334
    .line 335
    const-string v1, "[packed = true] can only be specified for repeated primitive fields."

    .line 336
    .line 337
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    throw v0

    .line 341
    :cond_e
    :goto_3
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->f()Z

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    const/4 v5, 0x0

    .line 346
    const/4 v6, 0x0

    .line 347
    if-eqz v3, :cond_18

    .line 348
    .line 349
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    if-nez v3, :cond_17

    .line 354
    .line 355
    const/16 v3, 0x22

    .line 356
    .line 357
    :try_start_0
    sget-object v7, Lcom/google/protobuf/q$a;->a:[I

    .line 358
    .line 359
    iget-object v8, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 360
    .line 361
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 362
    .line 363
    .line 364
    move-result v8

    .line 365
    aget v7, v7, v8
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 366
    .line 367
    const-string v8, "nan"

    .line 368
    .line 369
    const-string v9, "-inf"

    .line 370
    .line 371
    const-string v10, "inf"

    .line 372
    .line 373
    packed-switch v7, :pswitch_data_0

    .line 374
    .line 375
    .line 376
    goto/16 :goto_5

    .line 377
    .line 378
    :pswitch_0
    :try_start_1
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 379
    .line 380
    const-string v1, "Message type had default value."

    .line 381
    .line 382
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    throw v0

    .line 386
    :catch_0
    move-exception v0

    .line 387
    goto/16 :goto_4

    .line 388
    .line 389
    :pswitch_1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->l:Lcom/google/protobuf/q$e;

    .line 390
    .line 391
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    iget-object v6, v0, Lcom/google/protobuf/q$e;->c:Lcom/google/protobuf/q$h;

    .line 396
    .line 397
    iget-object v6, v6, Lcom/google/protobuf/q$h;->g:Lcom/google/protobuf/q$c;

    .line 398
    .line 399
    new-instance v7, Ljava/lang/StringBuilder;

    .line 400
    .line 401
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 402
    .line 403
    .line 404
    iget-object v0, v0, Lcom/google/protobuf/q$e;->b:Ljava/lang/String;

    .line 405
    .line 406
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const/16 v0, 0x2e

    .line 410
    .line 411
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    sget-object v4, Lcom/google/protobuf/q$c$b;->ALL_SYMBOLS:Lcom/google/protobuf/q$c$b;

    .line 422
    .line 423
    invoke-virtual {v6, v0, v4}, Lcom/google/protobuf/q$c;->c(Ljava/lang/String;Lcom/google/protobuf/q$c$b;)Lcom/google/protobuf/q$i;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    instance-of v4, v0, Lcom/google/protobuf/q$f;

    .line 428
    .line 429
    if-eqz v4, :cond_f

    .line 430
    .line 431
    move-object v5, v0

    .line 432
    check-cast v5, Lcom/google/protobuf/q$f;

    .line 433
    .line 434
    :cond_f
    iput-object v5, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 435
    .line 436
    if-eqz v5, :cond_10

    .line 437
    .line 438
    goto/16 :goto_5

    .line 439
    .line 440
    :cond_10
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 441
    .line 442
    new-instance v4, Ljava/lang/StringBuilder;

    .line 443
    .line 444
    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    throw v0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 465
    :pswitch_2
    :try_start_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
    invoke-static {v1}, Lcom/google/protobuf/G0;->d(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    iput-object v1, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;
    :try_end_2
    .catch Lcom/google/protobuf/G0$b; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 474
    .line 475
    goto/16 :goto_5

    .line 476
    .line 477
    :catch_1
    move-exception v1

    .line 478
    :try_start_3
    new-instance v4, Lcom/google/protobuf/q$d;

    .line 479
    .line 480
    new-instance v5, Ljava/lang/StringBuilder;

    .line 481
    .line 482
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    invoke-direct {v4, p0, v0}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v4, v1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 500
    .line 501
    .line 502
    throw v4

    .line 503
    :pswitch_3
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 508
    .line 509
    goto/16 :goto_5

    .line 510
    .line 511
    :pswitch_4
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 520
    .line 521
    goto/16 :goto_5

    .line 522
    .line 523
    :pswitch_5
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v0

    .line 531
    if-eqz v0, :cond_11

    .line 532
    .line 533
    const-wide/high16 v0, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 534
    .line 535
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 540
    .line 541
    goto/16 :goto_5

    .line 542
    .line 543
    :cond_11
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-eqz v0, :cond_12

    .line 552
    .line 553
    const-wide/high16 v0, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    .line 554
    .line 555
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 560
    .line 561
    goto/16 :goto_5

    .line 562
    .line 563
    :cond_12
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_13

    .line 572
    .line 573
    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    .line 574
    .line 575
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 580
    .line 581
    goto/16 :goto_5

    .line 582
    .line 583
    :cond_13
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    invoke-static {v0}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 592
    .line 593
    goto/16 :goto_5

    .line 594
    .line 595
    :pswitch_6
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    if-eqz v0, :cond_14

    .line 604
    .line 605
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 606
    .line 607
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 612
    .line 613
    goto/16 :goto_5

    .line 614
    .line 615
    :cond_14
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    move-result v0

    .line 623
    if-eqz v0, :cond_15

    .line 624
    .line 625
    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 626
    .line 627
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 628
    .line 629
    .line 630
    move-result-object v0

    .line 631
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 632
    .line 633
    goto/16 :goto_5

    .line 634
    .line 635
    :cond_15
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    if-eqz v0, :cond_16

    .line 644
    .line 645
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 646
    .line 647
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 652
    .line 653
    goto/16 :goto_5

    .line 654
    .line 655
    :cond_16
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v0

    .line 659
    invoke-static {v0}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 664
    .line 665
    goto/16 :goto_5

    .line 666
    .line 667
    :pswitch_7
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    invoke-static {v0, v6, v4}, Lcom/google/protobuf/G0;->c(Ljava/lang/String;ZZ)J

    .line 672
    .line 673
    .line 674
    move-result-wide v0

    .line 675
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 680
    .line 681
    goto/16 :goto_5

    .line 682
    .line 683
    :pswitch_8
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    invoke-static {v0, v4, v4}, Lcom/google/protobuf/G0;->c(Ljava/lang/String;ZZ)J

    .line 688
    .line 689
    .line 690
    move-result-wide v0

    .line 691
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 696
    .line 697
    goto/16 :goto_5

    .line 698
    .line 699
    :pswitch_9
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-static {v0, v6, v6}, Lcom/google/protobuf/G0;->c(Ljava/lang/String;ZZ)J

    .line 704
    .line 705
    .line 706
    move-result-wide v0

    .line 707
    long-to-int v0, v0

    .line 708
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 713
    .line 714
    goto :goto_5

    .line 715
    :pswitch_a
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    invoke-static {v0, v4, v6}, Lcom/google/protobuf/G0;->c(Ljava/lang/String;ZZ)J

    .line 720
    .line 721
    .line 722
    move-result-wide v0

    .line 723
    long-to-int v0, v0

    .line 724
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_0

    .line 729
    .line 730
    goto :goto_5

    .line 731
    :goto_4
    new-instance v1, Lcom/google/protobuf/q$d;

    .line 732
    .line 733
    new-instance v4, Ljava/lang/StringBuilder;

    .line 734
    .line 735
    const-string v5, "Could not parse default value: \""

    .line 736
    .line 737
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->a()Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object v2

    .line 744
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 745
    .line 746
    .line 747
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 748
    .line 749
    .line 750
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object v2

    .line 754
    invoke-direct {v1, p0, v2}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 758
    .line 759
    .line 760
    throw v1

    .line 761
    :cond_17
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 762
    .line 763
    const-string v1, "Repeated fields cannot have default values."

    .line 764
    .line 765
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 766
    .line 767
    .line 768
    throw v0

    .line 769
    :cond_18
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 770
    .line 771
    .line 772
    move-result v0

    .line 773
    if-eqz v0, :cond_19

    .line 774
    .line 775
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 776
    .line 777
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 778
    .line 779
    goto :goto_5

    .line 780
    :cond_19
    sget-object v0, Lcom/google/protobuf/q$a;->b:[I

    .line 781
    .line 782
    iget-object v1, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 783
    .line 784
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 785
    .line 786
    .line 787
    move-result-object v1

    .line 788
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 789
    .line 790
    .line 791
    move-result v1

    .line 792
    aget v0, v0, v1

    .line 793
    .line 794
    if-eq v0, v4, :cond_1b

    .line 795
    .line 796
    const/4 v1, 0x2

    .line 797
    if-eq v0, v1, :cond_1a

    .line 798
    .line 799
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 800
    .line 801
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 802
    .line 803
    .line 804
    move-result-object v0

    .line 805
    invoke-static {v0}, Lcom/google/protobuf/q$g$b;->a(Lcom/google/protobuf/q$g$b;)Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v0

    .line 809
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 810
    .line 811
    goto :goto_5

    .line 812
    :cond_1a
    iput-object v5, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 813
    .line 814
    goto :goto_5

    .line 815
    :cond_1b
    iget-object v0, p0, Lcom/google/protobuf/q$g;->l:Lcom/google/protobuf/q$e;

    .line 816
    .line 817
    invoke-virtual {v0}, Lcom/google/protobuf/q$e;->q()Ljava/util/List;

    .line 818
    .line 819
    .line 820
    move-result-object v0

    .line 821
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    iput-object v0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 826
    .line 827
    :goto_5
    iget-object v0, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 828
    .line 829
    if-eqz v0, :cond_1e

    .line 830
    .line 831
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 832
    .line 833
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 838
    .line 839
    if-eqz v0, :cond_1e

    .line 840
    .line 841
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->g()Z

    .line 842
    .line 843
    .line 844
    move-result v0

    .line 845
    if-eqz v0, :cond_1d

    .line 846
    .line 847
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->t()Z

    .line 848
    .line 849
    .line 850
    move-result v0

    .line 851
    if-eqz v0, :cond_1c

    .line 852
    .line 853
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 854
    .line 855
    sget-object v1, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 856
    .line 857
    if-ne v0, v1, :cond_1c

    .line 858
    .line 859
    goto :goto_6

    .line 860
    :cond_1c
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 861
    .line 862
    const-string v1, "Extensions of MessageSets must be optional messages."

    .line 863
    .line 864
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    throw v0

    .line 868
    :cond_1d
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 869
    .line 870
    const-string v1, "MessageSets cannot have fields, only extensions."

    .line 871
    .line 872
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    throw v0

    .line 876
    :cond_1e
    :goto_6
    return-void

    .line 877
    :cond_1f
    new-instance v0, Lcom/google/protobuf/q$d;

    .line 878
    .line 879
    const-string v1, "Field with message or enum type missing type_name."

    .line 880
    .line 881
    invoke-direct {v0, p0, v1}, Lcom/google/protobuf/q$d;-><init>(Lcom/google/protobuf/q$i;Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    throw v0

    .line 885
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/q$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Lcom/google/protobuf/q$g;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 10
    .line 11
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 12
    .line 13
    iget-object p1, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 14
    .line 15
    iget p1, p1, Lcom/google/protobuf/p$g;->c:I

    .line 16
    .line 17
    sub-int/2addr p0, p1

    .line 18
    return p0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string p1, "FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type."

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getNumber()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 4
    .line 5
    return p0
.end method

.method public final h()Lcom/google/protobuf/T0$c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/T0$b;->a()Lcom/google/protobuf/T0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/p$g;->d:I

    .line 4
    .line 5
    invoke-static {p0}, Lcom/google/protobuf/p$g$c;->a(I)Lcom/google/protobuf/p$g$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/google/protobuf/p$g$c;->LABEL_OPTIONAL:Lcom/google/protobuf/p$g$c;

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lcom/google/protobuf/p$g$c;->LABEL_REPEATED:Lcom/google/protobuf/p$g$c;

    .line 14
    .line 15
    if-ne p0, v0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final j()Lcom/google/protobuf/T0$b;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    sget-object v0, Lcom/google/protobuf/q$g;->y:[Lcom/google/protobuf/T0$b;

    .line 8
    .line 9
    aget-object p0, v0, p0

    .line 10
    .line 11
    return-object p0
.end method

.method public final k()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v2, Lcom/google/protobuf/q$h$a;->PROTO2:Lcom/google/protobuf/q$h$a;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 18
    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->d()Lcom/google/protobuf/p$h;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-boolean p0, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 26
    .line 27
    return p0

    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->d()Lcom/google/protobuf/p$h;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/google/protobuf/p$h;->e()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/p$g;->d()Lcom/google/protobuf/p$h;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iget-boolean p0, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 43
    .line 44
    if-eqz p0, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return v1

    .line 48
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 49
    return p0
.end method

.method public final l(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/g0;)Lcom/google/protobuf/g0$a;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/d0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/google/protobuf/d0;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final n()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/protobuf/q$g;->x:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string v0, "FieldDescriptor.getDefaultValue() called on an embedded message field."

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final q()Lcom/google/protobuf/q$e;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/protobuf/q$g;->l:Lcom/google/protobuf/q$e;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "This field is not of enum type. ("

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, ")"

    .line 26
    .line 27
    invoke-static {v1, p0, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public final r()Lcom/google/protobuf/q$b;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/protobuf/q$g;->j:Lcom/google/protobuf/q$b;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "This field is not of message type. ("

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, ")"

    .line 26
    .line 27
    invoke-static {v1, p0, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public final s()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    iget-object p0, p0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-boolean p0, p0, Lcom/google/protobuf/p$k;->f:Z

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final t()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/p$g;->d:I

    .line 4
    .line 5
    invoke-static {p0}, Lcom/google/protobuf/p$g$c;->a(I)Lcom/google/protobuf/p$g$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/google/protobuf/p$g$c;->LABEL_OPTIONAL:Lcom/google/protobuf/p$g$c;

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lcom/google/protobuf/p$g$c;->LABEL_OPTIONAL:Lcom/google/protobuf/p$g$c;

    .line 14
    .line 15
    if-ne p0, v0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final u()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/T0$b;->g()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final v()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/protobuf/p$g;->d:I

    .line 4
    .line 5
    invoke-static {p0}, Lcom/google/protobuf/p$g$c;->a(I)Lcom/google/protobuf/p$g$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/google/protobuf/p$g$c;->LABEL_OPTIONAL:Lcom/google/protobuf/p$g$c;

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lcom/google/protobuf/p$g$c;->LABEL_REQUIRED:Lcom/google/protobuf/p$g$c;

    .line 14
    .line 15
    if-ne p0, v0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final w()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/q$g$c;->STRING:Lcom/google/protobuf/q$g$c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->f:Z

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return v1

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/q$g;->d:Lcom/google/protobuf/q$h;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/protobuf/q$h;->r()Lcom/google/protobuf/q$h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v2, Lcom/google/protobuf/q$h$a;->PROTO3:Lcom/google/protobuf/q$h$a;

    .line 30
    .line 31
    if-ne v0, v2, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/q$h;->a:Lcom/google/protobuf/p$i;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-boolean p0, p0, Lcom/google/protobuf/p$j;->g:Z

    .line 41
    .line 42
    return p0
.end method
