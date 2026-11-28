.class public Lcom/auraudio/music/Activity/PEQActivity$c;
.super LX4/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/PEQActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LX4/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->j4(Lcom/auraudio/music/Activity/PEQActivity;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 17
    .line 18
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->k4(Lcom/auraudio/music/Activity/PEQActivity;)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iput p2, p1, Lq6/a;->g:I

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 27
    .line 28
    .line 29
    move-result-wide p2

    .line 30
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/Activity/PEQActivity;->y4(Lcom/auraudio/music/Activity/PEQActivity;D)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->z4(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->l4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 45
    .line 46
    const p3, 0x7f1304ea

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$c;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 54
    .line 55
    invoke-static {p3}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p3}, Lq6/a;->b()D

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    const/4 v0, 0x1

    .line 68
    new-array v0, v0, [Ljava/lang/Object;

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    aput-object p3, v0, v1

    .line 72
    .line 73
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
