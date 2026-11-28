.class public final Loa/w;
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
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic b:LZb/g;

.field public final synthetic c:LZb/g;

.field public final synthetic d:Ljava/lang/Integer;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loa/q;

.field public final synthetic h:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;LZb/g;LZb/g;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Loa/q;Loi/q;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/w;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 5
    .line 6
    iput-object p2, p0, Loa/w;->b:LZb/g;

    .line 7
    .line 8
    iput-object p3, p0, Loa/w;->c:LZb/g;

    .line 9
    .line 10
    iput-object p4, p0, Loa/w;->d:Ljava/lang/Integer;

    .line 11
    .line 12
    iput-object p5, p0, Loa/w;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    iput-object p6, p0, Loa/w;->f:Ljava/util/List;

    .line 15
    .line 16
    iput-object p7, p0, Loa/w;->g:Loa/q;

    .line 17
    .line 18
    iput-object p8, p0, Loa/w;->h:Loi/q;

    .line 19
    .line 20
    iput-object p9, p0, Loa/w;->j:Loi/q;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_1
    :goto_0
    iget-object v1, p0, Loa/w;->a:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    array-length p1, p1

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    :goto_1
    const/4 p3, 0x1

    .line 51
    if-le p1, p3, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Loa/w;->b:LZb/g;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    iget-object p1, p0, Loa/w;->c:LZb/g;

    .line 57
    .line 58
    :goto_2
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance v0, Loa/v;

    .line 65
    .line 66
    iget-object v3, p0, Loa/w;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    iget-object v6, p0, Loa/w;->h:Loi/q;

    .line 69
    .line 70
    iget-object v7, p0, Loa/w;->j:Loi/q;

    .line 71
    .line 72
    iget-object v2, p0, Loa/w;->d:Ljava/lang/Integer;

    .line 73
    .line 74
    iget-object v4, p0, Loa/w;->f:Ljava/util/List;

    .line 75
    .line 76
    iget-object v5, p0, Loa/w;->g:Loa/q;

    .line 77
    .line 78
    invoke-direct/range {v0 .. v7}, Loa/v;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/lang/Integer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;Loa/q;Loi/q;Loi/q;)V

    .line 79
    .line 80
    .line 81
    const p0, 0x718966e1

    .line 82
    .line 83
    .line 84
    invoke-static {p0, p3, v0, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const/16 p3, 0x38

    .line 89
    .line 90
    invoke-static {p1, p0, p2, p3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
