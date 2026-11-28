.class public Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/buttom/playview/CircleProgress$a;-><init>(Lcom/auraudio/music/buttom/playview/CircleProgress;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/buttom/playview/CircleProgress;

.field public final synthetic b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/buttom/playview/CircleProgress$a;Lcom/auraudio/music/buttom/playview/CircleProgress;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->a:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v0, 0x10

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 9
    .line 10
    iget-boolean v0, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget v0, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->g:F

    .line 16
    .line 17
    const/high16 v1, 0x3f800000    # 1.0f

    .line 18
    .line 19
    add-float/2addr v0, v1

    .line 20
    iput v0, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->g:F

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 23
    .line 24
    float-to-int v0, v0

    .line 25
    invoke-virtual {p1, v0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->setMainProgress(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 33
    .line 34
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->a(Lcom/auraudio/music/buttom/playview/CircleProgress$a;J)J

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 38
    .line 39
    iget v0, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->g:F

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/buttom/playview/CircleProgress;->a(Lcom/auraudio/music/buttom/playview/CircleProgress;)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    int-to-float p1, p1

    .line 48
    cmpl-float p1, v0, p1

    .line 49
    .line 50
    if-ltz p1, :cond_2

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;->b:Lcom/auraudio/music/buttom/playview/CircleProgress$a;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->c()V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_0
    return-void
.end method
