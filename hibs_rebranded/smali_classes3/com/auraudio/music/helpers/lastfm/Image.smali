.class public Lcom/auraudio/music/helpers/lastfm/Image;
.super Lcom/auraudio/music/helpers/lastfm/ImageHolder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;
    }
.end annotation


# static fields
.field static final FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/helpers/lastfm/ItemFactory<",
            "Lcom/auraudio/music/helpers/lastfm/Image;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/lastfm/Image$ImageFactory;-><init>(Lcom/auraudio/music/helpers/lastfm/Image$1;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/auraudio/music/helpers/lastfm/Image;->FACTORY:Lcom/auraudio/music/helpers/lastfm/ItemFactory;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/ImageHolder;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/lastfm/Image$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/Image;-><init>()V

    return-void
.end method

.method public static synthetic access$202(Lcom/auraudio/music/helpers/lastfm/Image;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Image;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Image;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
