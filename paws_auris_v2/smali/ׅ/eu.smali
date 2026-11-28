.class public final Lׅ/eu;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Landroid/database/sqlite/SQLiteStatement;

.field public final В:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "SELECT IFNULL((SELECT _id||\'|\'||IFNULL(dir_modified_at,0) FROM folders WHERE path=? COLLATE NOCASE AND is_cue=0), \'\')"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lׅ/eu;->В:Landroid/database/sqlite/SQLiteStatement;

    .line 11
    .line 12
    const-string v0, "SELECT COALESCE((SELECT _id||\'|\'||IFNULL(dir_modified_at,\'\') FROM folders WHERE path=? COLLATE NOCASE AND name=? COLLATE NOCASE AND dir_modified_at=? AND is_cue=1 LIMIT 1),(SELECT _id||\'|\'||ifnull(dir_modified_at,\'\') FROM folders WHERE path=? COLLATE NOCASE AND name=? COLLATE NOCASE AND is_cue=1 LIMIT 1), \'\')"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lׅ/eu;->B:Landroid/database/sqlite/SQLiteStatement;

    .line 19
    .line 20
    return-void
.end method
