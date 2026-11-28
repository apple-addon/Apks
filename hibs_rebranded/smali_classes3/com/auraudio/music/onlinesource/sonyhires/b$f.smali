.class public Lcom/auraudio/music/onlinesource/sonyhires/b$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/b;->D2(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b$f;->a:Lcom/auraudio/music/onlinesource/sonyhires/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getSeq()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getSeq()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sub-int/2addr p1, p2

    .line 10
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/b$f;->a(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
