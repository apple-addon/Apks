.class public final synthetic Lׅ/w51;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Landroid/database/sqlite/SQLiteDatabase;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroid/database/sqlite/SQLiteDatabase;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/w51;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/w51;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/w51;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/w51;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    const-string v1, "INSERT OR IGNORE INTO eq_preset_songs (file_id, preset_id) VALUES (?, ?)"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Lׅ/w51;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    const-string v1, "UPDATE folder_files SET played_at=COALESCE(?, played_at), played_fully_at=COALESCE(?, played_fully_at), played_times=COALESCE(?, played_times), total_played_times=COALESCE(?, total_played_times), last_pos=COALESCE(?, last_pos),rating=COALESCE(?, rating) WHERE _id=?"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :pswitch_1
    iget-object v0, p0, Lׅ/w51;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 25
    .line 26
    const-string v1, "INSERT INTO playlists (playlist, created_at, updated_at) VALUES (?, ?, ?)"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :pswitch_2
    iget-object v0, p0, Lׅ/w51;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 34
    .line 35
    const-string v1, "INSERT INTO playlists (playlist, created_at, updated_at, keep_list_pos, keep_track_pos) VALUES (?, ?, ?, ?, ?)"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
