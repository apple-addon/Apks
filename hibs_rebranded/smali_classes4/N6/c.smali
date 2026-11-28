.class public final synthetic LN6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/a;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/lyric/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN6/c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LN6/c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    check-cast p1, Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/lyric/a;->e(Lcom/auraudio/music/ui/lyric/a;Ljava/util/List;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
