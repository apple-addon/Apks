.class public Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/MainCayinLanActivity;->u4(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

.field public final synthetic b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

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
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$f;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->C3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Landroid/widget/ImageButton;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const v2, 0x7f0804b7

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 46
    .line 47
    invoke-static {v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->C3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Landroid/widget/ImageButton;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const v2, 0x7f0804b8

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->C3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Landroid/widget/ImageButton;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const v2, 0x7f0804b9

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;->b:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->C3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Landroid/widget/ImageButton;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const v2, 0x7f0804b6

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method
