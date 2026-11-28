.class public Lcom/auraudio/music/Activity/PEQActivity$d;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->m4(Lcom/auraudio/music/Activity/PEQActivity;)Z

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 17
    .line 18
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->y4(Lcom/auraudio/music/Activity/PEQActivity;D)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->o4(Lcom/auraudio/music/Activity/PEQActivity;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->p4(Lcom/auraudio/music/Activity/PEQActivity;)Landroid/widget/TextView;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 33
    .line 34
    const p3, 0x7f1304f3

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$d;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    const/4 v0, 0x1

    .line 52
    new-array v0, v0, [Ljava/lang/Object;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    aput-object p3, v0, v1

    .line 56
    .line 57
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
