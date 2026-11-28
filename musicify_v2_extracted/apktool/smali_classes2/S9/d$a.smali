.class public final synthetic LS9/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "LS9/d;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LS9/d$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LS9/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS9/d$a;->a:LS9/d$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.play.model.SDKAppAuthorizations"

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "status"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "data"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "appList"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    sput-object v1, LS9/d$a;->descriptor:Ldk/e;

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
    sget-object p0, Lfk/J;->a:Lfk/J;

    .line 2
    .line 3
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, LS9/c$a;->a:LS9/c$a;

    .line 8
    .line 9
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LS9/a;->a:LS9/a;

    .line 14
    .line 15
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x3

    .line 20
    new-array v2, v2, [Lbk/c;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object p0, v2, v3

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object v0, v2, p0

    .line 27
    .line 28
    const/4 p0, 0x2

    .line 29
    aput-object v1, v2, p0

    .line 30
    .line 31
    return-object v2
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
    sget-object p0, LS9/d$a;->descriptor:Ldk/e;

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
    move v5, v0

    .line 16
    move v6, v1

    .line 17
    move-object v3, v2

    .line 18
    move-object v4, v3

    .line 19
    :goto_0
    if-eqz v5, :cond_4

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
    if-eq v7, v8, :cond_3

    .line 27
    .line 28
    if-eqz v7, :cond_2

    .line 29
    .line 30
    if-eq v7, v0, :cond_1

    .line 31
    .line 32
    const/4 v8, 0x2

    .line 33
    if-ne v7, v8, :cond_0

    .line 34
    .line 35
    sget-object v7, LS9/a;->a:LS9/a;

    .line 36
    .line 37
    invoke-interface {p1, p0, v8, v7, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Ljava/util/List;

    .line 42
    .line 43
    or-int/lit8 v6, v6, 0x4

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p0, Lbk/k;

    .line 47
    .line 48
    invoke-direct {p0, v7}, Lbk/k;-><init>(I)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_1
    sget-object v7, LS9/c$a;->a:LS9/c$a;

    .line 53
    .line 54
    invoke-interface {p1, p0, v0, v7, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, LS9/c;

    .line 59
    .line 60
    or-int/lit8 v6, v6, 0x2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    sget-object v7, Lfk/J;->a:Lfk/J;

    .line 64
    .line 65
    invoke-interface {p1, p0, v1, v7, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Ljava/lang/Integer;

    .line 70
    .line 71
    or-int/lit8 v6, v6, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    move v5, v1

    .line 75
    goto :goto_0

    .line 76
    :cond_4
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 77
    .line 78
    .line 79
    new-instance p0, LS9/d;

    .line 80
    .line 81
    invoke-direct {p0, v6, v2, v3, v4}, LS9/d;-><init>(ILjava/lang/Integer;LS9/c;Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, LS9/d$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, LS9/d;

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
    sget-object p0, LS9/d$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, LS9/d;->Companion:LS9/d$b;

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lek/b;->u0(Ldk/e;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object v1, p2, LS9/d;->a:Ljava/lang/Integer;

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
    sget-object v0, Lfk/J;->a:Lfk/J;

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
    iget-object v1, p2, LS9/d;->b:LS9/c;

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
    sget-object v0, LS9/c$a;->a:LS9/c$a;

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
    iget-object p2, p2, LS9/d;->c:Ljava/util/List;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    if-eqz v1, :cond_5

    .line 65
    .line 66
    iget-object v0, v1, LS9/c;->c:LS9/b;

    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    iget-object v0, v0, LS9/b;->a:Ljava/util/List;

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    const/4 v0, 0x0

    .line 74
    :goto_2
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_6

    .line 79
    .line 80
    :goto_3
    sget-object v0, LS9/a;->a:LS9/a;

    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_6
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
