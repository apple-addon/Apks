.class public Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln6/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ln6/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ln6/a;Lc6/b;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lc6/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p2}, Lc6/b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Ln6/a;->d()Ljava/lang/reflect/Type;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    new-array v1, v0, [Lcom/alibaba/fastjson/parser/Feature;

    .line 17
    .line 18
    invoke-static {p2, p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/reflect/Type;[Lcom/alibaba/fastjson/parser/Feature;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 23
    .line 24
    new-instance p2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->a:I

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 39
    .line 40
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Lp6/a;->d()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-ge v1, v2, :cond_2

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    :goto_0
    iget v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->a:I

    .line 56
    .line 57
    if-ge v1, v2, :cond_1

    .line 58
    .line 59
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 60
    .line 61
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lp6/a;->d()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lp6/b;

    .line 74
    .line 75
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    add-int/lit8 v1, v1, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->w3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)Lp6/a;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v1}, Lp6/a;->b()V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_1
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-ge v0, v1, :cond_3

    .line 95
    .line 96
    invoke-interface {p1, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const/4 v2, -0x1

    .line 101
    invoke-static {v1, v2}, Lp6/e;->j(Lcom/auraudio/music/online/onlinesource/a;I)Lp6/e;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    add-int/lit8 v0, v0, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 112
    .line 113
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->B3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;ILjava/util/List;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 122
    .line 123
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V

    .line 124
    .line 125
    .line 126
    :goto_2
    return-void
.end method
