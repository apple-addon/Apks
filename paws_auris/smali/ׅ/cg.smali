.class public abstract Lׅ/cg;
.super Landroid/appwidget/AppWidgetProvider;
.source "_"

# interfaces
.implements Lׅ/xe0;


# instance fields
.field public A:Landroid/appwidget/AppWidgetManager;

.field public B:Landroid/content/ComponentName;


# direct methods
.method public static В(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    return-object p1
.end method


# virtual methods
.method public abstract B(Landroid/content/Context;)Lׅ/ia2;
.end method

.method public onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 1

    .line 1
    array-length p2, p3

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/cg;->B(Landroid/content/Context;)Lׅ/ia2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :try_start_0
    iget-object p2, p1, Lׅ/ia2;->B:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    iget-object v0, p1, Lׅ/ia2;->В:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lׅ/ia2;->В(Landroid/content/Context;)Lׅ/ga2;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0, p3}, Lׅ/ia2;->А(Lׅ/ga2;[I)V

    .line 19
    .line 20
    .line 21
    monitor-exit p2

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    const-string p2, "BaseWidgetProvider"

    .line 28
    .line 29
    const-string p3, ""

    .line 30
    .line 31
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public А(Landroid/content/Context;Landroid/content/SharedPreferences;[IZLׅ/ga2;)Lׅ/ga2;
    .locals 10

    .line 1
    iget-object p4, p0, Lׅ/cg;->A:Landroid/appwidget/AppWidgetManager;

    .line 2
    .line 3
    if-nez p4, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    iput-object p4, p0, Lׅ/cg;->A:Landroid/appwidget/AppWidgetManager;

    .line 10
    .line 11
    :cond_0
    if-nez p3, :cond_2

    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, Lׅ/cg;->B:Landroid/content/ComponentName;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Landroid/content/ComponentName;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lׅ/cg;->B:Landroid/content/ComponentName;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/cg;->B:Landroid/content/ComponentName;

    .line 32
    .line 33
    invoke-virtual {p4, v0}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    .line 34
    .line 35
    .line 36
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    goto :goto_2

    .line 38
    :goto_1
    const-string v1, "BaseWidgetProvider"

    .line 39
    .line 40
    const-string v2, ""

    .line 41
    .line 42
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_2
    if-eqz p3, :cond_9

    .line 46
    .line 47
    array-length v0, p3

    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    goto :goto_a

    .line 51
    :cond_3
    :try_start_1
    array-length v0, p3

    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v2, 0x0

    .line 54
    :goto_3
    if-ge v2, v0, :cond_8

    .line 55
    .line 56
    aget v3, p3, v2

    .line 57
    .line 58
    if-nez v3, :cond_4

    .line 59
    .line 60
    goto :goto_9

    .line 61
    :cond_4
    move-object v4, p0

    .line 62
    check-cast v4, Lcom/auris/audioplayer/widgetpackcommon/В;

    .line 63
    .line 64
    invoke-virtual {v4}, Lcom/auris/audioplayer/widgetpackcommon/В;->О()Lׅ/py;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    monitor-enter v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 69
    :try_start_2
    iget v6, v5, Lׅ/py;->B:I

    .line 70
    .line 71
    const/4 v7, 0x1

    .line 72
    sub-int/2addr v6, v7

    .line 73
    iget-object v8, v5, Lׅ/py;->В:[I

    .line 74
    .line 75
    :goto_4
    if-ltz v6, :cond_6

    .line 76
    .line 77
    add-int/lit8 v9, v6, -0x1

    .line 78
    .line 79
    aget v6, v8, v6

    .line 80
    .line 81
    if-ne v6, v3, :cond_5

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_5
    move v6, v9

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/4 v7, 0x0

    .line 87
    :goto_5
    if-nez v7, :cond_7

    .line 88
    .line 89
    invoke-virtual {v5, v3}, Lׅ/py;->В(I)V

    .line 90
    .line 91
    .line 92
    goto :goto_6

    .line 93
    :catchall_0
    move-exception p1

    .line 94
    goto :goto_7

    .line 95
    :cond_7
    :goto_6
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    :try_start_3
    invoke-virtual {v4, p1, p2, v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->С(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/da2;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-static {v3}, Lcom/auris/audioplayer/widgetpackcommon/В;->O(I)Lׅ/bg;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v4, p1, p5, v5, v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->j(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Lׅ/bg;)Landroid/widget/RemoteViews;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {p4, v3, v4}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 109
    .line 110
    .line 111
    add-int/lit8 v2, v2, 0x1

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :catch_1
    move-exception p1

    .line 115
    goto :goto_8

    .line 116
    :goto_7
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 117
    :try_start_5
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 118
    :goto_8
    const-string p2, "BaseWidgetProvider"

    .line 119
    .line 120
    const-string p3, ""

    .line 121
    .line 122
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 123
    .line 124
    .line 125
    :cond_8
    :goto_9
    return-object p5

    .line 126
    :cond_9
    :goto_a
    const/4 p1, 0x0

    .line 127
    return-object p1
.end method
