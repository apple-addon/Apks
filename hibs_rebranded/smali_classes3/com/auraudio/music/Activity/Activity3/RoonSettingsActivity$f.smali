.class public Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/roon/util/RoonOutPutCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    return-void
.end method


# virtual methods
.method public notifyPosiiotn(I)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$d;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$d;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public outputStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->z3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->A3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->H3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public outputStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->z3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public updataCurrentPlayingMusicIcon([BILjava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p3, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$b;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$b;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;[BI)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$a;

    .line 35
    .line 36
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$a;-><init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lja/I;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->G3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/ImageView;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const p2, 0x7f08007a

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->B3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->C3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->D3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    div-int/lit8 p1, p4, 0x3c

    .line 29
    .line 30
    rem-int/lit8 p2, p4, 0x3c

    .line 31
    .line 32
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 33
    .line 34
    invoke-static {p3}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->E3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const/4 v0, 0x2

    .line 47
    new-array v0, v0, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    aput-object p1, v0, v1

    .line 51
    .line 52
    const/4 p1, 0x1

    .line 53
    aput-object p2, v0, p1

    .line 54
    .line 55
    const-string p1, "%d.%02d"

    .line 56
    .line 57
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->F3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/SeekBar;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1, p4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public updataPlaySeiingsInfomation(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->J3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->K3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string p3, "\u6253\u5f00"

    .line 19
    .line 20
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->K3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p3, "\u5173\u95ed"

    .line 31
    .line 32
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->L3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    const-string p1, "playing"

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 53
    .line 54
    const/4 p2, 0x1

    .line 55
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->M3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Z)Z

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 60
    .line 61
    const/4 p2, 0x0

    .line 62
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->M3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Z)Z

    .line 63
    .line 64
    .line 65
    :goto_1
    return-void
.end method

.method public updataStreamFomatInfomation(Ljava/lang/String;III)V
    .locals 0

    return-void
.end method
