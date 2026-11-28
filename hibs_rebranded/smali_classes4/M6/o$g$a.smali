.class public LM6/o$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/o$g;->onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LM6/o$g;


# direct methods
.method public constructor <init>(LM6/o$g;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/o$g$a;->b:LM6/o$g;

    .line 2
    .line 3
    iput-object p2, p0, LM6/o$g$a;->a:Ljava/lang/String;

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
    .locals 2

    .line 1
    iget-object v0, p0, LM6/o$g$a;->b:LM6/o$g;

    .line 2
    .line 3
    iget-object v0, v0, LM6/o$g;->a:LM6/o;

    .line 4
    .line 5
    iget-object v0, v0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 6
    .line 7
    iget-object v1, p0, LM6/o$g$a;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->C0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
