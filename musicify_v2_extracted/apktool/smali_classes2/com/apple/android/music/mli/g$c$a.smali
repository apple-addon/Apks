.class public final synthetic Lcom/apple/android/music/mli/g$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mli/g$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mli/g$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/mli/g$c$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mli/g$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mli/g$c$a;->a:Lcom/apple/android/music/mli/g$c$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mli.MLIResponsePayload.Response"

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "authorizationCode"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "state"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "params"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    sput-object v1, Lcom/apple/android/music/mli/g$c$a;->descriptor:Ldk/e;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 4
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
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v2, 0x3

    .line 16
    new-array v2, v2, [Lbk/c;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v0, v2, v3

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aput-object v1, v2, v0

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    aput-object p0, v2, v0

    .line 26
    .line 27
    return-object v2
.end method

.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/mli/g$c$a;->descriptor:Ldk/e;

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
    :goto_0
    if-eqz v3, :cond_4

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 23
    .line 24
    .line 25
    move-result v8

    .line 26
    const/4 v9, -0x1

    .line 27
    if-eq v8, v9, :cond_3

    .line 28
    .line 29
    if-eqz v8, :cond_2

    .line 30
    .line 31
    if-eq v8, v0, :cond_1

    .line 32
    .line 33
    const/4 v9, 0x2

    .line 34
    if-ne v8, v9, :cond_0

    .line 35
    .line 36
    sget-object v8, Lfk/o0;->a:Lfk/o0;

    .line 37
    .line 38
    invoke-interface {p1, p0, v9, v8, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    check-cast v7, Ljava/lang/String;

    .line 43
    .line 44
    or-int/lit8 v4, v4, 0x4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    new-instance p0, Lbk/k;

    .line 48
    .line 49
    invoke-direct {p0, v8}, Lbk/k;-><init>(I)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_1
    sget-object v8, Lfk/o0;->a:Lfk/o0;

    .line 54
    .line 55
    invoke-interface {p1, p0, v0, v8, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    check-cast v6, Ljava/lang/String;

    .line 60
    .line 61
    or-int/lit8 v4, v4, 0x2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object v8, Lfk/o0;->a:Lfk/o0;

    .line 65
    .line 66
    invoke-interface {p1, p0, v1, v8, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Ljava/lang/String;

    .line 71
    .line 72
    or-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    move v3, v1

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, Lcom/apple/android/music/mli/g$c;

    .line 81
    .line 82
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    and-int/lit8 p1, v4, 0x1

    .line 86
    .line 87
    if-nez p1, :cond_5

    .line 88
    .line 89
    iput-object v2, p0, Lcom/apple/android/music/mli/g$c;->a:Ljava/lang/String;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iput-object v5, p0, Lcom/apple/android/music/mli/g$c;->a:Ljava/lang/String;

    .line 93
    .line 94
    :goto_1
    and-int/lit8 p1, v4, 0x2

    .line 95
    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    iput-object v2, p0, Lcom/apple/android/music/mli/g$c;->b:Ljava/lang/String;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    iput-object v6, p0, Lcom/apple/android/music/mli/g$c;->b:Ljava/lang/String;

    .line 102
    .line 103
    :goto_2
    and-int/lit8 p1, v4, 0x4

    .line 104
    .line 105
    if-nez p1, :cond_7

    .line 106
    .line 107
    iput-object v2, p0, Lcom/apple/android/music/mli/g$c;->c:Ljava/lang/String;

    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_7
    iput-object v7, p0, Lcom/apple/android/music/mli/g$c;->c:Ljava/lang/String;

    .line 111
    .line 112
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mli/g$c$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lcom/apple/android/music/mli/g$c;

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
    sget-object p0, Lcom/apple/android/music/mli/g$c$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/mli/g$c;->Companion:Lcom/apple/android/music/mli/g$c$b;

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
    iget-object v0, p2, Lcom/apple/android/music/mli/g$c;->a:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 33
    .line 34
    iget-object v1, p2, Lcom/apple/android/music/mli/g$c;->a:Ljava/lang/String;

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
    iget-object v0, p2, Lcom/apple/android/music/mli/g$c;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 52
    .line 53
    iget-object v1, p2, Lcom/apple/android/music/mli/g$c;->b:Ljava/lang/String;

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
    iget-object v0, p2, Lcom/apple/android/music/mli/g$c;->c:Ljava/lang/String;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 71
    .line 72
    iget-object p2, p2, Lcom/apple/android/music/mli/g$c;->c:Ljava/lang/String;

    .line 73
    .line 74
    const/4 v1, 0x2

    .line 75
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
