.class public final synthetic Lׅ/me;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/me;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, Lׅ/me;->A:Z

    iput-object p1, p0, Lׅ/me;->X:Landroid/app/Activity;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/me;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/me;->X:Landroid/app/Activity;

    iput-boolean p2, p0, Lׅ/me;->A:Z

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .line 1
    iget p2, p0, Lׅ/me;->B:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/me;->X:Landroid/app/Activity;

    .line 4
    .line 5
    iget-boolean v1, p0, Lׅ/me;->A:Z

    .line 6
    .line 7
    packed-switch p2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string p1, "https://powerampapp.com/downloads/"

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    :try_start_0
    const-string p2, "Poweramp-v3-build-last-beta-uni.apk"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const-string p2, "Poweramp-v3-build-last-uni.apk"

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {v0, p1}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_2

    .line 29
    :goto_1
    const-string p2, "UpdateCheckHelper"

    .line 30
    .line 31
    const-string v0, ""

    .line 32
    .line 33
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 34
    .line 35
    .line 36
    :goto_2
    return-void

    .line 37
    :pswitch_0
    check-cast v0, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 38
    .line 39
    sget-boolean p2, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 40
    .line 41
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 42
    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->K()V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
