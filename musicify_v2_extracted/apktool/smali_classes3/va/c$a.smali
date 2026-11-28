.class public final synthetic Lva/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lva/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lva/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lva/c$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lva/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lva/c$a;->a:Lva/c$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.replay.ReplayMetricsDataPayload"

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "DSID"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "isSubscribed"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "isSignedIn"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    const-string v0, "storefront"

    .line 33
    .line 34
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Lva/c$a;->descriptor:Ldk/e;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 8
    .line 9
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/4 v3, 0x4

    .line 22
    new-array v3, v3, [Lbk/c;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v0, v3, v4

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput-object v2, v3, v0

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    aput-object v1, v3, v0

    .line 32
    .line 33
    const/4 v0, 0x3

    .line 34
    aput-object p0, v3, v0

    .line 35
    .line 36
    return-object v3
.end method

.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lva/c$a;->descriptor:Ldk/e;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    move v3, v0

    .line 16
    move v4, v1

    .line 17
    move-object v5, v2

    .line 18
    move-object v6, v5

    .line 19
    move-object v7, v6

    .line 20
    move-object v8, v7

    .line 21
    :goto_0
    if-eqz v3, :cond_5

    .line 22
    .line 23
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    const/4 v10, -0x1

    .line 28
    if-eq v9, v10, :cond_4

    .line 29
    .line 30
    if-eqz v9, :cond_3

    .line 31
    .line 32
    if-eq v9, v0, :cond_2

    .line 33
    .line 34
    const/4 v10, 0x2

    .line 35
    if-eq v9, v10, :cond_1

    .line 36
    .line 37
    const/4 v10, 0x3

    .line 38
    if-ne v9, v10, :cond_0

    .line 39
    .line 40
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    .line 41
    .line 42
    invoke-interface {p1, p0, v10, v9, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, Ljava/lang/String;

    .line 47
    .line 48
    or-int/lit8 v4, v4, 0x8

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance p0, Lbk/k;

    .line 52
    .line 53
    invoke-direct {p0, v9}, Lbk/k;-><init>(I)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_1
    sget-object v9, Lfk/h;->a:Lfk/h;

    .line 58
    .line 59
    invoke-interface {p1, p0, v10, v9, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    check-cast v7, Ljava/lang/Boolean;

    .line 64
    .line 65
    or-int/lit8 v4, v4, 0x4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    sget-object v9, Lfk/h;->a:Lfk/h;

    .line 69
    .line 70
    invoke-interface {p1, p0, v0, v9, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    check-cast v6, Ljava/lang/Boolean;

    .line 75
    .line 76
    or-int/lit8 v4, v4, 0x2

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    .line 80
    .line 81
    invoke-interface {p1, p0, v1, v9, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    check-cast v5, Ljava/lang/String;

    .line 86
    .line 87
    or-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    move v3, v1

    .line 91
    goto :goto_0

    .line 92
    :cond_5
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 93
    .line 94
    .line 95
    new-instance p0, Lva/c;

    .line 96
    .line 97
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 98
    .line 99
    .line 100
    and-int/lit8 p1, v4, 0x1

    .line 101
    .line 102
    if-nez p1, :cond_6

    .line 103
    .line 104
    iput-object v2, p0, Lva/c;->a:Ljava/lang/String;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_6
    iput-object v5, p0, Lva/c;->a:Ljava/lang/String;

    .line 108
    .line 109
    :goto_1
    and-int/lit8 p1, v4, 0x2

    .line 110
    .line 111
    if-nez p1, :cond_7

    .line 112
    .line 113
    iput-object v2, p0, Lva/c;->b:Ljava/lang/Boolean;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_7
    iput-object v6, p0, Lva/c;->b:Ljava/lang/Boolean;

    .line 117
    .line 118
    :goto_2
    and-int/lit8 p1, v4, 0x4

    .line 119
    .line 120
    if-nez p1, :cond_8

    .line 121
    .line 122
    iput-object v2, p0, Lva/c;->c:Ljava/lang/Boolean;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_8
    iput-object v7, p0, Lva/c;->c:Ljava/lang/Boolean;

    .line 126
    .line 127
    :goto_3
    and-int/lit8 p1, v4, 0x8

    .line 128
    .line 129
    if-nez p1, :cond_9

    .line 130
    .line 131
    iput-object v2, p0, Lva/c;->d:Ljava/lang/String;

    .line 132
    .line 133
    return-object p0

    .line 134
    :cond_9
    iput-object v8, p0, Lva/c;->d:Ljava/lang/String;

    .line 135
    .line 136
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lva/c$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lva/c;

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
    sget-object p0, Lva/c$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lva/c;->Companion:Lva/c$b;

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p2, Lva/c;->a:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 33
    .line 34
    iget-object v1, p2, Lva/c;->a:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget-object v0, p2, Lva/c;->b:Ljava/lang/Boolean;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :goto_1
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 52
    .line 53
    iget-object v1, p2, Lva/c;->b:Ljava/lang/Boolean;

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    iget-object v0, p2, Lva/c;->c:Ljava/lang/Boolean;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    :goto_2
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 71
    .line 72
    iget-object v1, p2, Lva/c;->c:Ljava/lang/Boolean;

    .line 73
    .line 74
    const/4 v2, 0x2

    .line 75
    invoke-interface {p1, p0, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_6
    iget-object v0, p2, Lva/c;->d:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 90
    .line 91
    iget-object p2, p2, Lva/c;->d:Ljava/lang/String;

    .line 92
    .line 93
    const/4 v1, 0x3

    .line 94
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_7
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
