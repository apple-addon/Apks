.class public LH5/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "music_record"

.field public static final b:Ljava/lang/String; = "id"

.field public static final c:Ljava/lang/String; = "name"

.field public static final d:Ljava/lang/String; = "author"

.field public static final e:Ljava/lang/String; = "play_count"

.field public static final f:Ljava/lang/String; = "CREATE TABLE music_record (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, author TEXT NOT NULL, play_count INTEGER DEFAULT 0)"

.field public static final g:Ljava/lang/String; = "DELETE FROM music_record"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
