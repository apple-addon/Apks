.class public final Lcom/apple/android/music/radio3/RadioViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/radio3/RadioViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final synthetic a:I


# direct methods
.method public static a(Lcom/apple/android/music/radio3/RadioViewModel$b;)Ljava/util/HashMap;
    .locals 7

    .line 1
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 2
    .line 3
    sget-object v0, LQb/a;->a:LQb/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LQb/a;->h()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const-string v0, "subscriber"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v0, "nonsubscriber"

    .line 18
    .line 19
    :goto_0
    new-instance v1, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v2, "platform"

    .line 22
    .line 23
    const-string v3, "android"

    .line 24
    .line 25
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v3, "tabs"

    .line 31
    .line 32
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lkotlin/Pair;

    .line 36
    .line 37
    const-string v3, "extend[stations]"

    .line 38
    .line 39
    const-string v4, "editorialArtwork"

    .line 40
    .line 41
    invoke-direct {v0, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lkotlin/Pair;

    .line 45
    .line 46
    const-string v4, "include[stations]"

    .line 47
    .line 48
    const-string v5, "events"

    .line 49
    .line 50
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance v4, Lkotlin/Pair;

    .line 54
    .line 55
    const-string v5, "art[url]"

    .line 56
    .line 57
    const-string v6, "c"

    .line 58
    .line 59
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    filled-new-array {v1, v2, v0, v3, v4}, [Lkotlin/Pair;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    return-object v0
.end method
