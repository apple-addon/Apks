.class public final synthetic Lcom/apple/android/music/common/activity/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/activity/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/activity/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/activity/j;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lec/b;

    .line 9
    .line 10
    invoke-static {v0}, Lec/b;->a(Lec/b;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 17
    .line 18
    invoke-static {}, LXa/c;->e()Z

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lja/T0;->h()Z

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    sget-object v2, Lja/T0;->n:LO2/e$a;

    .line 31
    .line 32
    invoke-virtual {p0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lja/c;->h()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    sget-object v1, Lja/J;->a:Lja/J;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    sget-object v3, Lja/J;->j:LO2/e$a;

    .line 57
    .line 58
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    new-instance v2, Lcom/apple/android/music/common/activity/d;

    .line 69
    .line 70
    invoke-direct {v2, v0, p0, v1}, Lcom/apple/android/music/common/activity/d;-><init>(Lcom/apple/android/music/common/activity/BaseActivity;ZZ)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
