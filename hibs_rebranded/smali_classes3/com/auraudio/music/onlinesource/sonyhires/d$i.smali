.class public Lcom/auraudio/music/onlinesource/sonyhires/d$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/d$s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/d;->G(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->c:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$i;->c:I

    .line 8
    .line 9
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->g(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
