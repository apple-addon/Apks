.class public final Lxd/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final i:[Lxd/c;


# instance fields
.field public final a:Lud/n;

.field public b:Lod/u;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lxd/c;",
            ">;"
        }
    .end annotation
.end field

.field public d:[Lxd/c;

.field public e:Lxd/a;

.field public f:Ljava/lang/Object;

.field public g:Lud/g;

.field public h:Lyd/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lxd/c;

    .line 3
    .line 4
    sput-object v0, Lxd/e;->i:[Lxd/c;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lud/n;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lxd/e;->c:Ljava/util/List;

    .line 7
    .line 8
    iput-object p1, p0, Lxd/e;->a:Lud/n;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lxd/d;
    .locals 6

    .line 1
    iget-object v0, p0, Lxd/e;->c:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lxd/e;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    new-array v1, v1, [Lxd/c;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, [Lxd/c;

    .line 25
    .line 26
    iget-object v1, p0, Lxd/e;->b:Lod/u;

    .line 27
    .line 28
    sget-object v2, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lqd/f;->g(Lod/n;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_4

    .line 35
    .line 36
    array-length v1, v0

    .line 37
    const/4 v2, 0x0

    .line 38
    :goto_0
    if-ge v2, v1, :cond_4

    .line 39
    .line 40
    aget-object v3, v0, v2

    .line 41
    .line 42
    iget-object v4, p0, Lxd/e;->b:Lod/u;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object v5, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 48
    .line 49
    invoke-virtual {v4, v5}, Lqd/f;->g(Lod/n;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iget-object v3, v3, Lxd/c;->h:Lud/g;

    .line 54
    .line 55
    invoke-virtual {v3}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-static {v3, v4}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 62
    .line 63
    .line 64
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    :goto_1
    iget-object v0, p0, Lxd/e;->e:Lxd/a;

    .line 68
    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    iget-object v0, p0, Lxd/e;->h:Lyd/j;

    .line 72
    .line 73
    if-nez v0, :cond_3

    .line 74
    .line 75
    const/4 p0, 0x0

    .line 76
    return-object p0

    .line 77
    :cond_3
    sget-object v0, Lxd/e;->i:[Lxd/c;

    .line 78
    .line 79
    :cond_4
    iget-object v1, p0, Lxd/e;->d:[Lxd/c;

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    array-length v1, v1

    .line 84
    iget-object v2, p0, Lxd/e;->c:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-ne v1, v2, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    iget-object v1, p0, Lxd/e;->c:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object p0, p0, Lxd/e;->d:[Lxd/c;

    .line 106
    .line 107
    array-length p0, p0

    .line 108
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    filled-new-array {v1, p0}, [Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v1, "Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)"

    .line 117
    .line 118
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v0

    .line 126
    :cond_6
    :goto_2
    iget-object v1, p0, Lxd/e;->e:Lxd/a;

    .line 127
    .line 128
    if-eqz v1, :cond_7

    .line 129
    .line 130
    iget-object v2, p0, Lxd/e;->b:Lod/u;

    .line 131
    .line 132
    sget-object v3, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Lqd/f;->g(Lod/n;)Z

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    iget-object v1, v1, Lxd/a;->b:Lud/g;

    .line 139
    .line 140
    invoke-virtual {v1}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    if-eqz v1, :cond_7

    .line 145
    .line 146
    invoke-static {v1, v2}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 147
    .line 148
    .line 149
    :cond_7
    iget-object v1, p0, Lxd/e;->g:Lud/g;

    .line 150
    .line 151
    if-eqz v1, :cond_8

    .line 152
    .line 153
    iget-object v1, p0, Lxd/e;->b:Lod/u;

    .line 154
    .line 155
    sget-object v2, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Lqd/f;->g(Lod/n;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_8

    .line 162
    .line 163
    iget-object v1, p0, Lxd/e;->g:Lud/g;

    .line 164
    .line 165
    iget-object v2, p0, Lxd/e;->b:Lod/u;

    .line 166
    .line 167
    sget-object v3, Lod/n;->OVERRIDE_PUBLIC_ACCESS_MODIFIERS:Lod/n;

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Lqd/f;->g(Lod/n;)Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    invoke-virtual {v1}, Lud/g;->j1()Ljava/lang/reflect/Member;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    invoke-static {v1, v2}, LBd/g;->c(Ljava/lang/reflect/Member;Z)V

    .line 180
    .line 181
    .line 182
    :cond_8
    new-instance v1, Lxd/d;

    .line 183
    .line 184
    iget-object v2, p0, Lxd/e;->a:Lud/n;

    .line 185
    .line 186
    iget-object v2, v2, Lod/b;->a:Lod/g;

    .line 187
    .line 188
    iget-object v3, p0, Lxd/e;->d:[Lxd/c;

    .line 189
    .line 190
    invoke-direct {v1, v2, p0, v0, v3}, Lzd/d;-><init>(Lod/g;Lxd/e;[Lxd/c;[Lxd/c;)V

    .line 191
    .line 192
    .line 193
    return-object v1
.end method
