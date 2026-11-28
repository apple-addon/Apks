.class public Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln6/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->E3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ln6/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V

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
    if-nez v0, :cond_2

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_0
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-ge v0, v1, :cond_1

    .line 41
    .line 42
    invoke-interface {p1, v0}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, -0x1

    .line 47
    invoke-static {v1, v2}, Lp6/e;->j(Lcom/auraudio/music/online/onlinesource/a;I)Lp6/e;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 58
    .line 59
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getTotalNumberOfItems()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->B3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;ILjava/util/List;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->A3(Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    return-void
.end method
