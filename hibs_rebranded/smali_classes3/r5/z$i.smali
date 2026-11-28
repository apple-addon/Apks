.class public Lr5/z$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr5/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lr5/z;


# direct methods
.method public constructor <init>(Lr5/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z$i;->a:Lr5/z;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    :try_start_0
    iget-object p1, p0, Lr5/z$i;->a:Lr5/z;

    .line 2
    .line 3
    invoke-static {p1}, Lr5/z;->l(Lr5/z;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    const-string p2, ":"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 20
    .line 21
    invoke-static {p2}, Lr5/z;->i(Lr5/z;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    aget-object p3, p1, p3

    .line 28
    .line 29
    invoke-static {p2, p3}, Lr5/z;->m(Lr5/z;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 33
    .line 34
    invoke-static {p2}, Lr5/z;->z(Lr5/z;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-lez p2, :cond_0

    .line 43
    .line 44
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 45
    .line 46
    invoke-static {p2}, Lr5/z;->u(Lr5/z;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 50
    .line 51
    array-length p3, p1

    .line 52
    add-int/lit8 p3, p3, -0x1

    .line 53
    .line 54
    aget-object p1, p1, p3

    .line 55
    .line 56
    invoke-static {p2, p1}, Lr5/z;->x(Lr5/z;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object p2, p0, Lr5/z$i;->a:Lr5/z;

    .line 63
    .line 64
    array-length p3, p1

    .line 65
    add-int/lit8 p3, p3, -0x1

    .line 66
    .line 67
    aget-object p1, p1, p3

    .line 68
    .line 69
    invoke-static {p2, p1}, Lr5/z;->w(Lr5/z;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lr5/z$i;->a:Lr5/z;

    .line 73
    .line 74
    iget-object p2, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 75
    .line 76
    if-nez p2, :cond_1

    .line 77
    .line 78
    invoke-static {p1}, Lr5/z;->n(Lr5/z;)Landroid/app/Activity;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iget-object p3, p0, Lr5/z$i;->a:Lr5/z;

    .line 83
    .line 84
    invoke-static {p3}, Lr5/z;->n(Lr5/z;)Landroid/app/Activity;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    const p4, 0x7f13005b

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-static {p2, p3}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    iput-object p2, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 100
    .line 101
    :cond_1
    iget-object p1, p0, Lr5/z$i;->a:Lr5/z;

    .line 102
    .line 103
    iget-object p1, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_2

    .line 110
    .line 111
    iget-object p1, p0, Lr5/z$i;->a:Lr5/z;

    .line 112
    .line 113
    iget-object p1, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    :goto_1
    return-void
.end method
