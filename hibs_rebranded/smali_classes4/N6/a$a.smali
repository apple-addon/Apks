.class public LN6/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LN6/a;


# direct methods
.method public constructor <init>(LN6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/a$a;->a:LN6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sub-int/2addr p2, p1

    .line 14
    neg-int p1, p2

    .line 15
    return p1
.end method
