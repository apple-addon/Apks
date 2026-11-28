.class public abstract Lcom/maxmpz/audioplayer/widgetpackcommon/В;
.super Lׅ/dg;
.source "_"


# static fields
.field public static final C:Lׅ/xf0;

.field public static final O:Z

.field public static o:Landroid/content/ComponentName;

.field public static о:Ljava/lang/String;


# instance fields
.field public A:Landroid/app/PendingIntent;

.field public H:Landroid/app/PendingIntent;

.field public K:Lׅ/x92;

.field public P:Landroid/app/PendingIntent;

.field public final X:[F

.field public p:Landroid/app/PendingIntent;

.field public x:I

.field public y:F

.field public О:Ljava/lang/String;

.field public Р:Landroid/app/PendingIntent;

.field public р:Landroid/app/PendingIntent;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    sput-boolean v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 12
    .line 13
    new-instance v0, Lׅ/xf0;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-direct {v0, v1, v2}, Lׅ/xf0;-><init>(II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/appwidget/AppWidgetProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->X:[F

    .line 8
    .line 9
    const/high16 v0, 0x40000000    # 2.0f

    .line 10
    .line 11
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->y:F

    .line 12
    .line 13
    return-void
.end method

.method public static H(I)I
    .locals 1

    .line 1
    int-to-float p0, p0

    .line 2
    const/high16 v0, 0x40100000    # 2.25f

    .line 3
    .line 4
    mul-float p0, p0, v0

    .line 5
    .line 6
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static K(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const p0, 0x7f0205ec

    .line 5
    .line 6
    .line 7
    return p0

    .line 8
    :pswitch_0
    const p0, 0x7f0205ea

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :pswitch_1
    const p0, 0x7f0205e9

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :pswitch_2
    const p0, 0x7f0205e8

    .line 17
    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_3
    const p0, 0x7f0205e7

    .line 21
    .line 22
    .line 23
    return p0

    .line 24
    :pswitch_4
    const p0, 0x7f0205e6

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :pswitch_5
    const p0, 0x7f0205e4

    .line 29
    .line 30
    .line 31
    return p0

    .line 32
    :pswitch_6
    const p0, 0x7f0205e3

    .line 33
    .line 34
    .line 35
    return p0

    .line 36
    :pswitch_7
    const p0, 0x7f0205e2

    .line 37
    .line 38
    .line 39
    return p0

    .line 40
    :pswitch_8
    const p0, 0x7f0205e1

    .line 41
    .line 42
    .line 43
    return p0

    .line 44
    :pswitch_9
    const p0, 0x7f0205e0

    .line 45
    .line 46
    .line 47
    return p0

    .line 48
    :pswitch_a
    const p0, 0x7f0205df

    .line 49
    .line 50
    .line 51
    return p0

    .line 52
    :pswitch_b
    const p0, 0x7f0205de

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :pswitch_c
    const p0, 0x7f0205eb

    .line 57
    .line 58
    .line 59
    return p0

    .line 60
    :pswitch_d
    const p0, 0x7f0205e5

    .line 61
    .line 62
    .line 63
    return p0

    .line 64
    :pswitch_e
    const p0, 0x7f0205dd

    .line 65
    .line 66
    .line 67
    return p0

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0, p0}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p0
.end method

.method public static f(Lׅ/v92;III)I
    .locals 1

    .line 1
    iget-object p0, p0, Lׅ/v92;->у:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-ne v0, p0, :cond_1

    .line 15
    .line 16
    :goto_0
    return p1

    .line 17
    :cond_1
    if-le v0, p0, :cond_2

    .line 18
    .line 19
    return p2

    .line 20
    :cond_2
    return p3
.end method

.method public static h(ILׅ/s92;Landroid/widget/RemoteViews;Z)V
    .locals 6

    .line 1
    iget v0, p1, Lׅ/s92;->x:I

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p1, Lׅ/s92;->x:I

    .line 8
    .line 9
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p1, Lׅ/s92;->x:I

    .line 14
    .line 15
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, p1, Lׅ/s92;->x:I

    .line 20
    .line 21
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const-string v4, "setAlpha"

    .line 26
    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v5, 0x1f

    .line 32
    .line 33
    if-lt p3, v5, :cond_1

    .line 34
    .line 35
    iget p1, p1, Lׅ/s92;->y:I

    .line 36
    .line 37
    const-string p3, "setBackgroundTintList"

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p2, p0, p3, p1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-static {v1, v2, v3}, Landroid/graphics/Color;->rgb(III)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p2, p0, p3, p1}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    int-to-float p1, v0

    .line 57
    const/high16 p3, 0x437f0000    # 255.0f

    .line 58
    .line 59
    div-float/2addr p1, p3

    .line 60
    invoke-virtual {p2, p0, v4, p1}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    const-string p1, "setColorFilter"

    .line 65
    .line 66
    invoke-static {v1, v2, v3}, Landroid/graphics/Color;->rgb(III)I

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    invoke-virtual {p2, p0, p1, p3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, p0, v4, v0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static k(Lׅ/v92;Lׅ/s92;)Z
    .locals 1

    .line 1
    iget p1, p1, Lׅ/s92;->A:I

    .line 2
    .line 3
    and-int/lit16 p1, p1, 0x2000

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, Lׅ/v92;->у:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    return p1
.end method

.method public static o(Z)Landroid/os/Bundle;
    .locals 2

    .line 1
    invoke-static {}, Lׅ/h0;->A()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1a

    .line 10
    .line 11
    if-lt p0, v1, :cond_1

    .line 12
    .line 13
    invoke-static {}, Landroid/app/ActivityOptions;->makeBasic()Landroid/app/ActivityOptions;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p0, v1}, Landroid/app/ActivityOptions;->setLaunchDisplayId(I)Landroid/app/ActivityOptions;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-object p0

    .line 32
    :cond_1
    return-object v0
.end method

.method public static p(I)Lׅ/cg;
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0, p0}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lׅ/cg;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lׅ/cg;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput p0, v1, Lׅ/cg;->B:I

    .line 18
    .line 19
    invoke-virtual {v0, p0, v1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v0

    .line 26
    return-object v1

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p0
.end method

.method public static y()V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Lׅ/xf0;->clear()V

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v1

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v1
.end method

.method public static Н(IZ)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/16 p1, 0x10

    .line 4
    .line 5
    if-ne p0, p1, :cond_0

    .line 6
    .line 7
    const/16 p0, 0x2800

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    const/16 p1, 0xa

    .line 11
    .line 12
    if-gt p0, p1, :cond_1

    .line 13
    .line 14
    mul-int/lit8 p0, p0, 0x4

    .line 15
    .line 16
    return p0

    .line 17
    :cond_1
    sub-int/2addr p0, p1

    .line 18
    mul-int/lit8 p0, p0, 0x8

    .line 19
    .line 20
    add-int/lit8 p0, p0, 0x28

    .line 21
    .line 22
    return p0
.end method

.method public static О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/content/ComponentName;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "com.maxmpz.audioplayer.player.PowerampAPIReceiver"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    invoke-static {p0, p1, p2, p3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    new-instance v0, Landroid/content/ComponentName;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "com.maxmpz.audioplayer.player.PlayerService"

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 50
    .line 51
    :cond_2
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o:Landroid/content/ComponentName;

    .line 52
    .line 53
    invoke-virtual {p2, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    invoke-static {p0, p1, p2, p3}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static Р(I)I
    .locals 1

    .line 1
    int-to-float p0, p0

    .line 2
    const/high16 v0, 0x3fa00000    # 1.25f

    .line 3
    .line 4
    mul-float p0, p0, v0

    .line 5
    .line 6
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static Х(Landroid/content/Context;Landroid/widget/RemoteViews;Z)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.maxmpz.audioplayer.ACTION_SHOW_CURRENT"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/high16 v1, 0x20000000

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v2, 0x1f

    .line 17
    .line 18
    if-lt v1, v2, :cond_0

    .line 19
    .line 20
    const/high16 v1, 0x4000000

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    const/high16 v2, 0x8000000

    .line 25
    .line 26
    or-int/2addr v1, v2

    .line 27
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o(Z)Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {p0, p2, v0, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const p2, 0x7f0d0335

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2, p0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public A(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p3, p4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->X(Lׅ/s92;Landroid/widget/RemoteViews;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0522

    .line 5
    .line 6
    .line 7
    invoke-virtual {p4, p1}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p2, Lׅ/v92;->B:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    iget p3, p3, Lׅ/s92;->A:I

    .line 17
    .line 18
    and-int/lit8 p3, p3, 0x10

    .line 19
    .line 20
    if-eqz p3, :cond_0

    .line 21
    .line 22
    iget p3, p2, Lׅ/v92;->X:I

    .line 23
    .line 24
    iget p2, p2, Lׅ/v92;->x:I

    .line 25
    .line 26
    if-ltz p3, :cond_0

    .line 27
    .line 28
    if-lez p2, :cond_0

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    add-int/lit8 p3, p3, 0x1

    .line 36
    .line 37
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p3, "/"

    .line 41
    .line 42
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const p3, 0x7f0d026b

    .line 53
    .line 54
    .line 55
    invoke-virtual {p5, p3, p2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4, p1, p5}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
.end method

.method public final declared-synchronized B(Landroid/content/Context;)Lׅ/x92;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->K:Lׅ/x92;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lׅ/x92;

    .line 7
    .line 8
    invoke-direct {v0, p1, p0}, Lׅ/x92;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/widgetpackcommon/В;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->K:Lׅ/x92;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit p0

    .line 17
    return-object v0

    .line 18
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method public abstract C(Lׅ/s92;)I
.end method

.method public O(Landroid/content/Context;)Landroid/content/Context;
    .locals 0

    .line 1
    return-object p1
.end method

.method public abstract P(ILandroid/content/res/Resources;)I
.end method

.method public X(Lׅ/s92;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    iget p1, p1, Lׅ/s92;->A:I

    .line 2
    .line 3
    and-int/lit8 p1, p1, 0x10

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    const v0, 0x7f0d033d

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2, v0, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public a(Landroid/content/SharedPreferences$Editor;I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, "colors"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, "color_reses"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 39
    .line 40
    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v1, "flags"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 59
    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, "style_bits"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 79
    .line 80
    .line 81
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 82
    .line 83
    monitor-enter v0

    .line 84
    :try_start_0
    invoke-virtual {v0, p2}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string p2, "font_family"

    .line 97
    .line 98
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :catchall_0
    move-exception p1

    .line 110
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    throw p1
.end method

.method public final b(Landroid/content/Context;Landroid/content/SharedPreferences;[ILׅ/v92;)Lׅ/v92;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->р()Lׅ/y3;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    new-instance v1, Lׅ/sc;

    .line 9
    .line 10
    invoke-direct {v1, p1, p0}, Lׅ/sc;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/widgetpackcommon/В;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3, v1}, Lׅ/y3;->A(Lׅ/sc;)[I

    .line 14
    .line 15
    .line 16
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    const-string p2, "BaseCommonWidgetProvider"

    .line 20
    .line 21
    const-string p3, "Unable to enumerate widget IDs"

    .line 22
    .line 23
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_0
    :goto_0
    iget-object v1, p0, Lׅ/dg;->B:Landroid/appwidget/AppWidgetManager;

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Lׅ/dg;->B:Landroid/appwidget/AppWidgetManager;

    .line 36
    .line 37
    :cond_1
    array-length v2, p3

    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    :try_start_1
    array-length v0, p3

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_1
    if-ge v2, v0, :cond_4

    .line 44
    .line 45
    aget v3, p3, v2

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    invoke-static {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->p(I)Lׅ/cg;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    monitor-enter v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 55
    :try_start_2
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O(Landroid/content/Context;)Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {p0, v5, p2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->c(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/s92;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {p0, v5, p4, v6, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->m(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Lׅ/cg;)Landroid/widget/RemoteViews;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    :try_start_3
    invoke-virtual {v1, v3, v5}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 69
    .line 70
    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_1
    move-exception p1

    .line 75
    goto :goto_3

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    :try_start_4
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 78
    :try_start_5
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 79
    :cond_4
    :goto_2
    return-object p4

    .line 80
    :goto_3
    const-string p2, "BaseWidgetProvider"

    .line 81
    .line 82
    const-string p3, ""

    .line 83
    .line 84
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 85
    .line 86
    .line 87
    return-object p4
.end method

.method public final c(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/s92;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->с()Lׅ/s92;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, v1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const v5, 0x7f0d0353

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iput-object v4, v1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О:Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    iget-object v4, v1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О:Ljava/lang/String;

    .line 29
    .line 30
    const-string v5, ""

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    move-object v7, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object v7, v5

    .line 37
    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, "aa_corner_radius"

    .line 46
    .line 47
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const/4 v12, 0x0

    .line 55
    invoke-interface {v0, v4, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    iput v4, v3, Lׅ/s92;->C:I

    .line 60
    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v6, "padding_hor"

    .line 70
    .line 71
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-interface {v0, v4, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    iput v4, v3, Lׅ/s92;->С:F

    .line 84
    .line 85
    new-instance v4, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v8, "padding_ver"

    .line 94
    .line 95
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-interface {v0, v4, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    iput v4, v3, Lׅ/s92;->c:F

    .line 107
    .line 108
    new-instance v4, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v8, "padding_ver2"

    .line 117
    .line 118
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-interface {v0, v4, v6}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    iput v4, v3, Lׅ/s92;->с:F

    .line 130
    .line 131
    new-instance v4, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v6, "flags"

    .line 140
    .line 141
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    const/4 v13, -0x1

    .line 149
    invoke-interface {v0, v4, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    iput v4, v3, Lׅ/s92;->A:I

    .line 154
    .line 155
    new-instance v4, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v6, "colors"

    .line 164
    .line 165
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    new-instance v6, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v8, "color_reses"

    .line 185
    .line 186
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-interface {v0, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    const/4 v8, 0x1

    .line 202
    new-array v10, v8, [I

    .line 203
    .line 204
    invoke-static {v4}, Lׅ/s92;->y(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    invoke-static {v5}, Lׅ/s92;->y(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    const/4 v9, 0x0

    .line 213
    const v11, 0x7f0a02f7

    .line 214
    .line 215
    .line 216
    invoke-static/range {v6 .. v11}, Lׅ/s92;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    move-object v14, v8

    .line 221
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 222
    .line 223
    .line 224
    move-result v11

    .line 225
    move-object v8, v4

    .line 226
    invoke-static/range {v6 .. v11}, Lׅ/s92;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    move-object v15, v8

    .line 231
    iput v4, v3, Lׅ/s92;->x:I

    .line 232
    .line 233
    if-eqz v4, :cond_2

    .line 234
    .line 235
    aget v4, v10, v12

    .line 236
    .line 237
    iput v4, v3, Lׅ/s92;->y:I

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_2
    iput v5, v3, Lׅ/s92;->x:I

    .line 241
    .line 242
    :goto_1
    const/4 v9, 0x1

    .line 243
    const v11, 0x7f0a02fa

    .line 244
    .line 245
    .line 246
    move-object v8, v14

    .line 247
    invoke-static/range {v6 .. v11}, Lׅ/s92;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    invoke-static {v4}, Landroid/graphics/Color;->alpha(I)I

    .line 252
    .line 253
    .line 254
    move-result v11

    .line 255
    move-object v8, v15

    .line 256
    invoke-static/range {v6 .. v11}, Lׅ/s92;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    iput v5, v3, Lׅ/s92;->K:I

    .line 261
    .line 262
    if-eqz v5, :cond_3

    .line 263
    .line 264
    aget v4, v10, v12

    .line 265
    .line 266
    iput v4, v3, Lׅ/s92;->H:I

    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_3
    iput v4, v3, Lׅ/s92;->K:I

    .line 270
    .line 271
    :goto_2
    const/4 v9, 0x2

    .line 272
    const v11, 0x7f0a02f8

    .line 273
    .line 274
    .line 275
    move-object v8, v14

    .line 276
    invoke-static/range {v6 .. v11}, Lׅ/s92;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    invoke-static {v4}, Landroid/graphics/Color;->alpha(I)I

    .line 281
    .line 282
    .line 283
    move-result v11

    .line 284
    move-object v8, v15

    .line 285
    invoke-static/range {v6 .. v11}, Lׅ/s92;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    iput v5, v3, Lׅ/s92;->Р:I

    .line 290
    .line 291
    if-eqz v5, :cond_4

    .line 292
    .line 293
    aget v4, v10, v12

    .line 294
    .line 295
    iput v4, v3, Lׅ/s92;->P:I

    .line 296
    .line 297
    goto :goto_3

    .line 298
    :cond_4
    iput v4, v3, Lׅ/s92;->Р:I

    .line 299
    .line 300
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    const-string v5, "style_bits"

    .line 309
    .line 310
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    invoke-interface {v0, v4, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    new-instance v5, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v7, "style_bits2"

    .line 330
    .line 331
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    invoke-interface {v0, v5, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    and-int/lit8 v7, v4, 0xf

    .line 343
    .line 344
    iput v7, v3, Lׅ/s92;->X:I

    .line 345
    .line 346
    shr-int/lit8 v7, v4, 0x4

    .line 347
    .line 348
    and-int/lit8 v7, v7, 0xf

    .line 349
    .line 350
    iput v7, v3, Lׅ/s92;->O:I

    .line 351
    .line 352
    shr-int/lit8 v7, v4, 0x8

    .line 353
    .line 354
    and-int/lit8 v7, v7, 0xf

    .line 355
    .line 356
    iput v7, v3, Lׅ/s92;->о:I

    .line 357
    .line 358
    shr-int/lit8 v7, v4, 0xc

    .line 359
    .line 360
    and-int/lit8 v7, v7, 0xf

    .line 361
    .line 362
    iput v7, v3, Lׅ/s92;->О:I

    .line 363
    .line 364
    shr-int/lit8 v7, v4, 0x10

    .line 365
    .line 366
    and-int/lit16 v7, v7, 0xff

    .line 367
    .line 368
    iput v7, v3, Lׅ/s92;->р:I

    .line 369
    .line 370
    shr-int/lit8 v4, v4, 0x18

    .line 371
    .line 372
    and-int/lit16 v4, v4, 0xff

    .line 373
    .line 374
    iput v4, v3, Lׅ/s92;->p:I

    .line 375
    .line 376
    and-int/lit8 v4, v5, 0x3f

    .line 377
    .line 378
    iput v4, v3, Lׅ/s92;->o:I

    .line 379
    .line 380
    shr-int/lit8 v4, v5, 0x8

    .line 381
    .line 382
    and-int/lit8 v4, v4, 0x3

    .line 383
    .line 384
    iput v4, v3, Lׅ/s92;->a:I

    .line 385
    .line 386
    new-instance v4, Ljava/lang/StringBuilder;

    .line 387
    .line 388
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    const-string v5, "font_family"

    .line 395
    .line 396
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    invoke-interface {v0, v4, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    if-ltz v4, :cond_5

    .line 408
    .line 409
    iput v4, v3, Lׅ/s92;->О:I

    .line 410
    .line 411
    :cond_5
    iget v4, v3, Lׅ/s92;->A:I

    .line 412
    .line 413
    if-ne v4, v13, :cond_6

    .line 414
    .line 415
    move-object/from16 v4, p1

    .line 416
    .line 417
    invoke-virtual {v3, v4, v0, v2}, Lׅ/s92;->Х(Landroid/content/Context;Landroid/content/SharedPreferences;I)V

    .line 418
    .line 419
    .line 420
    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    const-string v5, "theme"

    .line 429
    .line 430
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    invoke-interface {v0, v4, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    iput v4, v3, Lׅ/s92;->b:I

    .line 442
    .line 443
    new-instance v4, Ljava/lang/StringBuilder;

    .line 444
    .line 445
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    const-string v5, "button_color"

    .line 452
    .line 453
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    const/high16 v5, -0x1000000

    .line 461
    .line 462
    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    iput v4, v3, Lׅ/s92;->d:I

    .line 467
    .line 468
    if-nez v4, :cond_7

    .line 469
    .line 470
    iput v5, v3, Lׅ/s92;->d:I

    .line 471
    .line 472
    :cond_7
    new-instance v4, Ljava/lang/StringBuilder;

    .line 473
    .line 474
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    const-string v2, "button_color_res"

    .line 481
    .line 482
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-interface {v0, v2, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    iput v0, v3, Lׅ/s92;->e:I

    .line 494
    .line 495
    if-eqz v0, :cond_8

    .line 496
    .line 497
    :try_start_0
    invoke-virtual {v6, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    iput v0, v3, Lׅ/s92;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 502
    .line 503
    return-object v3

    .line 504
    :catchall_0
    move-exception v0

    .line 505
    new-instance v2, Ljava/lang/StringBuilder;

    .line 506
    .line 507
    const-string v4, "button_color_res="

    .line 508
    .line 509
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    iget v4, v3, Lׅ/s92;->e:I

    .line 513
    .line 514
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    const-string v4, "WidgetStyle"

    .line 526
    .line 527
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 528
    .line 529
    .line 530
    :cond_8
    return-object v3
.end method

.method public final e()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->р()Lׅ/y3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, v0, Lׅ/y3;->A:I

    .line 7
    .line 8
    add-int/lit8 v1, v1, 0x1

    .line 9
    .line 10
    iput v1, v0, Lׅ/y3;->A:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, v0, Lׅ/y3;->X:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v1
.end method

.method public abstract g(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)V
.end method

.method public abstract i(Lׅ/s92;Landroid/widget/RemoteViews;)V
.end method

.method public abstract j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I
.end method

.method public l(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;ILׅ/cg;II)Landroid/widget/RemoteViews;
    .locals 16

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    move/from16 v5, p7

    .line 12
    .line 13
    move/from16 v6, p8

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const-string v8, "BaseCommonWidgetProvider"

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    const-string v0, "updateAlbumArt flipperFrameId==0"

    .line 21
    .line 22
    invoke-static {v8, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v7

    .line 26
    :cond_0
    if-nez v5, :cond_1

    .line 27
    .line 28
    const-string v0, "updateAlbumArt aaLayout==0"

    .line 29
    .line 30
    invoke-static {v8, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object v7

    .line 34
    :cond_1
    sget-object v9, Lׅ/q20;->n0:Lׅ/mt1;

    .line 35
    .line 36
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 37
    .line 38
    const/4 v10, 0x1

    .line 39
    const/4 v11, 0x0

    .line 40
    if-nez v9, :cond_3

    .line 41
    .line 42
    :cond_2
    :goto_0
    const/4 v9, 0x1

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    iget-boolean v9, v0, Lׅ/v92;->р:Z

    .line 45
    .line 46
    if-nez v9, :cond_2

    .line 47
    .line 48
    iget-wide v12, v4, Lׅ/cg;->В:J

    .line 49
    .line 50
    iget-wide v14, v0, Lׅ/v92;->К:J

    .line 51
    .line 52
    cmp-long v9, v12, v14

    .line 53
    .line 54
    if-eqz v9, :cond_2

    .line 55
    .line 56
    iget-boolean v9, v0, Lׅ/v92;->B:Z

    .line 57
    .line 58
    if-eqz v9, :cond_4

    .line 59
    .line 60
    iget v9, v0, Lׅ/v92;->y:I

    .line 61
    .line 62
    and-int/lit8 v9, v9, 0x40

    .line 63
    .line 64
    if-eqz v9, :cond_4

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    const/4 v9, 0x0

    .line 68
    :goto_1
    iget-wide v12, v0, Lׅ/v92;->К:J

    .line 69
    .line 70
    iput-wide v12, v4, Lׅ/cg;->В:J

    .line 71
    .line 72
    invoke-virtual/range {p4 .. p5}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 73
    .line 74
    .line 75
    iget-object v0, v0, Lׅ/v92;->у:Landroid/graphics/Bitmap;

    .line 76
    .line 77
    const-string v4, "setAlpha"

    .line 78
    .line 79
    const v12, 0x7f0d01de

    .line 80
    .line 81
    .line 82
    const-string v13, ""

    .line 83
    .line 84
    const/4 v14, 0x4

    .line 85
    if-eqz v9, :cond_a

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    if-lt v9, v10, :cond_8

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-lt v9, v10, :cond_8

    .line 100
    .line 101
    new-instance v9, Landroid/widget/RemoteViews;

    .line 102
    .line 103
    sget-object v10, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 104
    .line 105
    invoke-direct {v9, v10, v5}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 109
    .line 110
    .line 111
    :try_start_0
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-lez v5, :cond_5

    .line 116
    .line 117
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-gtz v5, :cond_6

    .line 122
    .line 123
    :cond_5
    move-object v0, v7

    .line 124
    :cond_6
    invoke-virtual {v9, v12, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 125
    .line 126
    .line 127
    iget v0, v1, Lׅ/s92;->p:I

    .line 128
    .line 129
    invoke-virtual {v9, v12, v4, v0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v3, v9}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 133
    .line 134
    .line 135
    if-eqz v6, :cond_7

    .line 136
    .line 137
    invoke-virtual {v2, v6, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    .line 139
    .line 140
    return-object v9

    .line 141
    :catch_0
    move-exception v0

    .line 142
    goto :goto_2

    .line 143
    :cond_7
    return-object v9

    .line 144
    :goto_2
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 145
    .line 146
    .line 147
    :cond_8
    if-eqz v6, :cond_9

    .line 148
    .line 149
    invoke-virtual {v2, v6, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 150
    .line 151
    .line 152
    :cond_9
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 153
    .line 154
    .line 155
    return-object v7

    .line 156
    :cond_a
    if-eqz v0, :cond_e

    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    if-lt v9, v10, :cond_e

    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    if-lt v9, v10, :cond_e

    .line 169
    .line 170
    new-instance v9, Landroid/widget/RemoteViews;

    .line 171
    .line 172
    sget-object v10, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о()I

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    invoke-direct {v9, v10, v15}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    new-instance v10, Landroid/widget/RemoteViews;

    .line 182
    .line 183
    sget-object v15, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 184
    .line 185
    invoke-direct {v10, v15, v5}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 186
    .line 187
    .line 188
    const v5, 0x7f0d0357

    .line 189
    .line 190
    .line 191
    invoke-virtual {v9, v5, v10}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 195
    .line 196
    .line 197
    :try_start_1
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-lez v5, :cond_b

    .line 202
    .line 203
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-gtz v5, :cond_c

    .line 208
    .line 209
    :cond_b
    move-object v0, v7

    .line 210
    :cond_c
    invoke-virtual {v10, v12, v0}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 211
    .line 212
    .line 213
    iget v0, v1, Lׅ/s92;->p:I

    .line 214
    .line 215
    invoke-virtual {v10, v12, v4, v0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2, v3, v9}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 219
    .line 220
    .line 221
    if-eqz v6, :cond_d

    .line 222
    .line 223
    invoke-virtual {v2, v6, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 224
    .line 225
    .line 226
    return-object v10

    .line 227
    :catch_1
    move-exception v0

    .line 228
    goto :goto_3

    .line 229
    :cond_d
    return-object v10

    .line 230
    :goto_3
    invoke-static {v8, v13, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 231
    .line 232
    .line 233
    :cond_e
    if-eqz v6, :cond_f

    .line 234
    .line 235
    invoke-virtual {v2, v6, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 236
    .line 237
    .line 238
    :cond_f
    invoke-virtual {v2, v3, v14}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 239
    .line 240
    .line 241
    return-object v7
.end method

.method public final m(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Lׅ/cg;)Landroid/widget/RemoteViews;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v6, p4

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->С()Z

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    sget-object v4, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v4, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sput-object v4, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C(Lׅ/s92;)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    new-instance v5, Landroid/widget/RemoteViews;

    .line 30
    .line 31
    sget-object v7, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {v5, v7, v4}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    iget v4, v3, Lׅ/s92;->A:I

    .line 37
    .line 38
    const/4 v7, 0x2

    .line 39
    and-int/2addr v4, v7

    .line 40
    const-string v15, "com.maxmpz.audioplayer.API_COMMAND"

    .line 41
    .line 42
    const/high16 v16, 0x8000000

    .line 43
    .line 44
    const-string v12, "cmd"

    .line 45
    .line 46
    const-string v13, "src"

    .line 47
    .line 48
    const-string v7, "BaseCommonWidgetProvider"

    .line 49
    .line 50
    const v8, 0x7f0d0346

    .line 51
    .line 52
    .line 53
    const v14, 0x7f0d0343

    .line 54
    .line 55
    .line 56
    const/4 v11, 0x0

    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    iget v4, v3, Lׅ/s92;->Р:I

    .line 60
    .line 61
    invoke-static {v4}, Landroid/graphics/Color;->alpha(I)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-lez v4, :cond_5

    .line 66
    .line 67
    invoke-virtual {v5, v8, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5, v14, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 71
    .line 72
    .line 73
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->H:Landroid/app/PendingIntent;

    .line 74
    .line 75
    if-nez v4, :cond_2

    .line 76
    .line 77
    new-instance v4, Landroid/content/Intent;

    .line 78
    .line 79
    invoke-direct {v4, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 v11, 0x6

    .line 83
    invoke-virtual {v4, v12, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v4, v13, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    const/16 v10, 0x1f

    .line 94
    .line 95
    if-lt v11, v10, :cond_1

    .line 96
    .line 97
    const/high16 v10, 0x4000000

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_1
    const/4 v10, 0x0

    .line 101
    :goto_0
    or-int v10, v10, v16

    .line 102
    .line 103
    const/4 v11, 0x1

    .line 104
    invoke-static {v1, v11, v4, v10}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    iput-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->H:Landroid/app/PendingIntent;

    .line 109
    .line 110
    :cond_2
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->H:Landroid/app/PendingIntent;

    .line 111
    .line 112
    invoke-virtual {v5, v8, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 113
    .line 114
    .line 115
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 116
    .line 117
    if-nez v4, :cond_4

    .line 118
    .line 119
    new-instance v4, Landroid/content/Intent;

    .line 120
    .line 121
    invoke-direct {v4, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const/4 v10, 0x7

    .line 125
    invoke-virtual {v4, v12, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v4, v13, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 134
    .line 135
    const/16 v11, 0x1f

    .line 136
    .line 137
    if-lt v10, v11, :cond_3

    .line 138
    .line 139
    const/high16 v10, 0x4000000

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_3
    const/4 v10, 0x0

    .line 143
    :goto_1
    or-int v10, v10, v16

    .line 144
    .line 145
    const/4 v11, 0x3

    .line 146
    invoke-static {v1, v11, v4, v10}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    iput-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 151
    .line 152
    :cond_4
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 153
    .line 154
    invoke-virtual {v5, v14, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_5
    const/16 v4, 0x8

    .line 159
    .line 160
    invoke-virtual {v5, v8, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v5, v14, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 164
    .line 165
    .line 166
    :goto_2
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 167
    .line 168
    if-nez v4, :cond_7

    .line 169
    .line 170
    new-instance v4, Landroid/content/Intent;

    .line 171
    .line 172
    invoke-direct {v4, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const/4 v11, 0x1

    .line 176
    invoke-virtual {v4, v12, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-virtual {v4, v13, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 185
    .line 186
    const/16 v11, 0x1f

    .line 187
    .line 188
    if-lt v10, v11, :cond_6

    .line 189
    .line 190
    const/high16 v10, 0x4000000

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    const/4 v10, 0x0

    .line 194
    :goto_3
    or-int v10, v10, v16

    .line 195
    .line 196
    const/4 v11, 0x2

    .line 197
    invoke-static {v1, v11, v4, v10}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    iput-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 202
    .line 203
    :cond_7
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 204
    .line 205
    const v10, 0x7f0d02cb

    .line 206
    .line 207
    .line 208
    invoke-virtual {v5, v10, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 209
    .line 210
    .line 211
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 212
    .line 213
    const/4 v11, 0x4

    .line 214
    if-nez v4, :cond_9

    .line 215
    .line 216
    new-instance v4, Landroid/content/Intent;

    .line 217
    .line 218
    invoke-direct {v4, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v4, v12, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    invoke-virtual {v4, v13, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 230
    .line 231
    const/16 v8, 0x1f

    .line 232
    .line 233
    if-lt v10, v8, :cond_8

    .line 234
    .line 235
    const/high16 v8, 0x4000000

    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_8
    const/4 v8, 0x0

    .line 239
    :goto_4
    or-int v8, v8, v16

    .line 240
    .line 241
    invoke-static {v1, v11, v4, v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    iput-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 246
    .line 247
    :cond_9
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 248
    .line 249
    const v8, 0x7f0d0345

    .line 250
    .line 251
    .line 252
    invoke-virtual {v5, v8, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 253
    .line 254
    .line 255
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 256
    .line 257
    if-nez v4, :cond_b

    .line 258
    .line 259
    new-instance v4, Landroid/content/Intent;

    .line 260
    .line 261
    invoke-direct {v4, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    const/4 v10, 0x5

    .line 265
    invoke-virtual {v4, v12, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v4, v13, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    const/16 v19, 0x4

    .line 274
    .line 275
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 276
    .line 277
    const/16 v8, 0x1f

    .line 278
    .line 279
    if-lt v11, v8, :cond_a

    .line 280
    .line 281
    const/high16 v8, 0x4000000

    .line 282
    .line 283
    goto :goto_5

    .line 284
    :cond_a
    const/4 v8, 0x0

    .line 285
    :goto_5
    or-int v8, v8, v16

    .line 286
    .line 287
    invoke-static {v1, v10, v4, v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    iput-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_b
    const/16 v19, 0x4

    .line 295
    .line 296
    :goto_6
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 297
    .line 298
    const v8, 0x7f0d0344

    .line 299
    .line 300
    .line 301
    invoke-virtual {v5, v8, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 302
    .line 303
    .line 304
    new-instance v4, Landroid/content/Intent;

    .line 305
    .line 306
    const-string v10, "android.appwidget.action.APPWIDGET_CONFIGURE"

    .line 307
    .line 308
    invoke-direct {v4, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->К()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    invoke-virtual {v11}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v11

    .line 323
    invoke-virtual {v4, v10, v11}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    const-string v10, "appWidgetId"

    .line 328
    .line 329
    iget v11, v6, Lׅ/cg;->B:I

    .line 330
    .line 331
    invoke-virtual {v4, v10, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    const-string v10, "redirect"

    .line 336
    .line 337
    const/4 v11, 0x1

    .line 338
    invoke-virtual {v4, v10, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    if-eqz v9, :cond_c

    .line 343
    .line 344
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 345
    .line 346
    const/16 v11, 0x1d

    .line 347
    .line 348
    if-lt v10, v11, :cond_c

    .line 349
    .line 350
    const-string v10, "poweramp.widget.cover"

    .line 351
    .line 352
    invoke-virtual {v4, v10}, Landroid/content/Intent;->setIdentifier(Ljava/lang/String;)Landroid/content/Intent;

    .line 353
    .line 354
    .line 355
    :cond_c
    iget v10, v6, Lׅ/cg;->B:I

    .line 356
    .line 357
    add-int/lit16 v10, v10, 0x3e8

    .line 358
    .line 359
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 360
    .line 361
    const/16 v8, 0x1f

    .line 362
    .line 363
    if-lt v11, v8, :cond_d

    .line 364
    .line 365
    const/high16 v18, 0x4000000

    .line 366
    .line 367
    goto :goto_7

    .line 368
    :cond_d
    const/16 v18, 0x0

    .line 369
    .line 370
    :goto_7
    or-int v14, v18, v16

    .line 371
    .line 372
    invoke-static {v9}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o(Z)Landroid/os/Bundle;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    invoke-static {v1, v10, v4, v14, v8}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    const v8, 0x7f0d0347

    .line 381
    .line 382
    .line 383
    invoke-virtual {v5, v8, v4}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 384
    .line 385
    .line 386
    if-eqz v9, :cond_e

    .line 387
    .line 388
    const/16 v10, 0x1f

    .line 389
    .line 390
    if-lt v11, v10, :cond_e

    .line 391
    .line 392
    const/high16 v4, 0x42400000    # 48.0f

    .line 393
    .line 394
    const/4 v10, 0x1

    .line 395
    invoke-virtual {v5, v8, v4, v10}, Landroid/widget/RemoteViews;->setViewLayoutWidth(IFI)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v5, v8, v4, v10}, Landroid/widget/RemoteViews;->setViewLayoutHeight(IFI)V

    .line 399
    .line 400
    .line 401
    :cond_e
    iget v4, v3, Lׅ/s92;->Р:I

    .line 402
    .line 403
    invoke-static {v4}, Landroid/graphics/Color;->alpha(I)I

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    iget v8, v3, Lׅ/s92;->Р:I

    .line 408
    .line 409
    const/high16 v10, -0x1000000

    .line 410
    .line 411
    or-int/2addr v8, v10

    .line 412
    if-lez v4, :cond_15

    .line 413
    .line 414
    sget-boolean v23, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 415
    .line 416
    if-eqz v23, :cond_f

    .line 417
    .line 418
    iget v10, v3, Lׅ/s92;->P:I

    .line 419
    .line 420
    if-nez v10, :cond_f

    .line 421
    .line 422
    invoke-static {v8}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 423
    .line 424
    .line 425
    move-result-object v10

    .line 426
    goto :goto_8

    .line 427
    :cond_f
    const/4 v10, 0x0

    .line 428
    :goto_8
    iget v14, v3, Lׅ/s92;->A:I

    .line 429
    .line 430
    const/16 v17, 0x2

    .line 431
    .line 432
    and-int/lit8 v14, v14, 0x2

    .line 433
    .line 434
    const-string v6, "setAlpha"

    .line 435
    .line 436
    move/from16 v24, v9

    .line 437
    .line 438
    const-string v9, "setColorFilter"

    .line 439
    .line 440
    move/from16 v25, v14

    .line 441
    .line 442
    const-string v14, "setImageTintList"

    .line 443
    .line 444
    if-nez v25, :cond_12

    .line 445
    .line 446
    if-eqz v23, :cond_11

    .line 447
    .line 448
    move/from16 v25, v11

    .line 449
    .line 450
    iget v11, v3, Lׅ/s92;->P:I

    .line 451
    .line 452
    if-eqz v11, :cond_10

    .line 453
    .line 454
    move-object/from16 v26, v7

    .line 455
    .line 456
    const v7, 0x7f0d0343

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5, v7, v14, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 460
    .line 461
    .line 462
    iget v11, v3, Lׅ/s92;->P:I

    .line 463
    .line 464
    const v7, 0x7f0d0346

    .line 465
    .line 466
    .line 467
    invoke-virtual {v5, v7, v14, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 468
    .line 469
    .line 470
    const v11, 0x7f0d0343

    .line 471
    .line 472
    .line 473
    goto :goto_9

    .line 474
    :cond_10
    move-object/from16 v26, v7

    .line 475
    .line 476
    const v7, 0x7f0d0346

    .line 477
    .line 478
    .line 479
    const v11, 0x7f0d0343

    .line 480
    .line 481
    .line 482
    invoke-virtual {v5, v11, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v5, v7, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 486
    .line 487
    .line 488
    goto :goto_9

    .line 489
    :cond_11
    move-object/from16 v26, v7

    .line 490
    .line 491
    move/from16 v25, v11

    .line 492
    .line 493
    const v7, 0x7f0d0346

    .line 494
    .line 495
    .line 496
    const v11, 0x7f0d0343

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v7, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v5, v11, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 503
    .line 504
    .line 505
    :goto_9
    invoke-virtual {v5, v7, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v5, v11, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 509
    .line 510
    .line 511
    goto :goto_a

    .line 512
    :cond_12
    move-object/from16 v26, v7

    .line 513
    .line 514
    move/from16 v25, v11

    .line 515
    .line 516
    :goto_a
    if-eqz v23, :cond_14

    .line 517
    .line 518
    iget v7, v3, Lׅ/s92;->P:I

    .line 519
    .line 520
    if-eqz v7, :cond_13

    .line 521
    .line 522
    const v11, 0x7f0d0344

    .line 523
    .line 524
    .line 525
    invoke-virtual {v5, v11, v14, v7}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 526
    .line 527
    .line 528
    iget v7, v3, Lׅ/s92;->P:I

    .line 529
    .line 530
    const v8, 0x7f0d0345

    .line 531
    .line 532
    .line 533
    invoke-virtual {v5, v8, v14, v7}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 534
    .line 535
    .line 536
    iget v7, v3, Lׅ/s92;->P:I

    .line 537
    .line 538
    const v9, 0x7f0d02cb

    .line 539
    .line 540
    .line 541
    invoke-virtual {v5, v9, v14, v7}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 542
    .line 543
    .line 544
    iget v7, v3, Lׅ/s92;->P:I

    .line 545
    .line 546
    const v10, 0x7f0d033f

    .line 547
    .line 548
    .line 549
    invoke-virtual {v5, v10, v14, v7}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 550
    .line 551
    .line 552
    iget v7, v3, Lׅ/s92;->P:I

    .line 553
    .line 554
    const v9, 0x7f0d0341

    .line 555
    .line 556
    .line 557
    invoke-virtual {v5, v9, v14, v7}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 558
    .line 559
    .line 560
    :goto_b
    const v7, 0x7f0d0341

    .line 561
    .line 562
    .line 563
    const v10, 0x7f0d0345

    .line 564
    .line 565
    .line 566
    const v14, 0x7f0d02cb

    .line 567
    .line 568
    .line 569
    goto :goto_c

    .line 570
    :cond_13
    const v7, 0x7f0d033f

    .line 571
    .line 572
    .line 573
    const v8, 0x7f0d0345

    .line 574
    .line 575
    .line 576
    const v9, 0x7f0d0341

    .line 577
    .line 578
    .line 579
    const v11, 0x7f0d0344

    .line 580
    .line 581
    .line 582
    invoke-virtual {v5, v11, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v5, v8, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 586
    .line 587
    .line 588
    const v8, 0x7f0d02cb

    .line 589
    .line 590
    .line 591
    invoke-virtual {v5, v8, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v5, v7, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v5, v9, v14, v10}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 598
    .line 599
    .line 600
    goto :goto_b

    .line 601
    :cond_14
    const v7, 0x7f0d033f

    .line 602
    .line 603
    .line 604
    const v10, 0x7f0d0345

    .line 605
    .line 606
    .line 607
    const v11, 0x7f0d0344

    .line 608
    .line 609
    .line 610
    const v14, 0x7f0d02cb

    .line 611
    .line 612
    .line 613
    invoke-virtual {v5, v11, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v5, v10, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v5, v14, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v5, v7, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 623
    .line 624
    .line 625
    const v7, 0x7f0d0341

    .line 626
    .line 627
    .line 628
    invoke-virtual {v5, v7, v9, v8}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 629
    .line 630
    .line 631
    :goto_c
    invoke-virtual {v5, v11, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v5, v10, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v5, v14, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 638
    .line 639
    .line 640
    const v8, 0x7f0d033f

    .line 641
    .line 642
    .line 643
    invoke-virtual {v5, v8, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v5, v7, v6, v4}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 647
    .line 648
    .line 649
    const/4 v4, 0x0

    .line 650
    invoke-virtual {v5, v11, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v5, v10, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v5, v14, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 657
    .line 658
    .line 659
    goto :goto_d

    .line 660
    :cond_15
    move-object/from16 v26, v7

    .line 661
    .line 662
    move/from16 v24, v9

    .line 663
    .line 664
    move/from16 v25, v11

    .line 665
    .line 666
    const/16 v4, 0x8

    .line 667
    .line 668
    const v10, 0x7f0d0345

    .line 669
    .line 670
    .line 671
    const v11, 0x7f0d0344

    .line 672
    .line 673
    .line 674
    const v14, 0x7f0d02cb

    .line 675
    .line 676
    .line 677
    invoke-virtual {v5, v11, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v5, v10, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v5, v14, v4}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 684
    .line 685
    .line 686
    :goto_d
    iget v4, v3, Lׅ/s92;->K:I

    .line 687
    .line 688
    iget-object v6, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->X:[F

    .line 689
    .line 690
    invoke-static {v4, v6}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 691
    .line 692
    .line 693
    const/16 v17, 0x2

    .line 694
    .line 695
    aget v6, v6, v17

    .line 696
    .line 697
    const/high16 v7, 0x3f000000    # 0.5f

    .line 698
    .line 699
    cmpl-float v6, v6, v7

    .line 700
    .line 701
    if-ltz v6, :cond_16

    .line 702
    .line 703
    const/4 v6, 0x1

    .line 704
    goto :goto_e

    .line 705
    :cond_16
    const/4 v6, 0x0

    .line 706
    :goto_e
    iget v7, v3, Lׅ/s92;->О:I

    .line 707
    .line 708
    iget v8, v3, Lׅ/s92;->A:I

    .line 709
    .line 710
    and-int/lit16 v8, v8, 0x180

    .line 711
    .line 712
    shr-int/lit8 v8, v8, 0x2

    .line 713
    .line 714
    invoke-static {v7, v8, v6}, Lׅ/uy1;->х(IIZ)I

    .line 715
    .line 716
    .line 717
    move-result v7

    .line 718
    iget v8, v3, Lׅ/s92;->О:I

    .line 719
    .line 720
    iget v9, v3, Lׅ/s92;->A:I

    .line 721
    .line 722
    and-int/lit8 v9, v9, 0x60

    .line 723
    .line 724
    invoke-static {v8, v9, v6}, Lׅ/uy1;->х(IIZ)I

    .line 725
    .line 726
    .line 727
    move-result v6

    .line 728
    sget-object v8, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->о:Ljava/lang/String;

    .line 729
    .line 730
    iget v9, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->x:I

    .line 731
    .line 732
    const v10, 0x7f0d033b

    .line 733
    .line 734
    .line 735
    invoke-virtual {v5, v10}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 736
    .line 737
    .line 738
    iget v11, v3, Lׅ/s92;->A:I

    .line 739
    .line 740
    and-int/lit16 v14, v11, 0x400

    .line 741
    .line 742
    if-nez v14, :cond_17

    .line 743
    .line 744
    const/4 v14, 0x1

    .line 745
    goto :goto_f

    .line 746
    :cond_17
    const/4 v14, 0x0

    .line 747
    :goto_f
    and-int/lit16 v11, v11, 0x800

    .line 748
    .line 749
    if-nez v11, :cond_18

    .line 750
    .line 751
    const/4 v11, 0x1

    .line 752
    goto :goto_10

    .line 753
    :cond_18
    const/4 v11, 0x0

    .line 754
    :goto_10
    const v10, 0x7f0d026b

    .line 755
    .line 756
    .line 757
    if-eqz v14, :cond_19

    .line 758
    .line 759
    new-instance v14, Landroid/widget/RemoteViews;

    .line 760
    .line 761
    invoke-direct {v14, v8, v7}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 762
    .line 763
    .line 764
    invoke-virtual {v14, v10, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 765
    .line 766
    .line 767
    goto :goto_11

    .line 768
    :cond_19
    const/4 v14, 0x0

    .line 769
    :goto_11
    if-eqz v11, :cond_1c

    .line 770
    .line 771
    and-int/lit8 v7, v9, 0x2

    .line 772
    .line 773
    if-eqz v7, :cond_1a

    .line 774
    .line 775
    new-instance v7, Landroid/widget/RemoteViews;

    .line 776
    .line 777
    invoke-direct {v7, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 778
    .line 779
    .line 780
    invoke-virtual {v7, v10, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 781
    .line 782
    .line 783
    goto :goto_12

    .line 784
    :cond_1a
    const/4 v7, 0x0

    .line 785
    :goto_12
    and-int/lit8 v20, v9, 0x4

    .line 786
    .line 787
    if-eqz v20, :cond_1b

    .line 788
    .line 789
    move-object/from16 v20, v7

    .line 790
    .line 791
    new-instance v7, Landroid/widget/RemoteViews;

    .line 792
    .line 793
    invoke-direct {v7, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v7, v10, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 797
    .line 798
    .line 799
    move-object v10, v7

    .line 800
    move/from16 v21, v9

    .line 801
    .line 802
    move-object/from16 v7, v20

    .line 803
    .line 804
    goto :goto_14

    .line 805
    :cond_1b
    move-object/from16 v20, v7

    .line 806
    .line 807
    move/from16 v21, v9

    .line 808
    .line 809
    :goto_13
    const/4 v10, 0x0

    .line 810
    goto :goto_14

    .line 811
    :cond_1c
    move/from16 v21, v9

    .line 812
    .line 813
    const/4 v7, 0x0

    .line 814
    goto :goto_13

    .line 815
    :goto_14
    const v9, 0x7f0d034a

    .line 816
    .line 817
    .line 818
    if-nez v7, :cond_1d

    .line 819
    .line 820
    if-eqz v10, :cond_1e

    .line 821
    .line 822
    :cond_1d
    invoke-virtual {v5, v9}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 823
    .line 824
    .line 825
    :cond_1e
    and-int/lit8 v23, v21, 0x8

    .line 826
    .line 827
    const v9, 0x7f0d033c

    .line 828
    .line 829
    .line 830
    if-eqz v23, :cond_1f

    .line 831
    .line 832
    invoke-virtual {v5, v9}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 833
    .line 834
    .line 835
    if-eqz v11, :cond_1f

    .line 836
    .line 837
    new-instance v11, Landroid/widget/RemoteViews;

    .line 838
    .line 839
    invoke-direct {v11, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 840
    .line 841
    .line 842
    const v9, 0x7f0d026b

    .line 843
    .line 844
    .line 845
    invoke-virtual {v11, v9, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 846
    .line 847
    .line 848
    goto :goto_15

    .line 849
    :cond_1f
    const v9, 0x7f0d026b

    .line 850
    .line 851
    .line 852
    const/4 v11, 0x0

    .line 853
    :goto_15
    and-int/lit8 v20, v21, 0x10

    .line 854
    .line 855
    move-object/from16 v21, v13

    .line 856
    .line 857
    if-eqz v20, :cond_20

    .line 858
    .line 859
    new-instance v13, Landroid/widget/RemoteViews;

    .line 860
    .line 861
    invoke-direct {v13, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 862
    .line 863
    .line 864
    invoke-virtual {v13, v9, v4}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 865
    .line 866
    .line 867
    goto :goto_16

    .line 868
    :cond_20
    const/4 v13, 0x0

    .line 869
    :goto_16
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 870
    .line 871
    .line 872
    move-result-object v4

    .line 873
    iget v6, v3, Lׅ/s92;->о:I

    .line 874
    .line 875
    invoke-virtual {v0, v6, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->P(ILandroid/content/res/Resources;)I

    .line 876
    .line 877
    .line 878
    move-result v6

    .line 879
    iget v8, v3, Lׅ/s92;->O:I

    .line 880
    .line 881
    invoke-virtual {v0, v8, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->P(ILandroid/content/res/Resources;)I

    .line 882
    .line 883
    .line 884
    move-result v8

    .line 885
    iget v9, v3, Lׅ/s92;->A:I

    .line 886
    .line 887
    and-int/lit16 v9, v9, 0x400

    .line 888
    .line 889
    if-nez v9, :cond_21

    .line 890
    .line 891
    if-eqz v14, :cond_21

    .line 892
    .line 893
    int-to-float v6, v6

    .line 894
    move-object/from16 v22, v4

    .line 895
    .line 896
    const v4, 0x7f0d026b

    .line 897
    .line 898
    .line 899
    const/4 v9, 0x0

    .line 900
    invoke-virtual {v14, v4, v9, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 901
    .line 902
    .line 903
    goto :goto_17

    .line 904
    :cond_21
    move-object/from16 v22, v4

    .line 905
    .line 906
    const v4, 0x7f0d026b

    .line 907
    .line 908
    .line 909
    const/4 v9, 0x0

    .line 910
    :goto_17
    iget v6, v3, Lׅ/s92;->A:I

    .line 911
    .line 912
    and-int/lit16 v6, v6, 0x800

    .line 913
    .line 914
    if-nez v6, :cond_23

    .line 915
    .line 916
    if-eqz v10, :cond_22

    .line 917
    .line 918
    if-eqz v7, :cond_22

    .line 919
    .line 920
    int-to-float v6, v8

    .line 921
    invoke-virtual {v10, v4, v9, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 922
    .line 923
    .line 924
    invoke-virtual {v7, v4, v9, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 925
    .line 926
    .line 927
    :cond_22
    if-eqz v11, :cond_23

    .line 928
    .line 929
    int-to-float v6, v8

    .line 930
    invoke-virtual {v11, v4, v9, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 931
    .line 932
    .line 933
    :cond_23
    if-eqz v13, :cond_24

    .line 934
    .line 935
    iget v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->y:F

    .line 936
    .line 937
    invoke-virtual/range {v22 .. v22}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 938
    .line 939
    .line 940
    move-result-object v6

    .line 941
    iget v6, v6, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 942
    .line 943
    mul-float v4, v4, v6

    .line 944
    .line 945
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 946
    .line 947
    .line 948
    move-result v4

    .line 949
    sub-int/2addr v8, v4

    .line 950
    int-to-float v4, v8

    .line 951
    const v6, 0x7f0d026b

    .line 952
    .line 953
    .line 954
    const/4 v9, 0x0

    .line 955
    invoke-virtual {v13, v6, v9, v4}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 956
    .line 957
    .line 958
    :cond_24
    invoke-virtual {v0, v3, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->i(Lׅ/s92;Landroid/widget/RemoteViews;)V

    .line 959
    .line 960
    .line 961
    if-eqz v14, :cond_25

    .line 962
    .line 963
    const v4, 0x7f0d033b

    .line 964
    .line 965
    .line 966
    invoke-virtual {v5, v4, v14}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 967
    .line 968
    .line 969
    :cond_25
    iget-boolean v4, v2, Lׅ/v92;->B:Z

    .line 970
    .line 971
    if-eqz v4, :cond_2e

    .line 972
    .line 973
    const v4, 0x7f080a53

    .line 974
    .line 975
    .line 976
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v4

    .line 980
    const v8, 0x7f080a52

    .line 981
    .line 982
    .line 983
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 984
    .line 985
    .line 986
    move-result-object v8

    .line 987
    if-eqz v14, :cond_26

    .line 988
    .line 989
    iget-object v9, v2, Lׅ/v92;->А:Ljava/lang/String;

    .line 990
    .line 991
    const v6, 0x7f080a51

    .line 992
    .line 993
    .line 994
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v6

    .line 998
    invoke-static {v9, v6}, Lׅ/dg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object v6

    .line 1002
    const v9, 0x7f0d026b

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v14, v9, v6}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1006
    .line 1007
    .line 1008
    goto :goto_18

    .line 1009
    :cond_26
    const v9, 0x7f0d026b

    .line 1010
    .line 1011
    .line 1012
    :goto_18
    if-eqz v7, :cond_27

    .line 1013
    .line 1014
    iget-object v6, v2, Lׅ/v92;->х:Ljava/lang/String;

    .line 1015
    .line 1016
    invoke-static {v6, v4}, Lׅ/dg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v6

    .line 1020
    invoke-virtual {v7, v9, v6}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1021
    .line 1022
    .line 1023
    const v6, 0x7f0d034a

    .line 1024
    .line 1025
    .line 1026
    invoke-virtual {v5, v6, v7}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1027
    .line 1028
    .line 1029
    goto :goto_19

    .line 1030
    :cond_27
    const v6, 0x7f0d034a

    .line 1031
    .line 1032
    .line 1033
    :goto_19
    if-eqz v10, :cond_29

    .line 1034
    .line 1035
    iget-object v7, v2, Lׅ/v92;->A:Ljava/lang/String;

    .line 1036
    .line 1037
    if-eqz v7, :cond_28

    .line 1038
    .line 1039
    invoke-virtual {v10, v9, v7}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1040
    .line 1041
    .line 1042
    :cond_28
    invoke-virtual {v5, v6, v10}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1043
    .line 1044
    .line 1045
    :cond_29
    if-eqz v11, :cond_2b

    .line 1046
    .line 1047
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1048
    .line 1049
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1050
    .line 1051
    .line 1052
    iget-object v7, v2, Lׅ/v92;->х:Ljava/lang/String;

    .line 1053
    .line 1054
    invoke-static {v7, v4}, Lׅ/dg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v4

    .line 1058
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1059
    .line 1060
    .line 1061
    iget-object v4, v2, Lׅ/v92;->A:Ljava/lang/String;

    .line 1062
    .line 1063
    if-eqz v4, :cond_2a

    .line 1064
    .line 1065
    const-string v7, " - "

    .line 1066
    .line 1067
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1068
    .line 1069
    .line 1070
    invoke-static {v4, v8}, Lׅ/dg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v4

    .line 1074
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1075
    .line 1076
    .line 1077
    :cond_2a
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v4

    .line 1081
    const v9, 0x7f0d026b

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v11, v9, v4}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1085
    .line 1086
    .line 1087
    const/4 v9, 0x0

    .line 1088
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1089
    .line 1090
    .line 1091
    const v4, 0x7f0d033c

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v5, v4, v11}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1095
    .line 1096
    .line 1097
    :cond_2b
    iget-boolean v4, v2, Lׅ/v92;->H:Z

    .line 1098
    .line 1099
    if-eqz v4, :cond_2c

    .line 1100
    .line 1101
    const v6, 0x7f020657

    .line 1102
    .line 1103
    .line 1104
    :goto_1a
    const v14, 0x7f0d02cb

    .line 1105
    .line 1106
    .line 1107
    goto :goto_1b

    .line 1108
    :cond_2c
    const v6, 0x7f020658

    .line 1109
    .line 1110
    .line 1111
    goto :goto_1a

    .line 1112
    :goto_1b
    invoke-virtual {v5, v14, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1113
    .line 1114
    .line 1115
    iget-boolean v4, v2, Lׅ/v92;->Х:Z

    .line 1116
    .line 1117
    const-string v6, "setEnabled"

    .line 1118
    .line 1119
    if-nez v4, :cond_2d

    .line 1120
    .line 1121
    const v7, 0x7f0d0346

    .line 1122
    .line 1123
    .line 1124
    const/4 v9, 0x0

    .line 1125
    invoke-virtual {v5, v7, v6, v9}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1126
    .line 1127
    .line 1128
    const v11, 0x7f0d0343

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v5, v11, v6, v9}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1132
    .line 1133
    .line 1134
    goto :goto_1c

    .line 1135
    :cond_2d
    const v7, 0x7f0d0346

    .line 1136
    .line 1137
    .line 1138
    const/4 v10, 0x1

    .line 1139
    const v11, 0x7f0d0343

    .line 1140
    .line 1141
    .line 1142
    invoke-virtual {v5, v7, v6, v10}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1143
    .line 1144
    .line 1145
    invoke-virtual {v5, v11, v6, v10}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1146
    .line 1147
    .line 1148
    :goto_1c
    move-object v4, v5

    .line 1149
    move-object v5, v13

    .line 1150
    goto :goto_1d

    .line 1151
    :cond_2e
    if-eqz v14, :cond_2f

    .line 1152
    .line 1153
    const v4, 0x7f080a91

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v4

    .line 1160
    const v9, 0x7f0d026b

    .line 1161
    .line 1162
    .line 1163
    invoke-virtual {v14, v9, v4}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1164
    .line 1165
    .line 1166
    const v4, 0x7f0d033b

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v5, v4, v14}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1170
    .line 1171
    .line 1172
    :cond_2f
    const v4, 0x7f020658

    .line 1173
    .line 1174
    .line 1175
    const v14, 0x7f0d02cb

    .line 1176
    .line 1177
    .line 1178
    invoke-virtual {v5, v14, v4}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1179
    .line 1180
    .line 1181
    goto :goto_1c

    .line 1182
    :goto_1d
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->A(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 1183
    .line 1184
    .line 1185
    iget v5, v3, Lׅ/s92;->A:I

    .line 1186
    .line 1187
    and-int/lit8 v5, v5, 0x4

    .line 1188
    .line 1189
    if-nez v5, :cond_32

    .line 1190
    .line 1191
    iget v5, v3, Lׅ/s92;->Р:I

    .line 1192
    .line 1193
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 1194
    .line 1195
    .line 1196
    move-result v5

    .line 1197
    if-lez v5, :cond_32

    .line 1198
    .line 1199
    new-instance v5, Landroid/content/Intent;

    .line 1200
    .line 1201
    invoke-direct {v5, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1202
    .line 1203
    .line 1204
    const/16 v6, 0x9

    .line 1205
    .line 1206
    invoke-virtual {v5, v12, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v5

    .line 1210
    move-object/from16 v6, v21

    .line 1211
    .line 1212
    move-object/from16 v7, v26

    .line 1213
    .line 1214
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v5

    .line 1218
    move/from16 v8, v25

    .line 1219
    .line 1220
    const/16 v11, 0x1f

    .line 1221
    .line 1222
    if-lt v8, v11, :cond_30

    .line 1223
    .line 1224
    const/high16 v9, 0x4000000

    .line 1225
    .line 1226
    goto :goto_1e

    .line 1227
    :cond_30
    const/4 v9, 0x0

    .line 1228
    :goto_1e
    or-int v9, v9, v16

    .line 1229
    .line 1230
    const/4 v10, 0x6

    .line 1231
    invoke-static {v1, v10, v5, v9}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v5

    .line 1235
    const v9, 0x7f0d0341

    .line 1236
    .line 1237
    .line 1238
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 1239
    .line 1240
    .line 1241
    new-instance v5, Landroid/content/Intent;

    .line 1242
    .line 1243
    invoke-direct {v5, v15}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1244
    .line 1245
    .line 1246
    const/16 v9, 0x8

    .line 1247
    .line 1248
    invoke-virtual {v5, v12, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v5

    .line 1252
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v5

    .line 1256
    if-lt v8, v11, :cond_31

    .line 1257
    .line 1258
    const/high16 v13, 0x4000000

    .line 1259
    .line 1260
    goto :goto_1f

    .line 1261
    :cond_31
    const/4 v13, 0x0

    .line 1262
    :goto_1f
    or-int v6, v13, v16

    .line 1263
    .line 1264
    const/4 v10, 0x7

    .line 1265
    invoke-static {v1, v10, v5, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->О(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v5

    .line 1269
    const v7, 0x7f0d033f

    .line 1270
    .line 1271
    .line 1272
    invoke-virtual {v4, v7, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 1273
    .line 1274
    .line 1275
    iget v5, v2, Lׅ/v92;->P:I

    .line 1276
    .line 1277
    iget v6, v2, Lׅ/v92;->Р:I

    .line 1278
    .line 1279
    const v8, 0x7f020622

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v4, v7, v8}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1283
    .line 1284
    .line 1285
    const v8, 0x7f020670

    .line 1286
    .line 1287
    .line 1288
    const v9, 0x7f0d0341

    .line 1289
    .line 1290
    .line 1291
    invoke-virtual {v4, v9, v8}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1292
    .line 1293
    .line 1294
    const-string v8, "setImageLevel"

    .line 1295
    .line 1296
    invoke-virtual {v4, v7, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1297
    .line 1298
    .line 1299
    invoke-virtual {v4, v9, v8, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1300
    .line 1301
    .line 1302
    const/4 v5, 0x0

    .line 1303
    invoke-virtual {v4, v7, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1304
    .line 1305
    .line 1306
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1307
    .line 1308
    .line 1309
    goto :goto_20

    .line 1310
    :cond_32
    const v7, 0x7f0d033f

    .line 1311
    .line 1312
    .line 1313
    const v9, 0x7f0d0341

    .line 1314
    .line 1315
    .line 1316
    const/16 v5, 0x8

    .line 1317
    .line 1318
    invoke-virtual {v4, v7, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1322
    .line 1323
    .line 1324
    :goto_20
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->у(Lׅ/v92;Lׅ/s92;)I

    .line 1325
    .line 1326
    .line 1327
    move-result v7

    .line 1328
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I

    .line 1329
    .line 1330
    .line 1331
    move-result v5

    .line 1332
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->g(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)V

    .line 1333
    .line 1334
    .line 1335
    const v8, 0x7f0d0334

    .line 1336
    .line 1337
    .line 1338
    move-object/from16 v6, p4

    .line 1339
    .line 1340
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->l(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;ILׅ/cg;II)Landroid/widget/RemoteViews;

    .line 1341
    .line 1342
    .line 1343
    move/from16 v5, v24

    .line 1344
    .line 1345
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->x(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Z)V

    .line 1346
    .line 1347
    .line 1348
    return-object v4
.end method

.method public final onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/appwidget/AppWidgetProvider;->onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDeleted(Landroid/content/Context;[I)V
    .locals 4

    .line 1
    invoke-static {p1}, Lׅ/x92;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    array-length v1, p2

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    aget v3, p2, v2

    .line 14
    .line 15
    invoke-virtual {p0, v0, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->a(Landroid/content/SharedPreferences$Editor;I)V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 25
    .line 26
    .line 27
    invoke-super {p0, p1, p2}, Landroid/appwidget/AppWidgetProvider;->onDeleted(Landroid/content/Context;[I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onDisabled(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onDisabled(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onEnabled(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onEnabled(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRestored(Landroid/content/Context;[I[I)V
    .locals 7

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/appwidget/AppWidgetProvider;->onRestored(Landroid/content/Context;[I[I)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    invoke-static {p1}, Lׅ/x92;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v2, p2

    .line 17
    array-length v3, p3

    .line 18
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v2, :cond_0

    .line 24
    .line 25
    aget v4, p2, v3

    .line 26
    .line 27
    aget v5, p3, v3

    .line 28
    .line 29
    invoke-virtual {p0, p1, v0, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->c(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/s92;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v6, v1, v5}, Lׅ/s92;->x(Landroid/content/SharedPreferences$Editor;I)V

    .line 34
    .line 35
    .line 36
    sget-object v6, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 37
    .line 38
    monitor-enter v6

    .line 39
    :try_start_0
    invoke-virtual {v6, v4}, Lׅ/xf0;->remove(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-static {v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->d(I)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p1

    .line 52
    :cond_0
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Lׅ/dg;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public x(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Z)V
    .locals 0

    .line 1
    const p3, 0x7f0d02fd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p4, p3, p5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V

    .line 5
    .line 6
    .line 7
    iget p2, p2, Lׅ/v92;->В:I

    .line 8
    .line 9
    invoke-static {p1, p4, p5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Х(Landroid/content/Context;Landroid/widget/RemoteViews;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public abstract А(Lׅ/s92;)Z
.end method

.method public abstract К()Ljava/lang/Class;
.end method

.method public С()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;

    .line 2
    .line 3
    return v0
.end method

.method public о()I
    .locals 1

    .line 1
    const v0, 0x7f040252

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public abstract р()Lׅ/y3;
.end method

.method public abstract с()Lׅ/s92;
.end method

.method public abstract у(Lׅ/v92;Lׅ/s92;)I
.end method

.method public final х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->A:Landroid/app/PendingIntent;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/content/ComponentName;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "com.maxmpz.audioplayer.MainActivity"

    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/high16 v1, 0x24000000

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "com.maxmpz.audioplayer.ACTION_OPEN_MAIN"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    .line 39
    const/16 v2, 0x1f

    .line 40
    .line 41
    if-lt v1, v2, :cond_0

    .line 42
    .line 43
    const/high16 v1, 0x4000000

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v1, 0x0

    .line 47
    :goto_0
    const/high16 v2, 0x8000000

    .line 48
    .line 49
    or-int/2addr v1, v2

    .line 50
    invoke-static {p4}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->o(Z)Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {p1, p4, v0, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->A:Landroid/app/PendingIntent;

    .line 59
    .line 60
    :cond_1
    invoke-virtual {p2, p3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
