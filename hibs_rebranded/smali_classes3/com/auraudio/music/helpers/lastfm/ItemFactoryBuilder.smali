.class final Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final INSTANCE:Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;


# instance fields
.field private final factories:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->INSTANCE:Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->factories:Ljava/util/Map;

    .line 10
    .line 11
    const-class v0, Lcom/auraudio/music/helpers/lastfm/Album;

    .line 12
    .line 13
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Album;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->addItemFactory(Ljava/lang/Class;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)V

    .line 16
    .line 17
    .line 18
    const-class v0, Lcom/auraudio/music/helpers/lastfm/Artist;

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Artist;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->addItemFactory(Ljava/lang/Class;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)V

    .line 23
    .line 24
    .line 25
    const-class v0, Lcom/auraudio/music/helpers/lastfm/Image;

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Image;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->addItemFactory(Ljava/lang/Class;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static getFactoryBuilder()Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->INSTANCE:Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addItemFactory(Ljava/lang/Class;Lcom/auraudio/music/helpers/lastfm/ItemFactory;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->factories:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getItemFactory(Ljava/lang/Class;)Lcom/auraudio/music/helpers/lastfm/ItemFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/ItemFactoryBuilder;->factories:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 8
    .line 9
    return-object p1
.end method
