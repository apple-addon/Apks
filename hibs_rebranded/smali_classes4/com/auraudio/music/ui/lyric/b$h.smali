.class public Lcom/auraudio/music/ui/lyric/b$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->F0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$h;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/lyric/b$h;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$h;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$h;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/ui/lyric/b;->t(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    :try_start_0
    const-string p2, "lyrics"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/lyric/b$h;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/ui/lyric/b$h;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p2, p1, p3}, Lcom/auraudio/music/ui/lyric/b;->t(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$h;->b:Lcom/auraudio/music/ui/lyric/b;

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    iget-object p3, p0, Lcom/auraudio/music/ui/lyric/b$h;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/ui/lyric/b;->t(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
