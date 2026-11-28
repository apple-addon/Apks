.class public final Lkb/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/serialization/GsonFactory;->createGson()Lcom/google/gson/Gson;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 6
    .line 7
    return-void
.end method

.method public static final a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "responseClass"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lkb/c;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lkb/c;-><init>(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LMh/a;

    .line 17
    .line 18
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
