.class public Lm6/f$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/f$g;->a(Ljava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

.field public final synthetic b:Lm6/f$g;


# direct methods
.method public constructor <init>(Lm6/f$g;Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/f$g$a;->b:Lm6/f$g;

    .line 2
    .line 3
    iput-object p2, p0, Lm6/f$g$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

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
    iget-object v0, p0, Lm6/f$g$a;->a:Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
