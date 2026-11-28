.class public final Lcom/apple/android/music/common/activity/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    sget-object p0, Lja/c;->a:Lja/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v0, Lja/c;->M:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    sput-boolean p0, LR6/b;->d:Z

    .line 19
    .line 20
    return-void
.end method
