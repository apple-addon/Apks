.class public LP6/l0$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->F(Landroid/widget/ListView;LH4/k;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LH4/k;

.field public final synthetic c:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;ILH4/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$j;->c:LP6/l0;

    .line 2
    .line 3
    iput p2, p0, LP6/l0$j;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LP6/l0$j;->b:LH4/k;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    iget p1, p0, LP6/l0$j;->a:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-ne p1, p2, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, LP6/l0$j;->b:LH4/k;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, LH4/k;->a()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, LP6/l0$j;->c:LP6/l0;

    .line 25
    .line 26
    invoke-static {p2}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 27
    .line 28
    .line 29
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 30
    .line 31
    .line 32
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    iget-object p2, p0, LP6/l0$j;->c:LP6/l0;

    .line 39
    .line 40
    invoke-static {p2}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, LP6/l0$j;->c:LP6/l0;

    .line 52
    .line 53
    invoke-static {p2}, LP6/l0;->j(LP6/l0;)LP6/n0;

    .line 54
    .line 55
    .line 56
    invoke-static {}, LP6/n0;->b()LP6/n0;

    .line 57
    .line 58
    .line 59
    invoke-static {}, LP6/n0;->a()LP6/n0$a;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-interface {p2, p1}, LP6/n0$a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    if-nez p1, :cond_1

    .line 68
    .line 69
    iget-object p1, p0, LP6/l0$j;->b:LH4/k;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    invoke-virtual {p1}, LH4/k;->a()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget-object p2, p0, LP6/l0$j;->c:LP6/l0;

    .line 88
    .line 89
    invoke-static {p2}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 90
    .line 91
    .line 92
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2}, LP6/Q0;->b()LP6/Q0$a;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_1

    .line 101
    .line 102
    iget-object p2, p0, LP6/l0$j;->c:LP6/l0;

    .line 103
    .line 104
    invoke-static {p2}, LP6/l0;->k(LP6/l0;)LP6/Q0;

    .line 105
    .line 106
    .line 107
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p2}, LP6/Q0;->b()LP6/Q0$a;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-interface {p2, p1}, LP6/Q0$a;->storageCallback(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    :cond_1
    :goto_0
    return-void
.end method
