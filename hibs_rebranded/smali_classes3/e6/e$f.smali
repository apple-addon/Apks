.class public Le6/e$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/e;->onClickItem(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzArtistInfoActivity;

.field public final synthetic b:Le6/e;


# direct methods
.method public constructor <init>(Le6/e;Lcom/auraudio/music/onlinesource/qobuz/QobuzArtistInfoActivity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le6/e$f;->b:Le6/e;

    .line 2
    .line 3
    iput-object p2, p0, Le6/e$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzArtistInfoActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Le6/e$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
