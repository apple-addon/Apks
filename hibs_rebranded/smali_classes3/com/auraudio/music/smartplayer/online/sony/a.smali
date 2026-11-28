.class public final synthetic Lcom/auraudio/music/smartplayer/online/sony/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->b:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->c:Ljava/lang/String;

    iput p4, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->d:I

    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onResult(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->b:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->c:Ljava/lang/String;

    iget v3, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->d:I

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/online/sony/a;->e:Ljava/lang/String;

    move-object v5, p1

    check-cast v5, Ljava/lang/String;

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->a(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method
