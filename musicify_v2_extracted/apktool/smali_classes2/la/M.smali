.class public final Lla/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN8/d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lla/d;


# direct methods
.method public constructor <init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Lla/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lla/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/M;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/M;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lla/M;->c:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lla/M;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 11
    .line 12
    iput-object p5, p0, Lla/M;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lla/M;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lla/M;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/M;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lla/M;->j:Lla/d;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lla/M;->c:Ljava/util/Map;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    iget-object p3, p0, Lla/M;->a:LN8/d;

    .line 38
    .line 39
    iget-object v0, p0, Lla/M;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    invoke-static {p3, v0, p1, v7, p2}, Lla/I;->d(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    iget-object v6, p0, Lla/M;->j:Lla/d;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    iget-object v0, p0, Lla/M;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 48
    .line 49
    iget-object v1, p0, Lla/M;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    iget-object v2, p0, Lla/M;->e:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v3, p0, Lla/M;->f:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v4, p0, Lla/M;->g:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v5, p0, Lla/M;->h:Loi/a;

    .line 58
    .line 59
    invoke-static/range {v0 .. v8}, Lla/I;->h(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Lla/d;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
