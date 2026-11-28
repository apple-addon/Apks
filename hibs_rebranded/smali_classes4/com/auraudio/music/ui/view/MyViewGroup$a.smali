.class public Lcom/auraudio/music/ui/view/MyViewGroup$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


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
    iput-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 5

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "textView xxxx=="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/ui/view/MyViewGroup;->a(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/widget/TextView;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "textView yyyy=="

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 44
    .line 45
    invoke-static {v2}, Lcom/auraudio/music/ui/view/MyViewGroup;->a(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v1, 0x2

    .line 64
    new-array v1, v1, [I

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/auraudio/music/ui/view/MyViewGroup;->a(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/widget/TextView;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 73
    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    aget v2, v1, v2

    .line 77
    .line 78
    const/4 v3, 0x1

    .line 79
    aget v1, v1, v3

    .line 80
    .line 81
    new-instance v3, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v4, "x:"

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v4, "y:"

    .line 95
    .line 96
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 110
    .line 111
    invoke-static {v0, v2}, Lcom/auraudio/music/ui/view/MyViewGroup;->b(Lcom/auraudio/music/ui/view/MyViewGroup;I)I

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup$a;->a:Lcom/auraudio/music/ui/view/MyViewGroup;

    .line 115
    .line 116
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/view/MyViewGroup;->c(Lcom/auraudio/music/ui/view/MyViewGroup;I)I

    .line 117
    .line 118
    .line 119
    return-void
.end method
