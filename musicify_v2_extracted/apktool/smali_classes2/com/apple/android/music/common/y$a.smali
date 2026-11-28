.class public final synthetic Lcom/apple/android/music/common/y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/common/y;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/common/y$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/common/y$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/y$a;->a:Lcom/apple/android/music/common/y$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.common.BottomNavigationTab"

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "tabId"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "url"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/apple/android/music/common/y$a;->descriptor:Ldk/e;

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
    const/4 p0, 0x0

    .line 2
    sget-object v0, Lcom/apple/android/music/common/y;->c:[Lbk/c;

    .line 3
    .line 4
    aget-object v0, v0, p0

    .line 5
    .line 6
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 11
    .line 12
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x2

    .line 17
    new-array v2, v2, [Lbk/c;

    .line 18
    .line 19
    aput-object v0, v2, p0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    aput-object v1, v2, p0

    .line 23
    .line 24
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
    sget-object p0, Lcom/apple/android/music/common/y$a;->descriptor:Ldk/e;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v0, Lcom/apple/android/music/common/y;->c:[Lbk/c;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move v5, v1

    .line 18
    move v6, v2

    .line 19
    move-object v4, v3

    .line 20
    :goto_0
    if-eqz v5, :cond_3

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    const/4 v8, -0x1

    .line 27
    if-eq v7, v8, :cond_2

    .line 28
    .line 29
    if-eqz v7, :cond_1

    .line 30
    .line 31
    if-ne v7, v1, :cond_0

    .line 32
    .line 33
    sget-object v7, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    invoke-interface {p1, p0, v1, v7, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/String;

    .line 40
    .line 41
    or-int/lit8 v6, v6, 0x2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Lbk/k;

    .line 45
    .line 46
    invoke-direct {p0, v7}, Lbk/k;-><init>(I)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    aget-object v7, v0, v2

    .line 51
    .line 52
    invoke-interface {p1, p0, v2, v7, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/apple/android/music/common/z;

    .line 57
    .line 58
    or-int/lit8 v6, v6, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move v5, v2

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, Lcom/apple/android/music/common/y;

    .line 67
    .line 68
    invoke-direct {p0, v6, v3, v4}, Lcom/apple/android/music/common/y;-><init>(ILcom/apple/android/music/common/z;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/common/y$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lcom/apple/android/music/common/y;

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
    sget-object p0, Lcom/apple/android/music/common/y$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/common/y;->c:[Lbk/c;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    aget-object v0, v0, v1

    .line 23
    .line 24
    iget-object v2, p2, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 25
    .line 26
    invoke-interface {p1, p0, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 30
    .line 31
    iget-object p2, p2, Lcom/apple/android/music/common/y;->b:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-interface {p1, p0, v1, v0, p2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
