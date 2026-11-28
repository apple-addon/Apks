.class Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->testDownloadAudio2(Ljava/lang/String;JJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$playurl:Ljava/lang/String;

.field final synthetic val$userId:J


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$10;->val$playurl:Ljava/lang/String;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$10;->val$userId:J

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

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
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testDownloadAudio2 Success !!!!!!!!!!!!!!!"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$10;->val$playurl:Ljava/lang/String;

    .line 13
    .line 14
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest$10;->val$userId:J

    .line 15
    .line 16
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->testDownloadAudio3(Ljava/lang/String;J)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyOnlieUnitTest;->access$000()Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testDownloadAudio2 error !!!!!!!!!!!!!!!"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method
