.class public final synthetic Lk9/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lk9/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lk9/a$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lk9/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk9/a$a;->a:Lk9/a$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mapapi.MapApiAccessTokenResponse"

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "access_token"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "expires_in"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "team_id"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    const-string v0, "errors"

    .line 33
    .line 34
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Lk9/a$a;->descriptor:Ldk/e;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x3

    .line 2
    sget-object v0, Lk9/a;->e:[Lbk/c;

    .line 3
    .line 4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 5
    .line 6
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    sget-object v3, Lfk/S;->a:Lfk/S;

    .line 11
    .line 12
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    aget-object v0, v0, p0

    .line 21
    .line 22
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v4, 0x4

    .line 27
    new-array v4, v4, [Lbk/c;

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    aput-object v2, v4, v5

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    aput-object v3, v4, v2

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    aput-object v1, v4, v2

    .line 37
    .line 38
    aput-object v0, v4, p0

    .line 39
    .line 40
    return-object v4
.end method

.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lk9/a$a;->descriptor:Ldk/e;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v0, Lk9/a;->e:[Lbk/c;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v1

    .line 18
    move v5, v2

    .line 19
    move-object v6, v3

    .line 20
    move-object v7, v6

    .line 21
    move-object v8, v7

    .line 22
    move-object v9, v8

    .line 23
    :goto_0
    if-eqz v4, :cond_5

    .line 24
    .line 25
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    const/4 v11, -0x1

    .line 30
    if-eq v10, v11, :cond_4

    .line 31
    .line 32
    if-eqz v10, :cond_3

    .line 33
    .line 34
    if-eq v10, v1, :cond_2

    .line 35
    .line 36
    const/4 v11, 0x2

    .line 37
    if-eq v10, v11, :cond_1

    .line 38
    .line 39
    const/4 v11, 0x3

    .line 40
    if-ne v10, v11, :cond_0

    .line 41
    .line 42
    aget-object v10, v0, v11

    .line 43
    .line 44
    invoke-interface {p1, p0, v11, v10, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    check-cast v9, [Lcom/apple/android/music/mediaapi/models/Error;

    .line 49
    .line 50
    or-int/lit8 v5, v5, 0x8

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    new-instance p0, Lbk/k;

    .line 54
    .line 55
    invoke-direct {p0, v10}, Lbk/k;-><init>(I)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_1
    sget-object v10, Lfk/o0;->a:Lfk/o0;

    .line 60
    .line 61
    invoke-interface {p1, p0, v11, v10, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    check-cast v8, Ljava/lang/String;

    .line 66
    .line 67
    or-int/lit8 v5, v5, 0x4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    sget-object v10, Lfk/S;->a:Lfk/S;

    .line 71
    .line 72
    invoke-interface {p1, p0, v1, v10, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Ljava/lang/Long;

    .line 77
    .line 78
    or-int/lit8 v5, v5, 0x2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    sget-object v10, Lfk/o0;->a:Lfk/o0;

    .line 82
    .line 83
    invoke-interface {p1, p0, v2, v10, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    check-cast v6, Ljava/lang/String;

    .line 88
    .line 89
    or-int/lit8 v5, v5, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    move v4, v2

    .line 93
    goto :goto_0

    .line 94
    :cond_5
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 95
    .line 96
    .line 97
    new-instance p0, Lk9/a;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    and-int/lit8 p1, v5, 0x1

    .line 103
    .line 104
    if-nez p1, :cond_6

    .line 105
    .line 106
    iput-object v3, p0, Lk9/a;->a:Ljava/lang/String;

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_6
    iput-object v6, p0, Lk9/a;->a:Ljava/lang/String;

    .line 110
    .line 111
    :goto_1
    and-int/lit8 p1, v5, 0x2

    .line 112
    .line 113
    if-nez p1, :cond_7

    .line 114
    .line 115
    iput-object v3, p0, Lk9/a;->b:Ljava/lang/Long;

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_7
    iput-object v7, p0, Lk9/a;->b:Ljava/lang/Long;

    .line 119
    .line 120
    :goto_2
    and-int/lit8 p1, v5, 0x4

    .line 121
    .line 122
    if-nez p1, :cond_8

    .line 123
    .line 124
    iput-object v3, p0, Lk9/a;->c:Ljava/lang/String;

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_8
    iput-object v8, p0, Lk9/a;->c:Ljava/lang/String;

    .line 128
    .line 129
    :goto_3
    and-int/lit8 p1, v5, 0x8

    .line 130
    .line 131
    if-nez p1, :cond_9

    .line 132
    .line 133
    iput-object v3, p0, Lk9/a;->d:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_9
    iput-object v9, p0, Lk9/a;->d:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 137
    .line 138
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lk9/a$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lk9/a;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lk9/a$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lk9/a;->Companion:Lk9/a$b;

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p2, Lk9/a;->a:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    if-eqz v1, :cond_1

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-object v1, p2, Lk9/a;->b:Ljava/lang/Long;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    if-eqz v1, :cond_3

    .line 48
    .line 49
    :goto_1
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget-object v1, p2, Lk9/a;->c:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    if-eqz v1, :cond_5

    .line 65
    .line 66
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 67
    .line 68
    const/4 v2, 0x2

    .line 69
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_6
    iget-object v0, p2, Lk9/a;->d:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 80
    .line 81
    if-eqz v0, :cond_7

    .line 82
    .line 83
    :goto_3
    sget-object v0, Lk9/a;->e:[Lbk/c;

    .line 84
    .line 85
    const/4 v1, 0x3

    .line 86
    aget-object v0, v0, v1

    .line 87
    .line 88
    iget-object p2, p2, Lk9/a;->d:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 89
    .line 90
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_7
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method
