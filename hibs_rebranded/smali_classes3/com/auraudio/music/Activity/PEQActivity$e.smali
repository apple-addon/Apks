.class public Lcom/auraudio/music/Activity/PEQActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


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
    iput-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->q4(Lcom/auraudio/music/Activity/PEQActivity;)Z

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const-string p1, "currentSelectedBand is null"

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 31
    .line 32
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->r4(Lcom/auraudio/music/Activity/PEQActivity;)Lr6/l;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Lr6/l;->b()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iput p2, p1, Lq6/a;->h:I

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/Activity/PEQActivity;->y4(Lcom/auraudio/music/Activity/PEQActivity;D)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object p2, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 66
    .line 67
    invoke-static {p2}, Lcom/auraudio/music/Activity/PEQActivity;->x4(Lcom/auraudio/music/Activity/PEQActivity;)Lq6/a;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iget-object p3, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 72
    .line 73
    invoke-virtual {p3}, Lcom/auraudio/music/Activity/PEQActivity;->U1()D

    .line 74
    .line 75
    .line 76
    move-result-wide p3

    .line 77
    invoke-interface {p1, p2, p3, p4}, Lt5/K;->setPeqValue(Lq6/a;D)[F

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/Activity/PEQActivity;->s4(Lcom/auraudio/music/Activity/PEQActivity;)Lt5/K;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p1}, Lt5/K;->changeToNone()V

    .line 87
    .line 88
    .line 89
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/PEQActivity$e;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 90
    .line 91
    const/4 p2, 0x1

    .line 92
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/PEQActivity;->t4(Lcom/auraudio/music/Activity/PEQActivity;Z)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method
