.class public Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln6/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->requestDatasOnline(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->a:I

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->J3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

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
    if-nez v0, :cond_5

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
    if-nez p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->J3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->a:I

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ge p2, v1, :cond_3

    .line 45
    .line 46
    new-instance p2, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    :goto_0
    iget v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->a:I

    .line 53
    .line 54
    if-ge v1, v2, :cond_1

    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 57
    .line 58
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lcom/auraudio/music/online/onlinesource/a;

    .line 67
    .line 68
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    :goto_1
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-ge v0, v1, :cond_2

    .line 79
    .line 80
    invoke-interface {p1, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    add-int/lit8 v0, v0, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 91
    .line 92
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    :goto_2
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-ge v0, p2, :cond_4

    .line 114
    .line 115
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 116
    .line 117
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-interface {p1, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    add-int/lit8 v0, v0, 0x1

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    :goto_3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 132
    .line 133
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 138
    .line 139
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->G3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {p2, p1, v0}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->K3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;ILjava/util/List;)V

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity$b;->b:Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;->J3(Lcom/auraudio/music/onlinesource/tidal/TidalTrackListActivity;)V

    .line 150
    .line 151
    .line 152
    :goto_4
    return-void
.end method
