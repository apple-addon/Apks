.class public final synthetic Lׅ/rq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:Lׅ/yq1;

.field public final synthetic X:I

.field public final synthetic x:Ljava/lang/Runnable;

.field public final synthetic y:Landroid/content/DialogInterface;


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;ZILjava/lang/Runnable;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rq1;->B:Lׅ/yq1;

    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/rq1;->A:Z

    .line 7
    .line 8
    iput p3, p0, Lׅ/rq1;->X:I

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/rq1;->x:Ljava/lang/Runnable;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/rq1;->y:Landroid/content/DialogInterface;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/rq1;->B:Lׅ/yq1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/rq1;->A:Z

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/rq1;->x:Ljava/lang/Runnable;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/rq1;->y:Landroid/content/DialogInterface;

    .line 10
    .line 11
    const-wide/16 v5, 0x33

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v2, v0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    invoke-interface {v2, v7}, Lׅ/xq1;->setPreferenceScreen(Landroid/preference/PreferenceScreen;)V

    .line 19
    .line 20
    .line 21
    iget v2, p0, Lׅ/rq1;->X:I

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lׅ/yq1;->A(I)Landroid/preference/PreferenceScreen;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/yq1;->z()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/yq1;->a()V

    .line 30
    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance v2, Lׅ/sq1;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-direct {v2, v0, v4, v3}, Lׅ/sq1;-><init>(Lׅ/yq1;Landroid/content/DialogInterface;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V

    .line 50
    .line 51
    .line 52
    :cond_2
    new-instance v2, Lׅ/sq1;

    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    invoke-direct {v2, v0, v4, v3}, Lׅ/sq1;-><init>(Lׅ/yq1;Landroid/content/DialogInterface;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 59
    .line 60
    .line 61
    return-void
.end method
