.class public Lcom/auraudio/music/ui/lyric/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/lyric/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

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
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    :pswitch_0
    goto :goto_0

    .line 9
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 16
    .line 17
    add-int/lit16 v0, v0, 0x1f4

    .line 18
    .line 19
    iput v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 29
    .line 30
    add-int/lit16 v0, v0, -0x1f4

    .line 31
    .line 32
    iput v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->q:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget p1, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 42
    .line 43
    const/4 v0, 0x6

    .line 44
    if-ge p1, v0, :cond_0

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iget v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x3

    .line 55
    .line 56
    iput v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget p1, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 66
    .line 67
    const/4 v0, -0x6

    .line 68
    if-le p1, v0, :cond_0

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 77
    .line 78
    add-int/lit8 v0, v0, -0x3

    .line 79
    .line 80
    iput v0, p1, Lcom/auraudio/music/ui/lyric/PlayLyricView;->O:I

    .line 81
    .line 82
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a$c;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 83
    .line 84
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/a;->f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x7f0a0511
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
