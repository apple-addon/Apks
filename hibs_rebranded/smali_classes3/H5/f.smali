.class public LH5/f;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "SourceFile"


# static fields
.field public static final b:Ljava/lang/String; = "music_playtime.db"

.field public static final c:I = 0x1

.field public static final d:Ljava/lang/String; = "month_playtime"

.field public static final e:Ljava/lang/String; = "month"

.field public static final f:Ljava/lang/String; = "playtime"

.field public static final g:Ljava/lang/String; = "CREATE TABLE month_playtime (month INTEGER PRIMARY KEY, playtime LONG);"


# instance fields
.field public a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "music_playtime.db"

    .line 4
    .line 5
    invoke-direct {p0, p1, v2, v0, v1}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LH5/f;->a:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 4

    .line 1
    const-string v0, "CREATE TABLE month_playtime (month INTEGER PRIMARY KEY, playtime LONG);"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v2, "first_create_music_play_time"

    .line 15
    .line 16
    iget-object v3, p0, LH5/f;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p1, v2, v0, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setLongSharedPreference(Ljava/lang/String;JLandroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    const-string p2, "DROP TABLE IF EXISTS month_playtime"

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LH5/f;->onCreate(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
