.class Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/MyGestureDetector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MySimpleOnGestureListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/MyGestureDetector;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/MyGestureDetector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private nextActivity(Landroid/content/Intent;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/MyGestureDetector;->access$300(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private previousActivity(Landroid/content/Intent;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/MyGestureDetector;->access$300(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    .line 1
    const/4 p3, 0x1

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    sub-float/2addr p2, p1

    .line 25
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/high16 p2, 0x43fa0000    # 500.0f

    .line 30
    .line 31
    cmpl-float p1, p1, p2

    .line 32
    .line 33
    if-lez p1, :cond_1

    .line 34
    .line 35
    return p3

    .line 36
    :cond_1
    sub-float p1, v0, p4

    .line 37
    .line 38
    iget-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 39
    .line 40
    invoke-static {p2}, Lcom/auraudio/music/tools/MyGestureDetector;->access$000(Lcom/auraudio/music/tools/MyGestureDetector;)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    int-to-float p2, p2

    .line 45
    cmpl-float p1, p1, p2

    .line 46
    .line 47
    if-lez p1, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$100(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->previousActivity(Landroid/content/Intent;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$200(Lcom/auraudio/music/tools/MyGestureDetector;)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$100(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_2

    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$300(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/app/Activity;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 85
    .line 86
    .line 87
    :cond_2
    sub-float/2addr p4, v0

    .line 88
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$000(Lcom/auraudio/music/tools/MyGestureDetector;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    int-to-float p1, p1

    .line 95
    cmpl-float p1, p4, p1

    .line 96
    .line 97
    if-lez p1, :cond_3

    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$400(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->nextActivity(Landroid/content/Intent;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 109
    .line 110
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$200(Lcom/auraudio/music/tools/MyGestureDetector;)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_3

    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 121
    .line 122
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$400(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_3

    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;->this$0:Lcom/auraudio/music/tools/MyGestureDetector;

    .line 129
    .line 130
    invoke-static {p1}, Lcom/auraudio/music/tools/MyGestureDetector;->access$300(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/app/Activity;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 135
    .line 136
    .line 137
    :cond_3
    :goto_0
    return p3
.end method
