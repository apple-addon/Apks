.class public abstract Lcom/auris/audioplayer/widgetpackcommon/В;
.super Lׅ/cg;
.source "_"


# static fields
.field public static C:Landroid/content/ComponentName;

.field public static o:Ljava/lang/String;

.field public static final С:Lׅ/og0;

.field public static final о:Z


# instance fields
.field public H:Lׅ/ia2;

.field public K:F

.field public O:Ljava/lang/String;

.field public P:Landroid/app/PendingIntent;

.field public X:Landroid/app/PendingIntent;

.field public p:Landroid/app/PendingIntent;

.field public final x:[F

.field public y:I

.field public О:Landroid/app/PendingIntent;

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
    sput-boolean v0, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 12
    .line 13
    new-instance v0, Lׅ/og0;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-direct {v0, v1, v2}, Lׅ/og0;-><init>(II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->С:Lׅ/og0;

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
    iput-object v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->x:[F

    .line 8
    .line 9
    const/high16 v0, 0x40000000    # 2.0f

    .line 10
    .line 11
    iput v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->K:F

    .line 12
    .line 13
    return-void
.end method

.method public static H(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const p0, 0x7f0205e1

    .line 5
    .line 6
    .line 7
    return p0

    .line 8
    :pswitch_0
    const p0, 0x7f0205df

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :pswitch_1
    const p0, 0x7f0205de

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :pswitch_2
    const p0, 0x7f0205dd

    .line 17
    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_3
    const p0, 0x7f0205dc

    .line 21
    .line 22
    .line 23
    return p0

    .line 24
    :pswitch_4
    const p0, 0x7f0205db

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :pswitch_5
    const p0, 0x7f0205d9

    .line 29
    .line 30
    .line 31
    return p0

    .line 32
    :pswitch_6
    const p0, 0x7f0205d8

    .line 33
    .line 34
    .line 35
    return p0

    .line 36
    :pswitch_7
    const p0, 0x7f0205d7

    .line 37
    .line 38
    .line 39
    return p0

    .line 40
    :pswitch_8
    const p0, 0x7f0205d6

    .line 41
    .line 42
    .line 43
    return p0

    .line 44
    :pswitch_9
    const p0, 0x7f0205d5

    .line 45
    .line 46
    .line 47
    return p0

    .line 48
    :pswitch_a
    const p0, 0x7f0205d4

    .line 49
    .line 50
    .line 51
    return p0

    .line 52
    :pswitch_b
    const p0, 0x7f0205d3

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :pswitch_c
    const p0, 0x7f0205e0

    .line 57
    .line 58
    .line 59
    return p0

    .line 60
    :pswitch_d
    const p0, 0x7f0205da

    .line 61
    .line 62
    .line 63
    return p0

    .line 64
    :pswitch_e
    const p0, 0x7f0205d2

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

.method public static O(I)Lׅ/bg;
    .locals 2

    .line 1
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->С:Lׅ/og0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0, p0}, Lׅ/og0;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lׅ/bg;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lׅ/bg;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput p0, v1, Lׅ/bg;->B:I

    .line 18
    .line 19
    invoke-virtual {v0, p0, v1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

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

.method public static P(I)I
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

.method public static b(Lׅ/ga2;III)I
    .locals 1

    .line 1
    iget-object p0, p0, Lׅ/ga2;->у:Landroid/graphics/Bitmap;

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

.method public static e(ILׅ/da2;Landroid/widget/RemoteViews;Z)V
    .locals 6

    .line 1
    iget v0, p1, Lׅ/da2;->x:I

    .line 2
    .line 3
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p1, Lׅ/da2;->x:I

    .line 8
    .line 9
    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p1, Lׅ/da2;->x:I

    .line 14
    .line 15
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v3, p1, Lׅ/da2;->x:I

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
    iget p1, p1, Lׅ/da2;->y:I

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

.method public static h(Lׅ/ga2;Lׅ/da2;)Z
    .locals 1

    .line 1
    iget p1, p1, Lׅ/da2;->A:I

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
    iget-object p0, p0, Lׅ/ga2;->у:Landroid/graphics/Bitmap;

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

.method public static x(Landroid/content/Context;Landroid/widget/RemoteViews;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.auris.audioplayer.ACTION_SHOW_CURRENT"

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
    const/4 v3, 0x0

    .line 19
    if-lt v1, v2, :cond_0

    .line 20
    .line 21
    const/high16 v1, 0x4000000

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    const/high16 v2, 0x8000000

    .line 26
    .line 27
    or-int/2addr v1, v2

    .line 28
    invoke-static {p0, v3, v0, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const v0, 0x7f0d0335

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0, p0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static К()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->С:Lׅ/og0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Lׅ/og0;->clear()V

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

.method public static Р(IZ)I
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

.method public static о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;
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
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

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
    const-string v2, "com.auris.audioplayer.player.auraudioAPIReceiver"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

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
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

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
    const-string v2, "com.auris.audioplayer.player.PlayerService"

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

    .line 50
    .line 51
    :cond_2
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/В;->C:Landroid/content/ComponentName;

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

.method public static р(I)I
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

.method public static х(Lׅ/da2;Landroid/graphics/Bitmap;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-gtz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :cond_1
    const v0, 0x7f0d01de

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v0, p1}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "setAlpha"

    .line 23
    .line 24
    iget p0, p0, Lׅ/da2;->p:I

    .line 25
    .line 26
    invoke-virtual {p2, v0, p1, p0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public abstract A(Lׅ/da2;)Z
.end method

.method public final declared-synchronized B(Landroid/content/Context;)Lׅ/ia2;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->H:Lׅ/ia2;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lׅ/ia2;

    .line 7
    .line 8
    invoke-direct {v0, p1, p0}, Lׅ/ia2;-><init>(Landroid/content/Context;Lcom/auris/audioplayer/widgetpackcommon/В;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->H:Lׅ/ia2;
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

.method public abstract C(Lׅ/da2;)I
.end method

.method public abstract K(Lׅ/ga2;Lׅ/da2;)I
.end method

.method public final X(Landroid/content/Context;Landroid/widget/RemoteViews;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->X:Landroid/app/PendingIntent;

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
    const-string v3, "com.auris.audioplayer.MainActivity"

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
    const-string v1, "com.auris.audioplayer.ACTION_OPEN_MAIN"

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
    const/4 v3, 0x0

    .line 42
    if-lt v1, v2, :cond_0

    .line 43
    .line 44
    const/high16 v1, 0x4000000

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x0

    .line 48
    :goto_0
    const/high16 v2, 0x8000000

    .line 49
    .line 50
    or-int/2addr v1, v2

    .line 51
    invoke-static {}, Lׅ/e0;->А()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {p1, v3, v0, v1, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->X:Landroid/app/PendingIntent;

    .line 60
    .line 61
    :cond_1
    iget-object p1, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->X:Landroid/app/PendingIntent;

    .line 62
    .line 63
    invoke-virtual {p2, p3, p1}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->О()Lׅ/py;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    iput v1, v0, Lׅ/py;->B:I

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
.end method

.method public abstract c()Lׅ/da2;
.end method

.method public abstract d(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
.end method

.method public abstract f(Lׅ/da2;Landroid/widget/RemoteViews;)V
.end method

.method public abstract g(Landroid/content/Context;Lׅ/da2;Landroid/widget/RemoteViews;)I
.end method

.method public i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;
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
    invoke-static {v8, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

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
    invoke-static {v8, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object v7

    .line 34
    :cond_1
    sget-object v9, Lׅ/c40;->l0:Lׅ/xu1;

    .line 35
    .line 36
    iget-boolean v9, v9, Lׅ/ih;->А:Z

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
    iget-boolean v9, v0, Lׅ/ga2;->р:Z

    .line 45
    .line 46
    if-nez v9, :cond_2

    .line 47
    .line 48
    iget-wide v12, v4, Lׅ/bg;->В:J

    .line 49
    .line 50
    iget-wide v14, v0, Lׅ/ga2;->К:J

    .line 51
    .line 52
    cmp-long v9, v12, v14

    .line 53
    .line 54
    if-eqz v9, :cond_2

    .line 55
    .line 56
    iget-boolean v9, v0, Lׅ/ga2;->B:Z

    .line 57
    .line 58
    if-eqz v9, :cond_4

    .line 59
    .line 60
    iget v9, v0, Lׅ/ga2;->y:I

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
    iget-wide v12, v0, Lׅ/ga2;->К:J

    .line 69
    .line 70
    iput-wide v12, v4, Lׅ/bg;->В:J

    .line 71
    .line 72
    invoke-virtual/range {p4 .. p5}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 73
    .line 74
    .line 75
    iget-object v0, v0, Lׅ/ga2;->у:Landroid/graphics/Bitmap;

    .line 76
    .line 77
    const-string v4, ""

    .line 78
    .line 79
    const/4 v12, 0x4

    .line 80
    if-eqz v9, :cond_8

    .line 81
    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-lt v9, v10, :cond_6

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-lt v9, v10, :cond_6

    .line 95
    .line 96
    new-instance v9, Landroid/widget/RemoteViews;

    .line 97
    .line 98
    sget-object v10, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 99
    .line 100
    invoke-direct {v9, v10, v5}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 104
    .line 105
    .line 106
    :try_start_0
    invoke-static {v1, v0, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->х(Lׅ/da2;Landroid/graphics/Bitmap;Landroid/widget/RemoteViews;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v3, v9}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 110
    .line 111
    .line 112
    if-eqz v6, :cond_5

    .line 113
    .line 114
    invoke-virtual {v2, v6, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    .line 117
    return-object v9

    .line 118
    :catch_0
    move-exception v0

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    return-object v9

    .line 121
    :goto_2
    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 122
    .line 123
    .line 124
    :cond_6
    if-eqz v6, :cond_7

    .line 125
    .line 126
    invoke-virtual {v2, v6, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 127
    .line 128
    .line 129
    :cond_7
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 130
    .line 131
    .line 132
    return-object v7

    .line 133
    :cond_8
    if-eqz v0, :cond_a

    .line 134
    .line 135
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-lt v9, v10, :cond_a

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    if-lt v9, v10, :cond_a

    .line 146
    .line 147
    new-instance v9, Landroid/widget/RemoteViews;

    .line 148
    .line 149
    sget-object v10, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->o()I

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    invoke-direct {v9, v10, v13}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    new-instance v10, Landroid/widget/RemoteViews;

    .line 159
    .line 160
    sget-object v13, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 161
    .line 162
    invoke-direct {v10, v13, v5}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    const v5, 0x7f0d0357

    .line 166
    .line 167
    .line 168
    invoke-virtual {v9, v5, v10}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2, v3, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 172
    .line 173
    .line 174
    :try_start_1
    invoke-static {v1, v0, v10}, Lcom/auris/audioplayer/widgetpackcommon/В;->х(Lׅ/da2;Landroid/graphics/Bitmap;Landroid/widget/RemoteViews;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v3, v9}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 178
    .line 179
    .line 180
    if-eqz v6, :cond_9

    .line 181
    .line 182
    invoke-virtual {v2, v6, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 183
    .line 184
    .line 185
    return-object v10

    .line 186
    :catch_1
    move-exception v0

    .line 187
    goto :goto_3

    .line 188
    :cond_9
    return-object v10

    .line 189
    :goto_3
    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 190
    .line 191
    .line 192
    :cond_a
    if-eqz v6, :cond_b

    .line 193
    .line 194
    invoke-virtual {v2, v6, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 195
    .line 196
    .line 197
    :cond_b
    invoke-virtual {v2, v3, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 198
    .line 199
    .line 200
    return-object v7
.end method

.method public final j(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Lׅ/bg;)Landroid/widget/RemoteViews;
    .locals 26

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
    sget-object v4, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    sput-object v4, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 20
    .line 21
    :cond_0
    new-instance v4, Landroid/widget/RemoteViews;

    .line 22
    .line 23
    sget-object v5, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->C(Lׅ/da2;)I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    invoke-direct {v4, v5, v7}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    iget v5, v3, Lׅ/da2;->A:I

    .line 33
    .line 34
    const/4 v7, 0x2

    .line 35
    and-int/2addr v5, v7

    .line 36
    const/4 v9, 0x6

    .line 37
    const-string v13, "com.auris.audioplayer.API_COMMAND"

    .line 38
    .line 39
    const-string v14, "cmd"

    .line 40
    .line 41
    const-string v15, "src"

    .line 42
    .line 43
    const/high16 v16, 0x8000000

    .line 44
    .line 45
    const-string v10, "BaseCommonWidgetProvider"

    .line 46
    .line 47
    const v7, 0x7f0d0346

    .line 48
    .line 49
    .line 50
    const v8, 0x7f0d0343

    .line 51
    .line 52
    .line 53
    const/4 v12, 0x0

    .line 54
    const/16 v11, 0x8

    .line 55
    .line 56
    if-nez v5, :cond_5

    .line 57
    .line 58
    iget v5, v3, Lׅ/da2;->Р:I

    .line 59
    .line 60
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-lez v5, :cond_5

    .line 65
    .line 66
    invoke-virtual {v4, v7, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, v8, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 70
    .line 71
    .line 72
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 73
    .line 74
    if-nez v5, :cond_2

    .line 75
    .line 76
    new-instance v5, Landroid/content/Intent;

    .line 77
    .line 78
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 v12, 0x1f

    .line 92
    .line 93
    if-lt v9, v12, :cond_1

    .line 94
    .line 95
    const/high16 v9, 0x4000000

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const/4 v9, 0x0

    .line 99
    :goto_0
    or-int v9, v9, v16

    .line 100
    .line 101
    const/4 v12, 0x1

    .line 102
    invoke-static {v1, v12, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    iput-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 107
    .line 108
    :cond_2
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->Р:Landroid/app/PendingIntent;

    .line 109
    .line 110
    invoke-virtual {v4, v7, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 111
    .line 112
    .line 113
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 114
    .line 115
    if-nez v5, :cond_4

    .line 116
    .line 117
    new-instance v5, Landroid/content/Intent;

    .line 118
    .line 119
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const/4 v9, 0x7

    .line 123
    invoke-virtual {v5, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 132
    .line 133
    const/16 v12, 0x1f

    .line 134
    .line 135
    if-lt v9, v12, :cond_3

    .line 136
    .line 137
    const/high16 v9, 0x4000000

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    const/4 v9, 0x0

    .line 141
    :goto_1
    or-int v9, v9, v16

    .line 142
    .line 143
    const/4 v12, 0x3

    .line 144
    invoke-static {v1, v12, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    iput-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 149
    .line 150
    :cond_4
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->P:Landroid/app/PendingIntent;

    .line 151
    .line 152
    invoke-virtual {v4, v8, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_5
    invoke-virtual {v4, v7, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, v8, v11}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 160
    .line 161
    .line 162
    :goto_2
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 163
    .line 164
    if-nez v5, :cond_7

    .line 165
    .line 166
    new-instance v5, Landroid/content/Intent;

    .line 167
    .line 168
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const/4 v12, 0x1

    .line 172
    invoke-virtual {v5, v14, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 181
    .line 182
    const/16 v12, 0x1f

    .line 183
    .line 184
    if-lt v9, v12, :cond_6

    .line 185
    .line 186
    const/high16 v9, 0x4000000

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_6
    const/4 v9, 0x0

    .line 190
    :goto_3
    or-int v9, v9, v16

    .line 191
    .line 192
    const/4 v12, 0x2

    .line 193
    invoke-static {v1, v12, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    iput-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 198
    .line 199
    :cond_7
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->р:Landroid/app/PendingIntent;

    .line 200
    .line 201
    const v9, 0x7f0d02cb

    .line 202
    .line 203
    .line 204
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 205
    .line 206
    .line 207
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 208
    .line 209
    const/4 v12, 0x4

    .line 210
    if-nez v5, :cond_9

    .line 211
    .line 212
    new-instance v5, Landroid/content/Intent;

    .line 213
    .line 214
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5, v14, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 226
    .line 227
    const/16 v9, 0x1f

    .line 228
    .line 229
    if-lt v11, v9, :cond_8

    .line 230
    .line 231
    const/high16 v9, 0x4000000

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_8
    const/4 v9, 0x0

    .line 235
    :goto_4
    or-int v9, v9, v16

    .line 236
    .line 237
    invoke-static {v1, v12, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    iput-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 242
    .line 243
    :cond_9
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->p:Landroid/app/PendingIntent;

    .line 244
    .line 245
    const v9, 0x7f0d0345

    .line 246
    .line 247
    .line 248
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 249
    .line 250
    .line 251
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->О:Landroid/app/PendingIntent;

    .line 252
    .line 253
    if-nez v5, :cond_b

    .line 254
    .line 255
    new-instance v5, Landroid/content/Intent;

    .line 256
    .line 257
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    const/4 v11, 0x5

    .line 261
    invoke-virtual {v5, v14, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    const/16 v18, 0x4

    .line 270
    .line 271
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 272
    .line 273
    const/16 v9, 0x1f

    .line 274
    .line 275
    if-lt v12, v9, :cond_a

    .line 276
    .line 277
    const/high16 v9, 0x4000000

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_a
    const/4 v9, 0x0

    .line 281
    :goto_5
    or-int v9, v9, v16

    .line 282
    .line 283
    invoke-static {v1, v11, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    iput-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->О:Landroid/app/PendingIntent;

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_b
    const/16 v18, 0x4

    .line 291
    .line 292
    :goto_6
    iget-object v5, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->О:Landroid/app/PendingIntent;

    .line 293
    .line 294
    const v9, 0x7f0d0344

    .line 295
    .line 296
    .line 297
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 298
    .line 299
    .line 300
    iget v5, v6, Lׅ/bg;->B:I

    .line 301
    .line 302
    add-int/lit16 v5, v5, 0x3e8

    .line 303
    .line 304
    new-instance v11, Landroid/content/Intent;

    .line 305
    .line 306
    const-string v12, "android.appwidget.action.APPWIDGET_CONFIGURE"

    .line 307
    .line 308
    invoke-direct {v11, v12}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v12

    .line 315
    invoke-virtual {v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->Н()Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    move-result-object v20

    .line 319
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v9

    .line 323
    invoke-virtual {v11, v12, v9}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 324
    .line 325
    .line 326
    move-result-object v9

    .line 327
    const-string v11, "appWidgetId"

    .line 328
    .line 329
    iget v12, v6, Lׅ/bg;->B:I

    .line 330
    .line 331
    invoke-virtual {v9, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    const-string v11, "redirect"

    .line 336
    .line 337
    const/4 v12, 0x1

    .line 338
    invoke-virtual {v9, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 339
    .line 340
    .line 341
    move-result-object v9

    .line 342
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 343
    .line 344
    const/16 v12, 0x1f

    .line 345
    .line 346
    if-lt v11, v12, :cond_c

    .line 347
    .line 348
    const/high16 v12, 0x4000000

    .line 349
    .line 350
    goto :goto_7

    .line 351
    :cond_c
    const/4 v12, 0x0

    .line 352
    :goto_7
    or-int v12, v12, v16

    .line 353
    .line 354
    invoke-static {}, Lׅ/e0;->А()Landroid/os/Bundle;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    invoke-static {v1, v5, v9, v12, v7}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    const v7, 0x7f0d0347

    .line 363
    .line 364
    .line 365
    invoke-virtual {v4, v7, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 366
    .line 367
    .line 368
    iget v5, v3, Lׅ/da2;->Р:I

    .line 369
    .line 370
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    iget v7, v3, Lׅ/da2;->Р:I

    .line 375
    .line 376
    const/high16 v9, -0x1000000

    .line 377
    .line 378
    or-int/2addr v7, v9

    .line 379
    if-lez v5, :cond_13

    .line 380
    .line 381
    sget-boolean v23, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 382
    .line 383
    if-eqz v23, :cond_d

    .line 384
    .line 385
    iget v9, v3, Lׅ/da2;->P:I

    .line 386
    .line 387
    if-nez v9, :cond_d

    .line 388
    .line 389
    invoke-static {v7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 390
    .line 391
    .line 392
    move-result-object v9

    .line 393
    goto :goto_8

    .line 394
    :cond_d
    const/4 v9, 0x0

    .line 395
    :goto_8
    iget v12, v3, Lׅ/da2;->A:I

    .line 396
    .line 397
    const/16 v17, 0x2

    .line 398
    .line 399
    and-int/lit8 v12, v12, 0x2

    .line 400
    .line 401
    const-string v8, "setAlpha"

    .line 402
    .line 403
    const-string v6, "setColorFilter"

    .line 404
    .line 405
    move/from16 v24, v12

    .line 406
    .line 407
    const-string v12, "setImageTintList"

    .line 408
    .line 409
    if-nez v24, :cond_10

    .line 410
    .line 411
    if-eqz v23, :cond_f

    .line 412
    .line 413
    move/from16 v24, v11

    .line 414
    .line 415
    iget v11, v3, Lׅ/da2;->P:I

    .line 416
    .line 417
    if-eqz v11, :cond_e

    .line 418
    .line 419
    move-object/from16 v25, v10

    .line 420
    .line 421
    const v10, 0x7f0d0343

    .line 422
    .line 423
    .line 424
    invoke-virtual {v4, v10, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 425
    .line 426
    .line 427
    iget v11, v3, Lׅ/da2;->P:I

    .line 428
    .line 429
    const v10, 0x7f0d0346

    .line 430
    .line 431
    .line 432
    invoke-virtual {v4, v10, v12, v11}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 433
    .line 434
    .line 435
    const v11, 0x7f0d0343

    .line 436
    .line 437
    .line 438
    goto :goto_9

    .line 439
    :cond_e
    move-object/from16 v25, v10

    .line 440
    .line 441
    const v10, 0x7f0d0346

    .line 442
    .line 443
    .line 444
    const v11, 0x7f0d0343

    .line 445
    .line 446
    .line 447
    invoke-virtual {v4, v11, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v4, v10, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 451
    .line 452
    .line 453
    goto :goto_9

    .line 454
    :cond_f
    move-object/from16 v25, v10

    .line 455
    .line 456
    move/from16 v24, v11

    .line 457
    .line 458
    const v10, 0x7f0d0346

    .line 459
    .line 460
    .line 461
    const v11, 0x7f0d0343

    .line 462
    .line 463
    .line 464
    invoke-virtual {v4, v10, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v4, v11, v6, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 468
    .line 469
    .line 470
    :goto_9
    invoke-virtual {v4, v10, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v4, v11, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 474
    .line 475
    .line 476
    goto :goto_a

    .line 477
    :cond_10
    move-object/from16 v25, v10

    .line 478
    .line 479
    move/from16 v24, v11

    .line 480
    .line 481
    :goto_a
    if-eqz v23, :cond_12

    .line 482
    .line 483
    iget v6, v3, Lׅ/da2;->P:I

    .line 484
    .line 485
    if-eqz v6, :cond_11

    .line 486
    .line 487
    const v10, 0x7f0d0344

    .line 488
    .line 489
    .line 490
    invoke-virtual {v4, v10, v12, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 491
    .line 492
    .line 493
    iget v6, v3, Lׅ/da2;->P:I

    .line 494
    .line 495
    const v11, 0x7f0d0345

    .line 496
    .line 497
    .line 498
    invoke-virtual {v4, v11, v12, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 499
    .line 500
    .line 501
    iget v6, v3, Lׅ/da2;->P:I

    .line 502
    .line 503
    const v7, 0x7f0d02cb

    .line 504
    .line 505
    .line 506
    invoke-virtual {v4, v7, v12, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 507
    .line 508
    .line 509
    iget v6, v3, Lׅ/da2;->P:I

    .line 510
    .line 511
    const v9, 0x7f0d033f

    .line 512
    .line 513
    .line 514
    invoke-virtual {v4, v9, v12, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 515
    .line 516
    .line 517
    iget v6, v3, Lׅ/da2;->P:I

    .line 518
    .line 519
    const v7, 0x7f0d0341

    .line 520
    .line 521
    .line 522
    invoke-virtual {v4, v7, v12, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 523
    .line 524
    .line 525
    :goto_b
    const v6, 0x7f0d0344

    .line 526
    .line 527
    .line 528
    const v10, 0x7f0d0345

    .line 529
    .line 530
    .line 531
    const v11, 0x7f0d033f

    .line 532
    .line 533
    .line 534
    const v12, 0x7f0d02cb

    .line 535
    .line 536
    .line 537
    goto :goto_c

    .line 538
    :cond_11
    const v6, 0x7f0d033f

    .line 539
    .line 540
    .line 541
    const v7, 0x7f0d0341

    .line 542
    .line 543
    .line 544
    const v10, 0x7f0d0344

    .line 545
    .line 546
    .line 547
    const v11, 0x7f0d0345

    .line 548
    .line 549
    .line 550
    invoke-virtual {v4, v10, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v4, v11, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 554
    .line 555
    .line 556
    const v11, 0x7f0d02cb

    .line 557
    .line 558
    .line 559
    invoke-virtual {v4, v11, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v4, v6, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v4, v7, v12, v9}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 566
    .line 567
    .line 568
    goto :goto_b

    .line 569
    :cond_12
    move v9, v7

    .line 570
    const v7, 0x7f0d0341

    .line 571
    .line 572
    .line 573
    const v10, 0x7f0d0344

    .line 574
    .line 575
    .line 576
    const v11, 0x7f0d033f

    .line 577
    .line 578
    .line 579
    const v12, 0x7f0d02cb

    .line 580
    .line 581
    .line 582
    invoke-virtual {v4, v10, v6, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 583
    .line 584
    .line 585
    const v10, 0x7f0d0345

    .line 586
    .line 587
    .line 588
    invoke-virtual {v4, v10, v6, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v4, v12, v6, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v4, v11, v6, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v4, v7, v6, v9}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 598
    .line 599
    .line 600
    const v6, 0x7f0d0344

    .line 601
    .line 602
    .line 603
    :goto_c
    invoke-virtual {v4, v6, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v4, v10, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v4, v12, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v4, v11, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v4, v7, v8, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 616
    .line 617
    .line 618
    const/4 v5, 0x0

    .line 619
    invoke-virtual {v4, v6, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v4, v10, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v4, v12, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 626
    .line 627
    .line 628
    goto :goto_d

    .line 629
    :cond_13
    move-object/from16 v25, v10

    .line 630
    .line 631
    move/from16 v24, v11

    .line 632
    .line 633
    const/16 v5, 0x8

    .line 634
    .line 635
    const v6, 0x7f0d0344

    .line 636
    .line 637
    .line 638
    const v10, 0x7f0d0345

    .line 639
    .line 640
    .line 641
    const v12, 0x7f0d02cb

    .line 642
    .line 643
    .line 644
    invoke-virtual {v4, v6, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v4, v10, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v4, v12, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 651
    .line 652
    .line 653
    :goto_d
    iget v5, v3, Lׅ/da2;->K:I

    .line 654
    .line 655
    iget-object v6, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->x:[F

    .line 656
    .line 657
    invoke-static {v5, v6}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 658
    .line 659
    .line 660
    const/16 v17, 0x2

    .line 661
    .line 662
    aget v6, v6, v17

    .line 663
    .line 664
    const/high16 v7, 0x3f000000    # 0.5f

    .line 665
    .line 666
    cmpl-float v6, v6, v7

    .line 667
    .line 668
    if-ltz v6, :cond_14

    .line 669
    .line 670
    const/4 v6, 0x1

    .line 671
    goto :goto_e

    .line 672
    :cond_14
    const/4 v6, 0x0

    .line 673
    :goto_e
    iget v7, v3, Lׅ/da2;->О:I

    .line 674
    .line 675
    iget v8, v3, Lׅ/da2;->A:I

    .line 676
    .line 677
    and-int/lit16 v8, v8, 0x180

    .line 678
    .line 679
    shr-int/lit8 v8, v8, 0x2

    .line 680
    .line 681
    invoke-static {v7, v8, v6}, Lׅ/k02;->A(IIZ)I

    .line 682
    .line 683
    .line 684
    move-result v7

    .line 685
    iget v8, v3, Lׅ/da2;->О:I

    .line 686
    .line 687
    iget v9, v3, Lׅ/da2;->A:I

    .line 688
    .line 689
    and-int/lit8 v9, v9, 0x60

    .line 690
    .line 691
    invoke-static {v8, v9, v6}, Lׅ/k02;->A(IIZ)I

    .line 692
    .line 693
    .line 694
    move-result v6

    .line 695
    sget-object v8, Lcom/auris/audioplayer/widgetpackcommon/В;->o:Ljava/lang/String;

    .line 696
    .line 697
    iget v9, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->y:I

    .line 698
    .line 699
    const v10, 0x7f0d033b

    .line 700
    .line 701
    .line 702
    invoke-virtual {v4, v10}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 703
    .line 704
    .line 705
    iget v11, v3, Lׅ/da2;->A:I

    .line 706
    .line 707
    and-int/lit16 v12, v11, 0x400

    .line 708
    .line 709
    if-nez v12, :cond_15

    .line 710
    .line 711
    const/4 v12, 0x1

    .line 712
    goto :goto_f

    .line 713
    :cond_15
    const/4 v12, 0x0

    .line 714
    :goto_f
    and-int/lit16 v11, v11, 0x800

    .line 715
    .line 716
    if-nez v11, :cond_16

    .line 717
    .line 718
    const/4 v11, 0x1

    .line 719
    goto :goto_10

    .line 720
    :cond_16
    const/4 v11, 0x0

    .line 721
    :goto_10
    const v10, 0x7f0d026b

    .line 722
    .line 723
    .line 724
    if-eqz v12, :cond_17

    .line 725
    .line 726
    new-instance v12, Landroid/widget/RemoteViews;

    .line 727
    .line 728
    invoke-direct {v12, v8, v7}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 729
    .line 730
    .line 731
    invoke-virtual {v12, v10, v5}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 732
    .line 733
    .line 734
    goto :goto_11

    .line 735
    :cond_17
    const/4 v12, 0x0

    .line 736
    :goto_11
    if-eqz v11, :cond_1a

    .line 737
    .line 738
    and-int/lit8 v7, v9, 0x2

    .line 739
    .line 740
    if-eqz v7, :cond_18

    .line 741
    .line 742
    new-instance v7, Landroid/widget/RemoteViews;

    .line 743
    .line 744
    invoke-direct {v7, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 745
    .line 746
    .line 747
    invoke-virtual {v7, v10, v5}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 748
    .line 749
    .line 750
    goto :goto_12

    .line 751
    :cond_18
    const/4 v7, 0x0

    .line 752
    :goto_12
    and-int/lit8 v19, v9, 0x4

    .line 753
    .line 754
    if-eqz v19, :cond_19

    .line 755
    .line 756
    move-object/from16 v19, v7

    .line 757
    .line 758
    new-instance v7, Landroid/widget/RemoteViews;

    .line 759
    .line 760
    invoke-direct {v7, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v7, v10, v5}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 764
    .line 765
    .line 766
    move-object v10, v7

    .line 767
    move/from16 v21, v9

    .line 768
    .line 769
    move-object/from16 v7, v19

    .line 770
    .line 771
    goto :goto_14

    .line 772
    :cond_19
    move-object/from16 v19, v7

    .line 773
    .line 774
    move/from16 v21, v9

    .line 775
    .line 776
    :goto_13
    const/4 v10, 0x0

    .line 777
    goto :goto_14

    .line 778
    :cond_1a
    move/from16 v21, v9

    .line 779
    .line 780
    const/4 v7, 0x0

    .line 781
    goto :goto_13

    .line 782
    :goto_14
    const v9, 0x7f0d034a

    .line 783
    .line 784
    .line 785
    if-nez v7, :cond_1b

    .line 786
    .line 787
    if-eqz v10, :cond_1c

    .line 788
    .line 789
    :cond_1b
    invoke-virtual {v4, v9}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 790
    .line 791
    .line 792
    :cond_1c
    and-int/lit8 v23, v21, 0x8

    .line 793
    .line 794
    const v9, 0x7f0d033c

    .line 795
    .line 796
    .line 797
    if-eqz v23, :cond_1d

    .line 798
    .line 799
    invoke-virtual {v4, v9}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 800
    .line 801
    .line 802
    if-eqz v11, :cond_1d

    .line 803
    .line 804
    new-instance v11, Landroid/widget/RemoteViews;

    .line 805
    .line 806
    invoke-direct {v11, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 807
    .line 808
    .line 809
    const v9, 0x7f0d026b

    .line 810
    .line 811
    .line 812
    invoke-virtual {v11, v9, v5}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 813
    .line 814
    .line 815
    goto :goto_15

    .line 816
    :cond_1d
    const v9, 0x7f0d026b

    .line 817
    .line 818
    .line 819
    const/4 v11, 0x0

    .line 820
    :goto_15
    and-int/lit8 v19, v21, 0x10

    .line 821
    .line 822
    move-object/from16 v21, v15

    .line 823
    .line 824
    if-eqz v19, :cond_1e

    .line 825
    .line 826
    new-instance v15, Landroid/widget/RemoteViews;

    .line 827
    .line 828
    invoke-direct {v15, v8, v6}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v15, v9, v5}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 832
    .line 833
    .line 834
    move-object v5, v15

    .line 835
    goto :goto_16

    .line 836
    :cond_1e
    const/4 v5, 0x0

    .line 837
    :goto_16
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 838
    .line 839
    .line 840
    move-result-object v6

    .line 841
    iget v8, v3, Lׅ/da2;->о:I

    .line 842
    .line 843
    invoke-virtual {v0, v8, v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->p(ILandroid/content/res/Resources;)I

    .line 844
    .line 845
    .line 846
    move-result v8

    .line 847
    iget v9, v3, Lׅ/da2;->O:I

    .line 848
    .line 849
    invoke-virtual {v0, v9, v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->p(ILandroid/content/res/Resources;)I

    .line 850
    .line 851
    .line 852
    move-result v9

    .line 853
    iget v15, v3, Lׅ/da2;->A:I

    .line 854
    .line 855
    and-int/lit16 v15, v15, 0x400

    .line 856
    .line 857
    if-nez v15, :cond_1f

    .line 858
    .line 859
    if-eqz v12, :cond_1f

    .line 860
    .line 861
    int-to-float v8, v8

    .line 862
    move-object/from16 v22, v6

    .line 863
    .line 864
    const v6, 0x7f0d026b

    .line 865
    .line 866
    .line 867
    const/4 v15, 0x0

    .line 868
    invoke-virtual {v12, v6, v15, v8}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 869
    .line 870
    .line 871
    goto :goto_17

    .line 872
    :cond_1f
    move-object/from16 v22, v6

    .line 873
    .line 874
    const v6, 0x7f0d026b

    .line 875
    .line 876
    .line 877
    const/4 v15, 0x0

    .line 878
    :goto_17
    iget v8, v3, Lׅ/da2;->A:I

    .line 879
    .line 880
    and-int/lit16 v8, v8, 0x800

    .line 881
    .line 882
    if-nez v8, :cond_21

    .line 883
    .line 884
    if-eqz v10, :cond_20

    .line 885
    .line 886
    if-eqz v7, :cond_20

    .line 887
    .line 888
    int-to-float v8, v9

    .line 889
    invoke-virtual {v10, v6, v15, v8}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v7, v6, v15, v8}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 893
    .line 894
    .line 895
    :cond_20
    if-eqz v11, :cond_21

    .line 896
    .line 897
    int-to-float v8, v9

    .line 898
    invoke-virtual {v11, v6, v15, v8}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 899
    .line 900
    .line 901
    :cond_21
    if-eqz v5, :cond_22

    .line 902
    .line 903
    iget v6, v0, Lcom/auris/audioplayer/widgetpackcommon/В;->K:F

    .line 904
    .line 905
    invoke-virtual/range {v22 .. v22}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 906
    .line 907
    .line 908
    move-result-object v8

    .line 909
    iget v8, v8, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 910
    .line 911
    mul-float v6, v6, v8

    .line 912
    .line 913
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 914
    .line 915
    .line 916
    move-result v6

    .line 917
    sub-int/2addr v9, v6

    .line 918
    int-to-float v6, v9

    .line 919
    const v9, 0x7f0d026b

    .line 920
    .line 921
    .line 922
    const/4 v15, 0x0

    .line 923
    invoke-virtual {v5, v9, v15, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 924
    .line 925
    .line 926
    :cond_22
    invoke-virtual {v0, v3, v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->f(Lׅ/da2;Landroid/widget/RemoteViews;)V

    .line 927
    .line 928
    .line 929
    if-eqz v12, :cond_23

    .line 930
    .line 931
    const v6, 0x7f0d033b

    .line 932
    .line 933
    .line 934
    invoke-virtual {v4, v6, v12}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 935
    .line 936
    .line 937
    :cond_23
    iget-boolean v6, v2, Lׅ/ga2;->B:Z

    .line 938
    .line 939
    if-eqz v6, :cond_2c

    .line 940
    .line 941
    const v6, 0x7f080989

    .line 942
    .line 943
    .line 944
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-result-object v6

    .line 948
    const v9, 0x7f080988

    .line 949
    .line 950
    .line 951
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v9

    .line 955
    if-eqz v12, :cond_24

    .line 956
    .line 957
    iget-object v15, v2, Lׅ/ga2;->А:Ljava/lang/String;

    .line 958
    .line 959
    const v8, 0x7f080987

    .line 960
    .line 961
    .line 962
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v8

    .line 966
    invoke-static {v15, v8}, Lׅ/cg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v8

    .line 970
    const v15, 0x7f0d026b

    .line 971
    .line 972
    .line 973
    invoke-virtual {v12, v15, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 974
    .line 975
    .line 976
    goto :goto_18

    .line 977
    :cond_24
    const v15, 0x7f0d026b

    .line 978
    .line 979
    .line 980
    :goto_18
    if-eqz v7, :cond_25

    .line 981
    .line 982
    iget-object v8, v2, Lׅ/ga2;->х:Ljava/lang/String;

    .line 983
    .line 984
    invoke-static {v8, v6}, Lׅ/cg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v8

    .line 988
    invoke-virtual {v7, v15, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 989
    .line 990
    .line 991
    const v8, 0x7f0d034a

    .line 992
    .line 993
    .line 994
    invoke-virtual {v4, v8, v7}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 995
    .line 996
    .line 997
    goto :goto_19

    .line 998
    :cond_25
    const v8, 0x7f0d034a

    .line 999
    .line 1000
    .line 1001
    :goto_19
    if-eqz v10, :cond_27

    .line 1002
    .line 1003
    iget-object v7, v2, Lׅ/ga2;->A:Ljava/lang/String;

    .line 1004
    .line 1005
    if-eqz v7, :cond_26

    .line 1006
    .line 1007
    invoke-virtual {v10, v15, v7}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1008
    .line 1009
    .line 1010
    :cond_26
    invoke-virtual {v4, v8, v10}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1011
    .line 1012
    .line 1013
    :cond_27
    if-eqz v11, :cond_29

    .line 1014
    .line 1015
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1016
    .line 1017
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1018
    .line 1019
    .line 1020
    iget-object v8, v2, Lׅ/ga2;->х:Ljava/lang/String;

    .line 1021
    .line 1022
    invoke-static {v8, v6}, Lׅ/cg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v6

    .line 1026
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1027
    .line 1028
    .line 1029
    iget-object v6, v2, Lׅ/ga2;->A:Ljava/lang/String;

    .line 1030
    .line 1031
    if-eqz v6, :cond_28

    .line 1032
    .line 1033
    const-string v8, " - "

    .line 1034
    .line 1035
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1036
    .line 1037
    .line 1038
    invoke-static {v6, v9}, Lׅ/cg;->В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v6

    .line 1042
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    .line 1045
    :cond_28
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v6

    .line 1049
    const v9, 0x7f0d026b

    .line 1050
    .line 1051
    .line 1052
    invoke-virtual {v11, v9, v6}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1053
    .line 1054
    .line 1055
    const/4 v15, 0x0

    .line 1056
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 1057
    .line 1058
    .line 1059
    const v6, 0x7f0d033c

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual {v4, v6, v11}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1063
    .line 1064
    .line 1065
    :cond_29
    iget-boolean v6, v2, Lׅ/ga2;->H:Z

    .line 1066
    .line 1067
    if-eqz v6, :cond_2a

    .line 1068
    .line 1069
    const v8, 0x7f020657

    .line 1070
    .line 1071
    .line 1072
    :goto_1a
    const v11, 0x7f0d02cb

    .line 1073
    .line 1074
    .line 1075
    goto :goto_1b

    .line 1076
    :cond_2a
    const v8, 0x7f020658

    .line 1077
    .line 1078
    .line 1079
    goto :goto_1a

    .line 1080
    :goto_1b
    invoke-virtual {v4, v11, v8}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1081
    .line 1082
    .line 1083
    iget-boolean v6, v2, Lׅ/ga2;->Х:Z

    .line 1084
    .line 1085
    const-string v7, "setEnabled"

    .line 1086
    .line 1087
    if-nez v6, :cond_2b

    .line 1088
    .line 1089
    const v10, 0x7f0d0346

    .line 1090
    .line 1091
    .line 1092
    const/4 v15, 0x0

    .line 1093
    invoke-virtual {v4, v10, v7, v15}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1094
    .line 1095
    .line 1096
    const v11, 0x7f0d0343

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v4, v11, v7, v15}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1100
    .line 1101
    .line 1102
    goto :goto_1c

    .line 1103
    :cond_2b
    const v10, 0x7f0d0346

    .line 1104
    .line 1105
    .line 1106
    const v11, 0x7f0d0343

    .line 1107
    .line 1108
    .line 1109
    const/4 v12, 0x1

    .line 1110
    invoke-virtual {v4, v10, v7, v12}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1111
    .line 1112
    .line 1113
    invoke-virtual {v4, v11, v7, v12}, Landroid/widget/RemoteViews;->setBoolean(ILjava/lang/String;Z)V

    .line 1114
    .line 1115
    .line 1116
    goto :goto_1c

    .line 1117
    :cond_2c
    if-eqz v12, :cond_2d

    .line 1118
    .line 1119
    const v6, 0x7f0809c7

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v6

    .line 1126
    const v9, 0x7f0d026b

    .line 1127
    .line 1128
    .line 1129
    invoke-virtual {v12, v9, v6}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 1130
    .line 1131
    .line 1132
    const v6, 0x7f0d033b

    .line 1133
    .line 1134
    .line 1135
    invoke-virtual {v4, v6, v12}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 1136
    .line 1137
    .line 1138
    :cond_2d
    const v6, 0x7f020658

    .line 1139
    .line 1140
    .line 1141
    const v11, 0x7f0d02cb

    .line 1142
    .line 1143
    .line 1144
    invoke-virtual {v4, v11, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1145
    .line 1146
    .line 1147
    :goto_1c
    invoke-virtual/range {v0 .. v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Х(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V

    .line 1148
    .line 1149
    .line 1150
    iget v5, v3, Lׅ/da2;->A:I

    .line 1151
    .line 1152
    and-int/lit8 v5, v5, 0x4

    .line 1153
    .line 1154
    if-nez v5, :cond_30

    .line 1155
    .line 1156
    iget v5, v3, Lׅ/da2;->Р:I

    .line 1157
    .line 1158
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 1159
    .line 1160
    .line 1161
    move-result v5

    .line 1162
    if-lez v5, :cond_30

    .line 1163
    .line 1164
    new-instance v5, Landroid/content/Intent;

    .line 1165
    .line 1166
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1167
    .line 1168
    .line 1169
    const/16 v6, 0x9

    .line 1170
    .line 1171
    invoke-virtual {v5, v14, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v5

    .line 1175
    move-object/from16 v6, v21

    .line 1176
    .line 1177
    move-object/from16 v7, v25

    .line 1178
    .line 1179
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v5

    .line 1183
    move/from16 v8, v24

    .line 1184
    .line 1185
    const/16 v12, 0x1f

    .line 1186
    .line 1187
    if-lt v8, v12, :cond_2e

    .line 1188
    .line 1189
    const/high16 v9, 0x4000000

    .line 1190
    .line 1191
    goto :goto_1d

    .line 1192
    :cond_2e
    const/4 v9, 0x0

    .line 1193
    :goto_1d
    or-int v9, v9, v16

    .line 1194
    .line 1195
    const/4 v10, 0x6

    .line 1196
    invoke-static {v1, v10, v5, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v5

    .line 1200
    const v9, 0x7f0d0341

    .line 1201
    .line 1202
    .line 1203
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 1204
    .line 1205
    .line 1206
    new-instance v5, Landroid/content/Intent;

    .line 1207
    .line 1208
    invoke-direct {v5, v13}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 1209
    .line 1210
    .line 1211
    const/16 v9, 0x8

    .line 1212
    .line 1213
    invoke-virtual {v5, v14, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v5

    .line 1217
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v5

    .line 1221
    if-lt v8, v12, :cond_2f

    .line 1222
    .line 1223
    const/high16 v12, 0x4000000

    .line 1224
    .line 1225
    goto :goto_1e

    .line 1226
    :cond_2f
    const/4 v12, 0x0

    .line 1227
    :goto_1e
    or-int v6, v12, v16

    .line 1228
    .line 1229
    const/4 v9, 0x7

    .line 1230
    invoke-static {v1, v9, v5, v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->о(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 1231
    .line 1232
    .line 1233
    move-result-object v5

    .line 1234
    const v11, 0x7f0d033f

    .line 1235
    .line 1236
    .line 1237
    invoke-virtual {v4, v11, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 1238
    .line 1239
    .line 1240
    iget v5, v2, Lׅ/ga2;->P:I

    .line 1241
    .line 1242
    iget v6, v2, Lׅ/ga2;->Р:I

    .line 1243
    .line 1244
    const v7, 0x7f020617

    .line 1245
    .line 1246
    .line 1247
    invoke-virtual {v4, v11, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1248
    .line 1249
    .line 1250
    const v7, 0x7f020641

    .line 1251
    .line 1252
    .line 1253
    const v9, 0x7f0d0341

    .line 1254
    .line 1255
    .line 1256
    invoke-virtual {v4, v9, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 1257
    .line 1258
    .line 1259
    const-string v7, "setImageLevel"

    .line 1260
    .line 1261
    invoke-virtual {v4, v11, v7, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v4, v9, v7, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 1265
    .line 1266
    .line 1267
    const/4 v15, 0x0

    .line 1268
    invoke-virtual {v4, v11, v15}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1269
    .line 1270
    .line 1271
    invoke-virtual {v4, v9, v15}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1272
    .line 1273
    .line 1274
    goto :goto_1f

    .line 1275
    :cond_30
    const v9, 0x7f0d0341

    .line 1276
    .line 1277
    .line 1278
    const v11, 0x7f0d033f

    .line 1279
    .line 1280
    .line 1281
    const/16 v5, 0x8

    .line 1282
    .line 1283
    invoke-virtual {v4, v11, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1284
    .line 1285
    .line 1286
    invoke-virtual {v4, v9, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 1287
    .line 1288
    .line 1289
    :goto_1f
    invoke-virtual {v0, v2, v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->K(Lׅ/ga2;Lׅ/da2;)I

    .line 1290
    .line 1291
    .line 1292
    move-result v7

    .line 1293
    invoke-virtual {v0, v1, v3, v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->g(Landroid/content/Context;Lׅ/da2;Landroid/widget/RemoteViews;)I

    .line 1294
    .line 1295
    .line 1296
    move-result v5

    .line 1297
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->d(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V

    .line 1298
    .line 1299
    .line 1300
    const v8, 0x7f0d0334

    .line 1301
    .line 1302
    .line 1303
    move-object/from16 v6, p4

    .line 1304
    .line 1305
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/widgetpackcommon/В;->i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;

    .line 1306
    .line 1307
    .line 1308
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->у(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V

    .line 1309
    .line 1310
    .line 1311
    return-object v4
.end method

.method public o()I
    .locals 1

    .line 1
    const v0, 0x7f04024b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final onDeleted(Landroid/content/Context;[I)V
    .locals 4

    .line 1
    invoke-static {p1}, Lׅ/ia2;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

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
    invoke-virtual {p0, v0, v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->с(Landroid/content/SharedPreferences$Editor;I)V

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->a()V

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->a()V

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
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->a()V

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
    .locals 6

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
    invoke-static {p1}, Lׅ/ia2;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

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
    invoke-virtual {p0, p1, v0, v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->С(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/da2;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4, v1, v5}, Lׅ/da2;->x(Landroid/content/SharedPreferences$Editor;I)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->a()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Lׅ/cg;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public abstract p(ILandroid/content/res/Resources;)I
.end method

.method public y(Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    iget p1, p1, Lׅ/da2;->A:I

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

.method public final А(Landroid/content/Context;Landroid/content/SharedPreferences;[IZLׅ/ga2;)Lׅ/ga2;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_2

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->О()Lׅ/py;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    iget v2, v1, Lׅ/py;->B:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    iget-object v3, v1, Lׅ/py;->В:[I

    .line 15
    .line 16
    aget v3, v3, v0

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    monitor-exit v1

    .line 22
    return-object p1

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-lez v2, :cond_1

    .line 27
    .line 28
    iget-object p3, v1, Lׅ/py;->В:[I

    .line 29
    .line 30
    :cond_1
    monitor-exit v1

    .line 31
    :cond_2
    move-object v2, p0

    .line 32
    move-object v3, p1

    .line 33
    move-object v4, p2

    .line 34
    move-object v5, p3

    .line 35
    move v6, p4

    .line 36
    move-object v7, p5

    .line 37
    goto :goto_1

    .line 38
    :goto_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1

    .line 40
    :goto_1
    invoke-super/range {v2 .. v7}, Lׅ/cg;->А(Landroid/content/Context;Landroid/content/SharedPreferences;[IZLׅ/ga2;)Lׅ/ga2;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->О()Lׅ/py;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    monitor-enter p1

    .line 51
    :try_start_1
    iput v0, p1, Lׅ/py;->B:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lׅ/py;->В(I)V

    .line 54
    .line 55
    .line 56
    monitor-exit p1

    .line 57
    return-object v7

    .line 58
    :catchall_1
    move-exception v0

    .line 59
    move-object p2, v0

    .line 60
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 61
    throw p2

    .line 62
    :cond_3
    return-object v7
.end method

.method public abstract Н()Ljava/lang/Class;
.end method

.method public abstract О()Lׅ/py;
.end method

.method public final С(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/da2;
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
    invoke-virtual {v1}, Lcom/auris/audioplayer/widgetpackcommon/В;->c()Lׅ/da2;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, v1, Lcom/auris/audioplayer/widgetpackcommon/В;->O:Ljava/lang/String;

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
    iput-object v4, v1, Lcom/auris/audioplayer/widgetpackcommon/В;->O:Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    iget-object v4, v1, Lcom/auris/audioplayer/widgetpackcommon/В;->O:Ljava/lang/String;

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
    iput v4, v3, Lׅ/da2;->C:I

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
    iput v4, v3, Lׅ/da2;->С:F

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
    iput v4, v3, Lׅ/da2;->c:F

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
    iput v4, v3, Lׅ/da2;->с:F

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
    iput v4, v3, Lׅ/da2;->A:I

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
    invoke-static {v4}, Lׅ/da2;->y(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    invoke-static {v5}, Lׅ/da2;->y(Ljava/lang/String;)Ljava/util/ArrayList;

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    move-object v15, v8

    .line 231
    iput v4, v3, Lׅ/da2;->x:I

    .line 232
    .line 233
    if-eqz v4, :cond_2

    .line 234
    .line 235
    aget v4, v10, v12

    .line 236
    .line 237
    iput v4, v3, Lׅ/da2;->y:I

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_2
    iput v5, v3, Lׅ/da2;->x:I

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 257
    .line 258
    .line 259
    move-result v5

    .line 260
    iput v5, v3, Lׅ/da2;->K:I

    .line 261
    .line 262
    if-eqz v5, :cond_3

    .line 263
    .line 264
    aget v4, v10, v12

    .line 265
    .line 266
    iput v4, v3, Lׅ/da2;->H:I

    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_3
    iput v4, v3, Lׅ/da2;->K:I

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->B(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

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
    invoke-static/range {v6 .. v11}, Lׅ/da2;->А(Landroid/content/res/Resources;Ljava/lang/String;Ljava/util/ArrayList;I[II)I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    iput v5, v3, Lׅ/da2;->Р:I

    .line 290
    .line 291
    if-eqz v5, :cond_4

    .line 292
    .line 293
    aget v4, v10, v12

    .line 294
    .line 295
    iput v4, v3, Lׅ/da2;->P:I

    .line 296
    .line 297
    goto :goto_3

    .line 298
    :cond_4
    iput v4, v3, Lׅ/da2;->Р:I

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
    iput v7, v3, Lׅ/da2;->X:I

    .line 345
    .line 346
    shr-int/lit8 v7, v4, 0x4

    .line 347
    .line 348
    and-int/lit8 v7, v7, 0xf

    .line 349
    .line 350
    iput v7, v3, Lׅ/da2;->O:I

    .line 351
    .line 352
    shr-int/lit8 v7, v4, 0x8

    .line 353
    .line 354
    and-int/lit8 v7, v7, 0xf

    .line 355
    .line 356
    iput v7, v3, Lׅ/da2;->о:I

    .line 357
    .line 358
    shr-int/lit8 v7, v4, 0xc

    .line 359
    .line 360
    and-int/lit8 v7, v7, 0xf

    .line 361
    .line 362
    iput v7, v3, Lׅ/da2;->О:I

    .line 363
    .line 364
    shr-int/lit8 v7, v4, 0x10

    .line 365
    .line 366
    and-int/lit16 v7, v7, 0xff

    .line 367
    .line 368
    iput v7, v3, Lׅ/da2;->р:I

    .line 369
    .line 370
    shr-int/lit8 v4, v4, 0x18

    .line 371
    .line 372
    and-int/lit16 v4, v4, 0xff

    .line 373
    .line 374
    iput v4, v3, Lׅ/da2;->p:I

    .line 375
    .line 376
    and-int/lit8 v4, v5, 0x3f

    .line 377
    .line 378
    iput v4, v3, Lׅ/da2;->o:I

    .line 379
    .line 380
    shr-int/lit8 v4, v5, 0x8

    .line 381
    .line 382
    and-int/lit8 v4, v4, 0x3

    .line 383
    .line 384
    iput v4, v3, Lׅ/da2;->a:I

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
    iput v4, v3, Lׅ/da2;->О:I

    .line 410
    .line 411
    :cond_5
    iget v4, v3, Lׅ/da2;->A:I

    .line 412
    .line 413
    if-ne v4, v13, :cond_6

    .line 414
    .line 415
    move-object/from16 v4, p1

    .line 416
    .line 417
    invoke-virtual {v3, v4, v0, v2}, Lׅ/da2;->Х(Landroid/content/Context;Landroid/content/SharedPreferences;I)V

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
    iput v4, v3, Lׅ/da2;->b:I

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
    iput v4, v3, Lׅ/da2;->d:I

    .line 467
    .line 468
    if-nez v4, :cond_7

    .line 469
    .line 470
    iput v5, v3, Lׅ/da2;->d:I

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
    iput v0, v3, Lׅ/da2;->e:I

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
    iput v0, v3, Lׅ/da2;->d:I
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
    iget v4, v3, Lׅ/da2;->e:I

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

.method public Х(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p3, p4}, Lcom/auris/audioplayer/widgetpackcommon/В;->y(Lׅ/da2;Landroid/widget/RemoteViews;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d04f0

    .line 5
    .line 6
    .line 7
    invoke-virtual {p4, p1}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p2, Lׅ/ga2;->B:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    iget p3, p3, Lׅ/da2;->A:I

    .line 17
    .line 18
    and-int/lit8 p3, p3, 0x10

    .line 19
    .line 20
    if-eqz p3, :cond_0

    .line 21
    .line 22
    iget p3, p2, Lׅ/ga2;->X:I

    .line 23
    .line 24
    iget p2, p2, Lׅ/ga2;->x:I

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

.method public с(Landroid/content/SharedPreferences$Editor;I)V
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string p2, "font_family"

    .line 90
    .line 91
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public у(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 0

    .line 1
    const p3, 0x7f0d02fd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p4, p3}, Lcom/auris/audioplayer/widgetpackcommon/В;->X(Landroid/content/Context;Landroid/widget/RemoteViews;I)V

    .line 5
    .line 6
    .line 7
    iget p2, p2, Lׅ/ga2;->В:I

    .line 8
    .line 9
    invoke-static {p1, p4}, Lcom/auris/audioplayer/widgetpackcommon/В;->x(Landroid/content/Context;Landroid/widget/RemoteViews;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
