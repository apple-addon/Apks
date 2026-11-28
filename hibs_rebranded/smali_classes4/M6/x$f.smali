.class public LM6/x$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/x;->e2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/x;


# direct methods
.method public constructor <init>(LM6/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isMmqMusic(Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LM6/x$f;->a:LM6/x;

    .line 4
    .line 5
    invoke-static {v0}, LM6/x;->X1(LM6/x;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LM6/x$f;->a:LM6/x;

    .line 9
    .line 10
    invoke-static {v0, p1}, LM6/x;->w1(LM6/x;Z)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onMmqUIUpdateForMeta(I)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 5
    .line 6
    invoke-static {p1, v0}, LM6/x;->w1(LM6/x;Z)Z

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 10
    .line 11
    invoke-static {p1}, LM6/x;->y1(LM6/x;)Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f1303cf

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {p1, v0}, LM6/x;->x1(LM6/x;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    if-ne p1, v1, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 34
    .line 35
    invoke-static {p1, v0}, LM6/x;->w1(LM6/x;Z)Z

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 39
    .line 40
    invoke-static {p1}, LM6/x;->y1(LM6/x;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const v1, 0x7f1303e4

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v0}, LM6/x;->x1(LM6/x;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-static {p1, v0}, LM6/x;->w1(LM6/x;Z)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 66
    .line 67
    invoke-static {p1}, LM6/x;->A1(LM6/x;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iget-object v1, p0, LM6/x$f;->a:LM6/x;

    .line 72
    .line 73
    invoke-static {v1}, LM6/x;->y1(LM6/x;)Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const v2, 0x7f130739

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {p1, v0}, LM6/x;->z1(LM6/x;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    :goto_0
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 96
    .line 97
    invoke-static {p1}, LM6/x;->U1(LM6/x;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/x$f;->a:LM6/x;

    .line 2
    .line 3
    invoke-static {v0}, LM6/x;->U1(LM6/x;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSampleRateUpdate(ZFLjava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 8
    .line 9
    invoke-static {p1}, LM6/x;->B1(LM6/x;)Landroid/widget/TextView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p3, p0, LM6/x$f;->a:LM6/x;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 25
    .line 26
    div-float/2addr p2, v1

    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p2, " kHz"

    .line 31
    .line 32
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p3, p2}, LM6/x;->C1(LM6/x;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, LM6/x$f;->a:LM6/x;

    .line 43
    .line 44
    invoke-static {p2, p1}, LM6/x;->w1(LM6/x;Z)Z

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LM6/x$f;->a:LM6/x;

    .line 48
    .line 49
    invoke-static {p1}, LM6/x;->U1(LM6/x;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
