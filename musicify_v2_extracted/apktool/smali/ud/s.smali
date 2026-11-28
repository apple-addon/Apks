.class public final Lud/s;
.super Lod/a;
.source "MusicApp"


# static fields
.field public static final c:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Ltd/a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public transient a:LBd/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LBd/j<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-class v6, Lhd/f;

    .line 2
    .line 3
    const-class v7, Lhd/q;

    .line 4
    .line 5
    const-class v0, Lpd/e;

    .line 6
    .line 7
    const-class v1, Lhd/E;

    .line 8
    .line 9
    const-class v2, Lhd/i;

    .line 10
    .line 11
    const-class v3, Lhd/A;

    .line 12
    .line 13
    const-class v4, Lhd/v;

    .line 14
    .line 15
    const-class v5, Lhd/C;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lud/s;->c:[Ljava/lang/Class;

    .line 22
    .line 23
    const-class v7, Lhd/q;

    .line 24
    .line 25
    const-class v8, Lhd/r;

    .line 26
    .line 27
    const-class v1, Lpd/c;

    .line 28
    .line 29
    const-class v2, Lhd/E;

    .line 30
    .line 31
    const-class v3, Lhd/i;

    .line 32
    .line 33
    const-class v4, Lhd/A;

    .line 34
    .line 35
    const-class v5, Lhd/C;

    .line 36
    .line 37
    const-class v6, Lhd/f;

    .line 38
    .line 39
    filled-new-array/range {v1 .. v8}, [Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lud/s;->d:[Ljava/lang/Class;

    .line 44
    .line 45
    :try_start_0
    sget-object v0, Ltd/a;->a:Ltd/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    const/4 v0, 0x0

    .line 49
    :goto_0
    sput-object v0, Lud/s;->e:Ltd/a;

    .line 50
    .line 51
    return-void
.end method

.method public static c0(Lqd/f;Lde/f;Lod/g;)Lvd/c;
    .locals 3

    .line 1
    const-class p2, Lhd/A;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Lhd/A;

    .line 8
    .line 9
    const-class v0, Lpd/g;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lpd/g;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    if-nez p2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v0}, Lpd/g;->value()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Lqd/f;->e()V

    .line 28
    .line 29
    .line 30
    sget-object v2, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Lqd/f;->g(Lod/n;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-static {v0, v2}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lvd/c;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    if-nez p2, :cond_2

    .line 44
    .line 45
    :goto_0
    return-object v1

    .line 46
    :cond_2
    invoke-interface {p2}, Lhd/A;->use()Lhd/A$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v2, Lhd/A$b;->NONE:Lhd/A$b;

    .line 51
    .line 52
    if-ne v0, v2, :cond_4

    .line 53
    .line 54
    new-instance p0, Lwd/i;

    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    iput-object v2, p0, Lwd/i;->a:Lhd/A$b;

    .line 62
    .line 63
    iput-object v1, p0, Lwd/i;->d:Lvd/b;

    .line 64
    .line 65
    invoke-virtual {v2}, Lhd/A$b;->a()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lwd/i;->c:Ljava/lang/String;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    const-string p1, "idType cannot be null"

    .line 75
    .line 76
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_4
    new-instance v0, Lwd/i;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    :goto_1
    const-class v2, Lpd/f;

    .line 86
    .line 87
    invoke-virtual {p1, v2}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, Lpd/f;

    .line 92
    .line 93
    if-nez v2, :cond_5

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    invoke-interface {v2}, Lpd/f;->value()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p0}, Lqd/f;->e()V

    .line 101
    .line 102
    .line 103
    sget-object v2, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lqd/f;->g(Lod/n;)Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    invoke-static {v1, p0}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    move-object v1, p0

    .line 114
    check-cast v1, Lvd/b;

    .line 115
    .line 116
    :goto_2
    invoke-interface {p2}, Lhd/A;->use()Lhd/A$b;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-interface {v0, p0, v1}, Lvd/c;->b(Lhd/A$b;Lvd/b;)Lwd/i;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-interface {p2}, Lhd/A;->include()Lhd/A$a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sget-object v1, Lhd/A$a;->EXTERNAL_PROPERTY:Lhd/A$a;

    .line 129
    .line 130
    if-ne v0, v1, :cond_6

    .line 131
    .line 132
    instance-of p1, p1, Lud/a;

    .line 133
    .line 134
    if-eqz p1, :cond_6

    .line 135
    .line 136
    sget-object v0, Lhd/A$a;->PROPERTY:Lhd/A$a;

    .line 137
    .line 138
    :cond_6
    if-eqz v0, :cond_a

    .line 139
    .line 140
    iput-object v0, p0, Lwd/i;->b:Lhd/A$a;

    .line 141
    .line 142
    invoke-interface {p2}, Lhd/A;->property()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    if-eqz p1, :cond_7

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_8

    .line 153
    .line 154
    :cond_7
    iget-object p1, p0, Lwd/i;->a:Lhd/A$b;

    .line 155
    .line 156
    invoke-virtual {p1}, Lhd/A$b;->a()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    :cond_8
    iput-object p1, p0, Lwd/i;->c:Ljava/lang/String;

    .line 161
    .line 162
    invoke-interface {p2}, Lhd/A;->defaultImpl()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const-class v0, Lhd/A$c;

    .line 167
    .line 168
    if-eq p1, v0, :cond_9

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/Class;->isAnnotation()Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    :cond_9
    invoke-interface {p2}, Lhd/A;->visible()Z

    .line 175
    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 179
    .line 180
    const-string p1, "includeAs cannot be null"

    .line 181
    .line 182
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p0
.end method

.method public static d0(Ljava/lang/Class;Ljava/lang/Class;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, LBd/g;->p(Ljava/lang/Class;)Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-ne p0, p1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {p0}, LBd/g;->p(Ljava/lang/Class;)Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-ne p1, p0, :cond_1

    .line 25
    .line 26
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method


# virtual methods
.method public final A(Lqd/f;Lud/g;Lod/g;)Lvd/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Lud/g;",
            "Lod/g;",
            ")",
            "Lvd/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lod/g;->x1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p3}, Lde/f;->Y0()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p1, p2, p3}, Lud/s;->c0(Lqd/f;Lde/f;Lod/g;)Lvd/c;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final B(Lud/g;)Lod/a$a;
    .locals 0

    .line 1
    const-class p0, Lhd/q;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/q;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/q;->value()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    new-instance p0, Lod/a$a;

    .line 15
    .line 16
    sget-object p1, Lod/a$a$a;->MANAGED_REFERENCE:Lod/a$a$a;

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lod/a$a;-><init>(Lod/a$a$a;)V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const-class p0, Lhd/f;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lhd/f;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Lhd/f;->value()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    new-instance p0, Lod/a$a;

    .line 36
    .line 37
    sget-object p1, Lod/a$a$a;->BACK_REFERENCE:Lod/a$a$a;

    .line 38
    .line 39
    invoke-direct {p0, p1}, Lod/a$a;-><init>(Lod/a$a$a;)V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return-object p0
.end method

.method public final C(Lud/a;)Lod/r;
    .locals 2

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lhd/w;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lhd/w;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    invoke-interface {p0}, Lhd/w;->namespace()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, v0

    .line 29
    :goto_0
    invoke-interface {p0}, Lhd/w;->value()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0, p1}, Lod/r;->b(Ljava/lang/String;Ljava/lang/String;)Lod/r;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public final D(Lud/g;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-interface {p0}, Lpd/e;->contentConverter()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :cond_1
    move-object p0, p1

    .line 26
    :cond_2
    if-eqz p0, :cond_4

    .line 27
    .line 28
    const-class v0, LBd/h$a;

    .line 29
    .line 30
    if-ne p0, v0, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    return-object p0

    .line 34
    :cond_4
    :goto_0
    return-object p1
.end method

.method public final E(Lde/f;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-interface {p0}, Lpd/e;->converter()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-static {p0}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :cond_1
    move-object p0, p1

    .line 26
    :cond_2
    if-eqz p0, :cond_4

    .line 27
    .line 28
    const-class v0, LBd/h$a;

    .line 29
    .line 30
    if-ne p0, v0, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    return-object p0

    .line 34
    :cond_4
    :goto_0
    return-object p1
.end method

.method public final F(Lud/a;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lhd/u;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lhd/u;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Lhd/u;->value()[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final G(Lde/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/u;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/u;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/u;->alphabetic()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final H(Lde/f;)Lpd/e$b;
    .locals 0

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lpd/e;->typing()Lpd/e$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final I(Lde/f;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lpd/e;->using()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-class v0, Lod/l$a;

    .line 16
    .line 17
    if-eq p0, v0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const-class p0, Lhd/v;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lhd/v;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Lhd/v;->value()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lde/f;->T0()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance p1, Lzd/F;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-direct {p1, v0, p0}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    return-object p0
.end method

.method public final J(Lud/g;)Lhd/x$a;
    .locals 2

    .line 1
    const-class p0, Lhd/x;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/x;

    .line 8
    .line 9
    sget-object p1, Lhd/x$a;->c:Lhd/x$a;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-interface {p0}, Lhd/x;->nulls()Lhd/F;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p0}, Lhd/x;->contentNulls()Lhd/F;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lhd/F;->DEFAULT:Lhd/F;

    .line 25
    .line 26
    :cond_1
    if-nez p0, :cond_2

    .line 27
    .line 28
    sget-object p0, Lhd/F;->DEFAULT:Lhd/F;

    .line 29
    .line 30
    :cond_2
    sget-object v1, Lhd/F;->DEFAULT:Lhd/F;

    .line 31
    .line 32
    if-ne v0, v1, :cond_3

    .line 33
    .line 34
    if-ne p0, v1, :cond_3

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_3
    new-instance p1, Lhd/x$a;

    .line 38
    .line 39
    invoke-direct {p1, v0, p0}, Lhd/x$a;-><init>(Lhd/F;Lhd/F;)V

    .line 40
    .line 41
    .line 42
    return-object p1
.end method

.method public final K(Lde/f;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lde/f;",
            ")",
            "Ljava/util/List<",
            "Lvd/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lhd/y;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/y;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/y;->value()[Lhd/y$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, Ljava/util/ArrayList;

    .line 18
    .line 19
    array-length v0, p0

    .line 20
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    array-length v0, p0

    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-ge v1, v0, :cond_1

    .line 26
    .line 27
    aget-object v2, p0, v1

    .line 28
    .line 29
    new-instance v3, Lvd/a;

    .line 30
    .line 31
    invoke-interface {v2}, Lhd/y$a;->value()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-interface {v2}, Lhd/y$a;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v3, v4, v2}, Lvd/a;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-object p1
.end method

.method public final L(Lud/a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lhd/B;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lhd/B;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Lhd/B;->value()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final M(Lod/g;Lod/u;Lud/a;)Lvd/c;
    .locals 0

    .line 1
    invoke-static {p2, p3, p1}, Lud/s;->c0(Lqd/f;Lde/f;Lod/g;)Lvd/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final N(Lud/g;)LBd/n;
    .locals 4

    .line 1
    const-class p0, Lhd/C;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/C;

    .line 8
    .line 9
    if-eqz p0, :cond_6

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/C;->enabled()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-interface {p0}, Lhd/C;->prefix()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0}, Lhd/C;->suffix()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-lez v2, :cond_1

    .line 35
    .line 36
    move v2, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v2, v0

    .line 39
    :goto_0
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-lez v3, :cond_2

    .line 46
    .line 47
    move v0, v1

    .line 48
    :cond_2
    if-eqz v2, :cond_4

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    new-instance v0, LBd/k;

    .line 53
    .line 54
    invoke-direct {v0, p1, p0}, LBd/k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    new-instance p0, LBd/l;

    .line 59
    .line 60
    invoke-direct {p0, p1}, LBd/l;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_4
    if-eqz v0, :cond_5

    .line 65
    .line 66
    new-instance p1, LBd/m;

    .line 67
    .line 68
    invoke-direct {p1, p0}, LBd/m;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-object p1

    .line 72
    :cond_5
    sget-object p0, LBd/n;->a:LBd/n$b;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_6
    :goto_1
    const/4 p0, 0x0

    .line 76
    return-object p0
.end method

.method public final O(Lde/f;)[Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lde/f;",
            ")[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    const-class p0, Lhd/E;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/E;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/E;->value()[Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final P(Lud/h;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/c;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/c;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/c;->enabled()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final Q(Lud/h;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class p0, Lhd/c;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->l1(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final R(Lud/g;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/d;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/d;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/d;->enabled()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final S(Lud/g;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/D;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/D;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/D;->value()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final T(Lud/h;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class p0, Lhd/D;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/D;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/D;->value()Z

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

.method public final U(Lde/f;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class v0, Lhd/g;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lhd/g;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lhd/g;->mode()Lhd/g$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lhd/g$a;->DISABLED:Lhd/g$a;

    .line 16
    .line 17
    if-eq p0, p1, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    iget-boolean p0, p0, Lud/s;->b:Z

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    instance-of p0, p1, Lud/c;

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    sget-object p0, Lud/s;->e:Ltd/a;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ltd/a;->d(Lde/f;)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final V(Lud/g;)Z
    .locals 0

    .line 1
    const-class p0, Lhd/m;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/m;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/m;->value()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    sget-object p0, Lud/s;->e:Ltd/a;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ltd/a;->b(Lud/g;)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final W(Lud/g;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/s;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/s;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/s;->required()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final X(Ljava/lang/annotation/Annotation;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lud/s;->a:LBd/j;

    .line 6
    .line 7
    iget-object v0, v0, LBd/j;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    const-class v0, Lhd/a;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object p0, p0, Lud/s;->a:LBd/j;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v0}, LBd/j;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    return p0
.end method

.method public final Y(Lud/a;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lhd/o;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lhd/o;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Lhd/o;->value()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final Z(Lud/g;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Lhd/z;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->l1(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final a(Lqd/f;Lud/a;Ljava/util/ArrayList;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    iget-object v3, v1, Lud/a;->k:LBd/a;

    .line 8
    .line 9
    const-class v4, Lpd/b;

    .line 10
    .line 11
    invoke-interface {v3, v4}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Lpd/b;

    .line 16
    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_9

    .line 20
    .line 21
    :cond_0
    invoke-interface {v3}, Lpd/b;->prepend()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-interface {v3}, Lpd/b;->attrs()[Lpd/b$a;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    array-length v6, v5

    .line 30
    const/4 v8, 0x0

    .line 31
    move v9, v8

    .line 32
    const/4 v10, 0x0

    .line 33
    :goto_0
    iget-object v11, v1, Lud/a;->c:Ljava/lang/Class;

    .line 34
    .line 35
    if-ge v9, v6, :cond_8

    .line 36
    .line 37
    if-nez v10, :cond_1

    .line 38
    .line 39
    const-class v10, Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v0, v10}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    :cond_1
    aget-object v12, v5, v9

    .line 46
    .line 47
    invoke-interface {v12}, Lpd/b$a;->required()Z

    .line 48
    .line 49
    .line 50
    move-result v13

    .line 51
    if-eqz v13, :cond_2

    .line 52
    .line 53
    sget-object v13, Lod/q;->h:Lod/q;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    sget-object v13, Lod/q;->j:Lod/q;

    .line 57
    .line 58
    :goto_1
    invoke-interface {v12}, Lpd/b$a;->value()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v14

    .line 62
    invoke-interface {v12}, Lpd/b$a;->propName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v15

    .line 66
    const/16 p0, 0x0

    .line 67
    .line 68
    invoke-interface {v12}, Lpd/b$a;->propNamespace()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v16

    .line 76
    if-eqz v16, :cond_3

    .line 77
    .line 78
    sget-object v7, Lod/r;->d:Lod/r;

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    if-eqz v7, :cond_5

    .line 82
    .line 83
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v16

    .line 87
    if-eqz v16, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    invoke-static {v15, v7}, Lod/r;->b(Ljava/lang/String;Ljava/lang/String;)Lod/r;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    :goto_2
    invoke-static {v15}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    :goto_3
    iget-object v15, v7, Lod/r;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v15

    .line 105
    if-lez v15, :cond_6

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    invoke-static {v14}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    :goto_4
    new-instance v15, Lud/E;

    .line 113
    .line 114
    invoke-direct {v15, v1, v11, v14, v10}, Lud/E;-><init>(Lud/a;Ljava/lang/Class;Ljava/lang/String;Lod/g;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v12}, Lpd/b$a;->include()Lhd/p$a;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    invoke-static {v0, v15, v7, v13, v11}, LBd/q;->z(Lqd/f;Lud/E;Lod/r;Lod/q;Lhd/p$a;)LBd/q;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    new-instance v11, Lyd/a;

    .line 126
    .line 127
    iget-object v12, v1, Lud/a;->k:LBd/a;

    .line 128
    .line 129
    invoke-direct {v11, v14, v7, v12, v10}, Lyd/a;-><init>(Ljava/lang/String;LBd/q;LBd/a;Lod/g;)V

    .line 130
    .line 131
    .line 132
    if-eqz v4, :cond_7

    .line 133
    .line 134
    invoke-interface {v2, v9, v11}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_7
    invoke-interface {v2, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_8
    const/16 p0, 0x0

    .line 145
    .line 146
    invoke-interface {v3}, Lpd/b;->props()[Lpd/b$b;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    array-length v3, v2

    .line 151
    if-lez v3, :cond_d

    .line 152
    .line 153
    aget-object v2, v2, v8

    .line 154
    .line 155
    invoke-interface {v2}, Lpd/b$b;->required()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_9

    .line 160
    .line 161
    sget-object v3, Lod/q;->h:Lod/q;

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_9
    sget-object v3, Lod/q;->j:Lod/q;

    .line 165
    .line 166
    :goto_6
    invoke-interface {v2}, Lpd/b$b;->name()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-interface {v2}, Lpd/b$b;->namespace()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v6

    .line 178
    if-nez v6, :cond_c

    .line 179
    .line 180
    if-eqz v5, :cond_b

    .line 181
    .line 182
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v6, :cond_a

    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_a
    invoke-static {v4, v5}, Lod/r;->b(Ljava/lang/String;Ljava/lang/String;)Lod/r;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    goto :goto_8

    .line 194
    :cond_b
    :goto_7
    invoke-static {v4}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    goto :goto_8

    .line 199
    :cond_c
    sget-object v4, Lod/r;->d:Lod/r;

    .line 200
    .line 201
    :goto_8
    invoke-interface {v2}, Lpd/b$b;->type()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-virtual {v0, v5}, Lqd/f;->b(Ljava/lang/Class;)Lod/g;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    new-instance v6, Lud/E;

    .line 210
    .line 211
    iget-object v7, v4, Lod/r;->a:Ljava/lang/String;

    .line 212
    .line 213
    invoke-direct {v6, v1, v11, v7, v5}, Lud/E;-><init>(Lud/a;Ljava/lang/Class;Ljava/lang/String;Lod/g;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v2}, Lpd/b$b;->include()Lhd/p$a;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v0, v6, v4, v3, v1}, LBd/q;->z(Lqd/f;Lud/E;Lod/r;Lod/q;Lhd/p$a;)LBd/q;

    .line 221
    .line 222
    .line 223
    invoke-interface {v2}, Lpd/b$b;->value()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v0}, Lqd/f;->e()V

    .line 228
    .line 229
    .line 230
    sget-object v2, Lod/n;->CAN_OVERRIDE_ACCESS_MODIFIERS:Lod/n;

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Lqd/f;->g(Lod/n;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    invoke-static {v1, v0}, LBd/g;->e(Ljava/lang/Class;Z)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    check-cast v0, Lxd/n;

    .line 241
    .line 242
    invoke-virtual {v0}, Lxd/n;->m()Lxd/n;

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_d
    :goto_9
    return-void
.end method

.method public final a0(Lqd/f;Lde/f;Lod/g;)Lod/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Lde/f;",
            "Lod/g;",
            ")",
            "Lod/g;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object p0, p1, Lqd/f;->b:Lqd/a;

    .line 2
    .line 3
    iget-object p0, p0, Lqd/a;->c:LAd/n;

    .line 4
    .line 5
    const-class p1, Lpd/e;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lpd/e;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    :cond_0
    :goto_0
    move-object v1, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-interface {p1}, Lpd/e;->as()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-static {v1}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    :goto_1
    if-eqz v1, :cond_7

    .line 32
    .line 33
    invoke-virtual {p3, v1}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {p3}, Lod/g;->E1()Lod/g;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    iget-object v2, p3, Lod/g;->b:Ljava/lang/Class;

    .line 45
    .line 46
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_4

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v1, p3}, LAd/n;->f(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    invoke-virtual {v2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0, v1, p3}, LAd/n;->g(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    goto :goto_3

    .line 71
    :catch_0
    move-exception p0

    .line 72
    goto :goto_2

    .line 73
    :cond_5
    invoke-static {v2, v1}, Lud/s;->d0(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_6

    .line 78
    .line 79
    invoke-virtual {p3}, Lod/g;->E1()Lod/g;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    goto :goto_3

    .line 84
    :cond_6
    new-instance p0, Lod/i;

    .line 85
    .line 86
    const-string p1, "Cannot refine serialization type %s into %s; types not related"

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    filled-new-array {p3, v2}, [Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {p0, v0, p1}, Lod/i;-><init>(Lcom/fasterxml/jackson/core/f;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    :goto_2
    new-instance p1, Lod/i;

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {p2}, Lde/f;->getName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    filled-new-array {p3, v1, p2, v2}, [Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    const-string p3, "Failed to widen type %s with annotation (value %s), from \'%s\': %s"

    .line 123
    .line 124
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-direct {p1, v0, p2, p0}, Lod/i;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_7
    :goto_3
    invoke-virtual {p3}, Lod/g;->z1()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_f

    .line 137
    .line 138
    invoke-virtual {p3}, Lod/g;->o1()Lod/g;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-nez p1, :cond_9

    .line 143
    .line 144
    :cond_8
    :goto_4
    move-object v2, v0

    .line 145
    goto :goto_5

    .line 146
    :cond_9
    invoke-interface {p1}, Lpd/e;->keyAs()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    if-eqz v2, :cond_8

    .line 151
    .line 152
    invoke-static {v2}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-eqz v3, :cond_a

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_a
    :goto_5
    if-eqz v2, :cond_f

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-eqz v3, :cond_b

    .line 166
    .line 167
    invoke-virtual {v1}, Lod/g;->E1()Lod/g;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    goto :goto_6

    .line 172
    :cond_b
    iget-object v3, v1, Lod/g;->b:Ljava/lang/Class;

    .line 173
    .line 174
    :try_start_1
    invoke-virtual {v2, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-eqz v4, :cond_c

    .line 179
    .line 180
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {v2, v1}, LAd/n;->f(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    goto :goto_6

    .line 188
    :cond_c
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-eqz v4, :cond_d

    .line 193
    .line 194
    invoke-virtual {p0, v2, v1}, LAd/n;->g(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    goto :goto_6

    .line 199
    :catch_1
    move-exception p0

    .line 200
    goto :goto_7

    .line 201
    :cond_d
    invoke-static {v3, v2}, Lud/s;->d0(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_e

    .line 206
    .line 207
    invoke-virtual {v1}, Lod/g;->E1()Lod/g;

    .line 208
    .line 209
    .line 210
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 211
    :goto_6
    check-cast p3, LAd/f;

    .line 212
    .line 213
    invoke-virtual {p3, v1}, LAd/f;->K1(Lod/g;)LAd/f;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    goto :goto_8

    .line 218
    :cond_e
    :try_start_2
    new-instance p0, Lod/i;

    .line 219
    .line 220
    const-string p1, "Cannot refine serialization key type %s into %s; types not related"

    .line 221
    .line 222
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-direct {p0, v0, p1}, Lod/i;-><init>(Lcom/fasterxml/jackson/core/f;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p0
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    .line 238
    :goto_7
    new-instance p1, Lod/i;

    .line 239
    .line 240
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-virtual {p2}, Lde/f;->getName()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    filled-new-array {p3, v1, p2, v2}, [Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    const-string p3, "Failed to widen key type of %s with concrete-type annotation (value %s), from \'%s\': %s"

    .line 257
    .line 258
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    invoke-direct {p1, v0, p2, p0}, Lod/i;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 263
    .line 264
    .line 265
    throw p1

    .line 266
    :cond_f
    :goto_8
    invoke-virtual {p3}, Lod/g;->l1()Lod/g;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    if-eqz v1, :cond_17

    .line 271
    .line 272
    if-nez p1, :cond_11

    .line 273
    .line 274
    :cond_10
    :goto_9
    move-object p1, v0

    .line 275
    goto :goto_a

    .line 276
    :cond_11
    invoke-interface {p1}, Lpd/e;->contentAs()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    if-eqz p1, :cond_10

    .line 281
    .line 282
    invoke-static {p1}, LBd/g;->l(Ljava/lang/Class;)Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eqz v2, :cond_12

    .line 287
    .line 288
    goto :goto_9

    .line 289
    :cond_12
    :goto_a
    if-eqz p1, :cond_17

    .line 290
    .line 291
    invoke-virtual {v1, p1}, Lod/g;->v1(Ljava/lang/Class;)Z

    .line 292
    .line 293
    .line 294
    move-result v2

    .line 295
    if-eqz v2, :cond_13

    .line 296
    .line 297
    invoke-virtual {v1}, Lod/g;->E1()Lod/g;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    goto :goto_b

    .line 302
    :cond_13
    iget-object v2, v1, Lod/g;->b:Ljava/lang/Class;

    .line 303
    .line 304
    :try_start_3
    invoke-virtual {p1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    if-eqz v3, :cond_14

    .line 309
    .line 310
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    invoke-static {p1, v1}, LAd/n;->f(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    goto :goto_b

    .line 318
    :cond_14
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-eqz v3, :cond_15

    .line 323
    .line 324
    invoke-virtual {p0, p1, v1}, LAd/n;->g(Ljava/lang/Class;Lod/g;)Lod/g;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    goto :goto_b

    .line 329
    :catch_2
    move-exception p0

    .line 330
    goto :goto_c

    .line 331
    :cond_15
    invoke-static {v2, p1}, Lud/s;->d0(Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 332
    .line 333
    .line 334
    move-result p0

    .line 335
    if-eqz p0, :cond_16

    .line 336
    .line 337
    invoke-virtual {v1}, Lod/g;->E1()Lod/g;

    .line 338
    .line 339
    .line 340
    move-result-object p0
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_2

    .line 341
    :goto_b
    invoke-virtual {p3, p0}, Lod/g;->B1(Lod/g;)Lod/g;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    return-object p0

    .line 346
    :cond_16
    :try_start_4
    new-instance p0, Lod/i;

    .line 347
    .line 348
    const-string v2, "Cannot refine serialization content type %s into %s; types not related"

    .line 349
    .line 350
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-direct {p0, v0, v1}, Lod/i;-><init>(Lcom/fasterxml/jackson/core/f;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw p0
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_2

    .line 366
    :goto_c
    new-instance v1, Lod/i;

    .line 367
    .line 368
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object p1

    .line 372
    invoke-virtual {p2}, Lde/f;->getName()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object p2

    .line 376
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    filled-new-array {p3, p1, p2, v2}, [Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object p1

    .line 384
    const-string p2, "Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from \'%s\': %s"

    .line 385
    .line 386
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-direct {v1, v0, p1, p0}, Lod/i;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 391
    .line 392
    .line 393
    throw v1

    .line 394
    :cond_17
    return-object p3
.end method

.method public final b(Lud/a;Lud/F;)Lud/F;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/a;",
            "Lud/F<",
            "*>;)",
            "Lud/F<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lhd/e;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lhd/e;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-object p2

    .line 14
    :cond_0
    check-cast p2, Lud/F$a;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, Lhd/e;->getterVisibility()Lhd/e$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lhd/e$b;->DEFAULT:Lhd/e$b;

    .line 24
    .line 25
    iget-object v1, p2, Lud/F$a;->a:Lhd/e$b;

    .line 26
    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    move-object v3, v1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object v3, p1

    .line 32
    :goto_0
    invoke-interface {p0}, Lhd/e;->isGetterVisibility()Lhd/e$b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object v2, p2, Lud/F$a;->b:Lhd/e$b;

    .line 37
    .line 38
    if-ne p1, v0, :cond_2

    .line 39
    .line 40
    move-object v4, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move-object v4, p1

    .line 43
    :goto_1
    invoke-interface {p0}, Lhd/e;->setterVisibility()Lhd/e$b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v5, p2, Lud/F$a;->c:Lhd/e$b;

    .line 48
    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    move-object p1, v5

    .line 52
    :cond_3
    invoke-interface {p0}, Lhd/e;->creatorVisibility()Lhd/e$b;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    iget-object v7, p2, Lud/F$a;->d:Lhd/e$b;

    .line 57
    .line 58
    if-ne v6, v0, :cond_4

    .line 59
    .line 60
    move-object v6, v7

    .line 61
    :cond_4
    invoke-interface {p0}, Lhd/e;->fieldVisibility()Lhd/e$b;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iget-object v8, p2, Lud/F$a;->e:Lhd/e$b;

    .line 66
    .line 67
    if-ne p0, v0, :cond_5

    .line 68
    .line 69
    move-object p0, v8

    .line 70
    :cond_5
    if-ne v3, v1, :cond_6

    .line 71
    .line 72
    if-ne v4, v2, :cond_6

    .line 73
    .line 74
    if-ne p1, v5, :cond_6

    .line 75
    .line 76
    if-ne v6, v7, :cond_6

    .line 77
    .line 78
    if-ne p0, v8, :cond_6

    .line 79
    .line 80
    return-object p2

    .line 81
    :cond_6
    new-instance v2, Lud/F$a;

    .line 82
    .line 83
    move-object v7, p0

    .line 84
    move-object v5, p1

    .line 85
    invoke-direct/range {v2 .. v7}, Lud/F$a;-><init>(Lhd/e$b;Lhd/e$b;Lhd/e$b;Lhd/e$b;Lhd/e$b;)V

    .line 86
    .line 87
    .line 88
    return-object v2
.end method

.method public final b0(Lud/h;Lud/h;)Lud/h;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lud/h;->r1()[Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-gtz v0, :cond_0

    .line 9
    .line 10
    move-object p0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    aget-object p0, p0, v1

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p2}, Lud/h;->r1()[Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    array-length v3, v0

    .line 19
    if-gtz v3, :cond_1

    .line 20
    .line 21
    move-object v0, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    aget-object v0, v0, v1

    .line 24
    .line 25
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Class;->isPrimitive()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Class;->isPrimitive()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const-class v1, Ljava/lang/String;

    .line 46
    .line 47
    if-ne p0, v1, :cond_4

    .line 48
    .line 49
    if-eq v0, v1, :cond_5

    .line 50
    .line 51
    :goto_2
    return-object p1

    .line 52
    :cond_4
    if-ne v0, v1, :cond_5

    .line 53
    .line 54
    :goto_3
    return-object p2

    .line 55
    :cond_5
    return-object v2
.end method

.method public final c(Lde/f;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lpd/e;->contentUsing()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-class p1, Lod/l$a;

    .line 16
    .line 17
    if-eq p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final d(Lod/u;Lde/f;)Lhd/g$a;
    .locals 1

    .line 1
    const-class v0, Lhd/g;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lhd/g;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lhd/g;->mode()Lhd/g$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-boolean p0, p0, Lud/s;->b:Z

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lod/n;->INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES:Lod/n;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lqd/f;->g(Lod/n;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    instance-of p0, p2, Lud/c;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    sget-object p0, Lud/s;->e:Ltd/a;

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Ltd/a;->d(Lde/f;)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    sget-object p0, Lhd/g$a;->PROPERTIES:Lhd/g$a;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method public final e(Lde/f;)Lhd/g$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class p0, Lhd/g;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/g;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/g;->mode()Lhd/g$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final f(Ljava/lang/Class;[Ljava/lang/Enum;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Enum<",
            "*>;[",
            "Ljava/lang/String;",
            ")[",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object p0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    array-length p1, p0

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v0

    .line 11
    :goto_0
    if-ge v2, p1, :cond_4

    .line 12
    .line 13
    aget-object v3, p0, v2

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->isEnumConstant()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-class v4, Lhd/s;

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lhd/s;

    .line 29
    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-interface {v4}, Lhd/s;->value()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    if-nez v1, :cond_3

    .line 45
    .line 46
    new-instance v1, Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    :cond_3
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    if-eqz v1, :cond_6

    .line 62
    .line 63
    array-length p0, p2

    .line 64
    :goto_2
    if-ge v0, p0, :cond_6

    .line 65
    .line 66
    aget-object p1, p2, v0

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Ljava/lang/String;

    .line 77
    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    aput-object p1, p3, v0

    .line 81
    .line 82
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_6
    return-object p3
.end method

.method public final g(Lde/f;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-class p0, Lhd/h;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/h;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/h;->value()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final h(Lde/f;)Lhd/i$d;
    .locals 13

    .line 1
    const-class p0, Lhd/i;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/i;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    new-instance v0, Lhd/i$d;

    .line 14
    .line 15
    invoke-interface {p0}, Lhd/i;->pattern()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p0}, Lhd/i;->shape()Lhd/i$c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p0}, Lhd/i;->locale()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {p0}, Lhd/i;->timezone()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-interface {p0}, Lhd/i;->with()[Lhd/i$a;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-interface {p0}, Lhd/i;->without()[Lhd/i$a;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    array-length v7, v5

    .line 40
    const/4 v8, 0x0

    .line 41
    move v9, v8

    .line 42
    move v10, v9

    .line 43
    :goto_0
    const/4 v11, 0x1

    .line 44
    if-ge v9, v7, :cond_1

    .line 45
    .line 46
    aget-object v12, v5, v9

    .line 47
    .line 48
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 49
    .line 50
    .line 51
    move-result v12

    .line 52
    shl-int/2addr v11, v12

    .line 53
    or-int/2addr v10, v11

    .line 54
    add-int/lit8 v9, v9, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    array-length v5, v6

    .line 58
    move v7, v8

    .line 59
    :goto_1
    if-ge v8, v5, :cond_2

    .line 60
    .line 61
    aget-object v9, v6, v8

    .line 62
    .line 63
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    shl-int v9, v11, v9

    .line 68
    .line 69
    or-int/2addr v7, v9

    .line 70
    add-int/lit8 v8, v8, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    new-instance v5, Lhd/i$b;

    .line 74
    .line 75
    invoke-direct {v5, v10, v7}, Lhd/i$b;-><init>(II)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p0}, Lhd/i;->lenient()Lhd/J;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-object v6, Lhd/J;->DEFAULT:Lhd/J;

    .line 86
    .line 87
    if-ne p0, v6, :cond_3

    .line 88
    .line 89
    :goto_2
    move-object v6, p1

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    sget-object p1, Lhd/J;->TRUE:Lhd/J;

    .line 92
    .line 93
    if-ne p0, p1, :cond_4

    .line 94
    .line 95
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :goto_3
    invoke-direct/range {v0 .. v6}, Lhd/i$d;-><init>(Ljava/lang/String;Lhd/i$c;Ljava/lang/String;Ljava/lang/String;Lhd/i$b;Ljava/lang/Boolean;)V

    .line 102
    .line 103
    .line 104
    return-object v0
.end method

.method public final i(Lud/g;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of p0, p1, Lud/k;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lud/k;

    .line 7
    .line 8
    iget-object p0, p1, Lud/k;->d:Lud/l;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lud/s;->e:Ltd/a;

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ltd/a;->a(Lud/k;)Lod/r;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p0, v0

    .line 24
    :goto_0
    if-nez p0, :cond_1

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    iget-object p0, p0, Lod/r;->a:Ljava/lang/String;

    .line 28
    .line 29
    return-object p0
.end method

.method public final j(Lud/g;)Lhd/b$a;
    .locals 4

    .line 1
    const-class p0, Lhd/b;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/b;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/b;->value()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {p0}, Lhd/b;->useInput()Lhd/J;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    sget-object v2, Lhd/J;->DEFAULT:Lhd/J;

    .line 25
    .line 26
    if-ne p0, v2, :cond_1

    .line 27
    .line 28
    move-object p0, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object v2, Lhd/J;->TRUE:Lhd/J;

    .line 31
    .line 32
    if-ne p0, v2, :cond_2

    .line 33
    .line 34
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    :goto_0
    const-string v2, ""

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    move-object v1, v0

    .line 48
    :cond_3
    if-nez v1, :cond_4

    .line 49
    .line 50
    if-nez p0, :cond_4

    .line 51
    .line 52
    sget-object p0, Lhd/b$a;->c:Lhd/b$a;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    new-instance v2, Lhd/b$a;

    .line 56
    .line 57
    invoke-direct {v2, p0, v1}, Lhd/b$a;-><init>(Ljava/lang/Boolean;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-object p0, v2

    .line 61
    :goto_1
    iget-object v1, p0, Lhd/b$a;->a:Ljava/lang/Object;

    .line 62
    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_5
    instance-of v2, p1, Lud/h;

    .line 67
    .line 68
    if-nez v2, :cond_6

    .line 69
    .line 70
    invoke-virtual {p1}, Lde/f;->T0()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_3

    .line 79
    :cond_6
    move-object v2, p1

    .line 80
    check-cast v2, Lud/h;

    .line 81
    .line 82
    invoke-virtual {v2}, Lud/h;->r1()[Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    array-length v3, v3

    .line 87
    if-nez v3, :cond_7

    .line 88
    .line 89
    invoke-virtual {p1}, Lde/f;->T0()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_3

    .line 98
    :cond_7
    invoke-virtual {v2}, Lud/h;->r1()[Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    array-length v2, p1

    .line 103
    if-gtz v2, :cond_8

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    const/4 v0, 0x0

    .line 107
    aget-object v0, p1, v0

    .line 108
    .line 109
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    :goto_3
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_9

    .line 118
    .line 119
    :goto_4
    return-object p0

    .line 120
    :cond_9
    new-instance v0, Lhd/b$a;

    .line 121
    .line 122
    iget-object p0, p0, Lhd/b$a;->b:Ljava/lang/Boolean;

    .line 123
    .line 124
    invoke-direct {v0, p0, p1}, Lhd/b$a;-><init>(Ljava/lang/Boolean;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    return-object v0
.end method

.method public final k(Lud/g;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lud/s;->j(Lud/g;)Lhd/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-object p0, p0, Lhd/b$a;->a:Ljava/lang/Object;

    .line 10
    .line 11
    return-object p0
.end method

.method public final l(Lde/f;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lpd/e;->keyUsing()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-class p1, Lod/l$a;

    .line 16
    .line 17
    if-eq p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final m(Lud/g;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    const-class p0, Lhd/r;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/r;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/r;->value()Lhd/J;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lhd/J;->DEFAULT:Lhd/J;

    .line 21
    .line 22
    if-ne p0, v0, :cond_1

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_1
    sget-object p1, Lhd/J;->TRUE:Lhd/J;

    .line 26
    .line 27
    if-ne p0, p1, :cond_2

    .line 28
    .line 29
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    return-object p0
.end method

.method public final n(Lud/g;)Lod/r;
    .locals 1

    .line 1
    const-class p0, Lhd/x;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/x;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/x;->value()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p0}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    :goto_0
    const-class v0, Lhd/s;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lhd/s;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Lhd/s;->value()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    if-nez p0, :cond_4

    .line 49
    .line 50
    sget-object p0, Lud/s;->d:[Ljava/lang/Class;

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lud/g;->m1([Ljava/lang/Class;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const/4 p0, 0x0

    .line 60
    return-object p0

    .line 61
    :cond_4
    :goto_1
    sget-object p0, Lod/r;->d:Lod/r;

    .line 62
    .line 63
    return-object p0
.end method

.method public final o(Lud/g;)Lod/r;
    .locals 1

    .line 1
    const-class p0, Lhd/j;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/j;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/j;->value()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {p0}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    const/4 p0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    :goto_0
    const-class v0, Lhd/s;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lhd/s;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Lhd/s;->value()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    if-nez p0, :cond_4

    .line 49
    .line 50
    sget-object p0, Lud/s;->c:[Ljava/lang/Class;

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lud/g;->m1([Ljava/lang/Class;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const/4 p0, 0x0

    .line 60
    return-object p0

    .line 61
    :cond_4
    :goto_1
    sget-object p0, Lod/r;->d:Lod/r;

    .line 62
    .line 63
    return-object p0
.end method

.method public final p(Lud/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p1, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    const-class p1, Lpd/d;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lpd/d;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Lpd/d;->value()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final q(Lud/g;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-class p0, Lpd/e;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpd/e;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lpd/e;->nullsUsing()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-class p1, Lod/l$a;

    .line 16
    .line 17
    if-eq p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final r(Lde/f;)Lud/v;
    .locals 6

    .line 1
    const-class p0, Lhd/k;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/k;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/k;->generator()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-class v0, Lhd/H;

    .line 16
    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p0}, Lhd/k;->property()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v0, Lud/v;

    .line 29
    .line 30
    invoke-interface {p0}, Lhd/k;->scope()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p0}, Lhd/k;->generator()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-interface {p0}, Lhd/k;->resolver()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-direct/range {v0 .. v5}, Lud/v;-><init>(Lod/r;Ljava/lang/Class;Ljava/lang/Class;ZLjava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 48
    return-object p0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lud/s;->a:LBd/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LBd/j;

    .line 6
    .line 7
    const/16 v1, 0x30

    .line 8
    .line 9
    invoke-direct {v0, v1, v1}, LBd/j;-><init>(II)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lud/s;->a:LBd/j;

    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public final s(Lde/f;Lud/v;)Lud/v;
    .locals 6

    .line 1
    const-class p0, Lhd/l;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/l;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    if-nez p2, :cond_1

    .line 13
    .line 14
    sget-object p2, Lud/v;->f:Lud/v;

    .line 15
    .line 16
    :cond_1
    invoke-interface {p0}, Lhd/l;->alwaysAsId()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    iget-boolean p0, p2, Lud/v;->e:Z

    .line 21
    .line 22
    if-ne p0, v4, :cond_2

    .line 23
    .line 24
    return-object p2

    .line 25
    :cond_2
    new-instance v0, Lud/v;

    .line 26
    .line 27
    iget-object v3, p2, Lud/v;->b:Ljava/lang/Class;

    .line 28
    .line 29
    iget-object v5, p2, Lud/v;->c:Ljava/lang/Class;

    .line 30
    .line 31
    iget-object v1, p2, Lud/v;->a:Lod/r;

    .line 32
    .line 33
    iget-object v2, p2, Lud/v;->d:Ljava/lang/Class;

    .line 34
    .line 35
    invoke-direct/range {v0 .. v5}, Lud/v;-><init>(Lod/r;Ljava/lang/Class;Ljava/lang/Class;ZLjava/lang/Class;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final t(Lde/f;)Lhd/s$a;
    .locals 0

    .line 1
    const-class p0, Lhd/s;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/s;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/s;->access()Lhd/s$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final u(Lqd/f;Lud/g;Lod/g;)Lvd/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Lud/g;",
            "Lod/g;",
            ")",
            "Lvd/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lod/g;->l1()Lod/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2, p3}, Lud/s;->c0(Lqd/f;Lde/f;Lod/g;)Lvd/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string p2, "Must call method with a container or reference type (got "

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p2, ")"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0
.end method

.method public final v(Lud/g;)Ljava/lang/String;
    .locals 0

    .line 1
    const-class p0, Lhd/s;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/s;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p0}, Lhd/s;->defaultValue()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    :goto_0
    const/4 p0, 0x0

    .line 23
    :cond_1
    return-object p0
.end method

.method public final w(Lud/g;)Ljava/lang/String;
    .locals 0

    .line 1
    const-class p0, Lhd/t;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/t;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Lhd/t;->value()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final x(Lde/f;)Lhd/n$a;
    .locals 6

    .line 1
    const-class p0, Lhd/n;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/n;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lhd/n$a;->f:Lhd/n$a;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p1, Lhd/n$a;->f:Lhd/n$a;

    .line 15
    .line 16
    invoke-interface {p0}, Lhd/n;->value()[Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v5, 0x0

    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    array-length v0, p1

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    new-instance v0, Ljava/util/HashSet;

    .line 28
    .line 29
    array-length v1, p1

    .line 30
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 31
    .line 32
    .line 33
    array-length v1, p1

    .line 34
    move v2, v5

    .line 35
    :goto_0
    if-ge v2, v1, :cond_2

    .line 36
    .line 37
    aget-object v3, p1, v2

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    :goto_1
    move-object v1, v0

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_2
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :goto_3
    invoke-interface {p0}, Lhd/n;->ignoreUnknown()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-interface {p0}, Lhd/n;->allowGetters()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-interface {p0}, Lhd/n;->allowSetters()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-static {v1, v2, v3, v4, v5}, Lhd/n$a;->a(Ljava/util/Set;ZZZZ)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    sget-object p0, Lhd/n$a;->f:Lhd/n$a;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_4
    new-instance v0, Lhd/n$a;

    .line 72
    .line 73
    invoke-direct/range {v0 .. v5}, Lhd/n$a;-><init>(Ljava/util/Set;ZZZZ)V

    .line 74
    .line 75
    .line 76
    return-object v0
.end method

.method public final y(Lde/f;)Lhd/p$b;
    .locals 5

    .line 1
    const-class p0, Lhd/p;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/p;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lhd/p$b;->e:Lhd/p$b;

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 15
    .line 16
    invoke-interface {p0}, Lhd/p;->value()Lhd/p$a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p0}, Lhd/p;->content()Lhd/p$a;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 25
    .line 26
    if-ne v1, v3, :cond_1

    .line 27
    .line 28
    if-ne v2, v3, :cond_1

    .line 29
    .line 30
    move-object p0, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-interface {p0}, Lhd/p;->valueFilter()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v3, 0x0

    .line 37
    const-class v4, Ljava/lang/Void;

    .line 38
    .line 39
    if-ne v0, v4, :cond_2

    .line 40
    .line 41
    move-object v0, v3

    .line 42
    :cond_2
    invoke-interface {p0}, Lhd/p;->contentFilter()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-ne p0, v4, :cond_3

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    move-object v3, p0

    .line 50
    :goto_0
    new-instance p0, Lhd/p$b;

    .line 51
    .line 52
    invoke-direct {p0, v1, v2, v0, v3}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    iget-object v0, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 56
    .line 57
    sget-object v1, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 58
    .line 59
    if-ne v0, v1, :cond_8

    .line 60
    .line 61
    const-class v0, Lpd/e;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lpd/e;

    .line 68
    .line 69
    if-eqz p1, :cond_8

    .line 70
    .line 71
    sget-object v0, Lud/s$a;->a:[I

    .line 72
    .line 73
    invoke-interface {p1}, Lpd/e;->include()Lpd/e$a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    aget p1, v0, p1

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    if-eq p1, v0, :cond_7

    .line 85
    .line 86
    const/4 v0, 0x2

    .line 87
    if-eq p1, v0, :cond_6

    .line 88
    .line 89
    const/4 v0, 0x3

    .line 90
    if-eq p1, v0, :cond_5

    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    if-eq p1, v0, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    sget-object p1, Lhd/p$a;->NON_EMPTY:Lhd/p$a;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lhd/p$b;->b(Lhd/p$a;)Lhd/p$b;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_5
    sget-object p1, Lhd/p$a;->NON_DEFAULT:Lhd/p$a;

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lhd/p$b;->b(Lhd/p$a;)Lhd/p$b;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_6
    sget-object p1, Lhd/p$a;->NON_NULL:Lhd/p$a;

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Lhd/p$b;->b(Lhd/p$a;)Lhd/p$b;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_7
    sget-object p1, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lhd/p$b;->b(Lhd/p$a;)Lhd/p$b;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    :cond_8
    :goto_2
    return-object p0
.end method

.method public final z(Lud/g;)Ljava/lang/Integer;
    .locals 0

    .line 1
    const-class p0, Lhd/s;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lhd/s;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lhd/s;->index()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/4 p1, -0x1

    .line 16
    if-eq p0, p1, :cond_0

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method
