.class public final synthetic Lcom/apple/android/music/mli/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mli/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mli/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/mli/g$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mli/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mli/g$a;->a:Lcom/apple/android/music/mli/g$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mli.MLIResponsePayload"

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "response"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "replyIdentifier"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/apple/android/music/mli/g$a;->descriptor:Ldk/e;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/mli/g$c$a;->a:Lcom/apple/android/music/mli/g$c$a;

    .line 2
    .line 3
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 8
    .line 9
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x2

    .line 14
    new-array v1, v1, [Lbk/c;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aput-object p0, v1, v2

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    aput-object v0, v1, p0

    .line 21
    .line 22
    return-object v1
.end method

.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/mli/g$a;->descriptor:Ldk/e;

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
    :goto_0
    if-eqz v3, :cond_3

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    const/4 v8, -0x1

    .line 26
    if-eq v7, v8, :cond_2

    .line 27
    .line 28
    if-eqz v7, :cond_1

    .line 29
    .line 30
    if-ne v7, v0, :cond_0

    .line 31
    .line 32
    sget-object v7, Lfk/o0;->a:Lfk/o0;

    .line 33
    .line 34
    invoke-interface {p1, p0, v0, v7, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Ljava/lang/String;

    .line 39
    .line 40
    or-int/lit8 v4, v4, 0x2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance p0, Lbk/k;

    .line 44
    .line 45
    invoke-direct {p0, v7}, Lbk/k;-><init>(I)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    sget-object v7, Lcom/apple/android/music/mli/g$c$a;->a:Lcom/apple/android/music/mli/g$c$a;

    .line 50
    .line 51
    invoke-interface {p1, p0, v1, v7, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    check-cast v5, Lcom/apple/android/music/mli/g$c;

    .line 56
    .line 57
    or-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move v3, v1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 63
    .line 64
    .line 65
    new-instance p0, Lcom/apple/android/music/mli/g;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    and-int/lit8 p1, v4, 0x1

    .line 71
    .line 72
    if-nez p1, :cond_4

    .line 73
    .line 74
    iput-object v2, p0, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    iput-object v5, p0, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

    .line 78
    .line 79
    :goto_1
    and-int/lit8 p1, v4, 0x2

    .line 80
    .line 81
    if-nez p1, :cond_5

    .line 82
    .line 83
    iput-object v2, p0, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_5
    iput-object v6, p0, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 87
    .line 88
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mli/g$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lcom/apple/android/music/mli/g;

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
    sget-object p0, Lcom/apple/android/music/mli/g$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/mli/g;->Companion:Lcom/apple/android/music/mli/g$b;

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
    iget-object v0, p2, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :goto_0
    sget-object v0, Lcom/apple/android/music/mli/g$c$a;->a:Lcom/apple/android/music/mli/g$c$a;

    .line 33
    .line 34
    iget-object v1, p2, Lcom/apple/android/music/mli/g;->a:Lcom/apple/android/music/mli/g$c;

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
    iget-object v0, p2, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 52
    .line 53
    iget-object p2, p2, Lcom/apple/android/music/mli/g;->b:Ljava/lang/String;

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
