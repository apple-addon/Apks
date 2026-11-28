.class public final synthetic Lcom/apple/android/music/utils/StoreLoc$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/utils/StoreLoc;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/utils/StoreLoc;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/StoreLoc$a;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/StoreLoc$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/StoreLoc$a;->a:Lcom/apple/android/music/utils/StoreLoc$a;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.utils.StoreLoc"

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "loc"

    .line 17
    .line 18
    invoke-virtual {v1, v0, v3}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lcom/apple/android/music/utils/StoreLoc$a;->descriptor:Ldk/e;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/StoreLoc;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object p0, p0, v0

    .line 7
    .line 8
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Lbk/c;

    .line 14
    .line 15
    aput-object p0, v1, v0

    .line 16
    .line 17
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
    sget-object p0, Lcom/apple/android/music/utils/StoreLoc$a;->descriptor:Ldk/e;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, Lcom/apple/android/music/utils/StoreLoc;->access$get$childSerializers$cp()[Lbk/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v1

    .line 20
    move v5, v2

    .line 21
    move-object v6, v3

    .line 22
    :goto_0
    if-eqz v4, :cond_2

    .line 23
    .line 24
    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    const/4 v8, -0x1

    .line 29
    if-eq v7, v8, :cond_1

    .line 30
    .line 31
    if-nez v7, :cond_0

    .line 32
    .line 33
    aget-object v5, v0, v2

    .line 34
    .line 35
    invoke-interface {p1, p0, v2, v5, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    move-object v6, v5

    .line 40
    check-cast v6, Ljava/util/Map;

    .line 41
    .line 42
    move v5, v1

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
    move v4, v2

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    .line 53
    .line 54
    .line 55
    new-instance p0, Lcom/apple/android/music/utils/StoreLoc;

    .line 56
    .line 57
    invoke-direct {p0, v5, v6, v3}, Lcom/apple/android/music/utils/StoreLoc;-><init>(ILjava/util/Map;Lfk/k0;)V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/utils/StoreLoc$a;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/utils/StoreLoc;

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
    sget-object p0, Lcom/apple/android/music/utils/StoreLoc$a;->descriptor:Ldk/e;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p2, p1, p0}, Lcom/apple/android/music/utils/StoreLoc;->write$Self$app_fuseRelease(Lcom/apple/android/music/utils/StoreLoc;Lek/b;Ldk/e;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
