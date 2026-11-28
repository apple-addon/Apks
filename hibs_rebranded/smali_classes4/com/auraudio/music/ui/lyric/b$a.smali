.class public Lcom/auraudio/music/ui/lyric/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->a0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$a;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$a;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b$a;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 22
    .line 23
    iget-object v1, v1, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_0

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b$a;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 36
    .line 37
    iget-object v1, v1, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "\u8be5\u6b4c\u8bcd\u4e0d\u652f\u6301\u81ea\u52a8\u6eda\u52a8"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_1

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$a;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 72
    .line 73
    iget-object p1, p1, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->o()V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-void
.end method
