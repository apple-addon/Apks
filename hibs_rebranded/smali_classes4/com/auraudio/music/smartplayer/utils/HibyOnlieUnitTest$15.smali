.class Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->testGetArtistListByGroudId(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private hander()V
    .locals 0

    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->access$000()Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistListByGroudId Success !!!!!!!!!!!!!!!"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->access$000()Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistListByGroudId error !!!!!!!!!!!!!!!"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method
