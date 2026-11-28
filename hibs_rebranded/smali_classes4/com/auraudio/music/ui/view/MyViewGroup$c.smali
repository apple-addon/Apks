.class public Lcom/auraudio/music/ui/view/MyViewGroup$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/view/LineView$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/MyViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/MyViewGroup;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/MyViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/view/MyViewGroup;->a(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/ui/view/MyViewGroup;->f(Lcom/auraudio/music/ui/view/MyViewGroup;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 14
    .line 15
    invoke-static {v2, p1}, Lcom/auraudio/music/ui/view/MyViewGroup;->g(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 20
    .line 21
    invoke-static {v3, p2}, Lcom/auraudio/music/ui/view/MyViewGroup;->h(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v4, 0x3

    .line 26
    new-array v4, v4, [Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    aput-object v2, v4, v5

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    aput-object v3, v4, v2

    .line 33
    .line 34
    const-string v3, "0.6"

    .line 35
    .line 36
    const/4 v6, 0x2

    .line 37
    aput-object v3, v4, v6

    .line 38
    .line 39
    invoke-static {v1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/ui/view/MyViewGroup;->e(Lcom/auraudio/music/ui/view/MyViewGroup;)[Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 53
    .line 54
    invoke-static {v1, p1}, Lcom/auraudio/music/ui/view/MyViewGroup;->g(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    aput-object p1, v0, v5

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/ui/view/MyViewGroup;->e(Lcom/auraudio/music/ui/view/MyViewGroup;)[Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup$c;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 67
    .line 68
    invoke-static {v0, p2}, Lcom/auraudio/music/ui/view/MyViewGroup;->h(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    aput-object p2, p1, v2

    .line 73
    .line 74
    return-void
.end method
