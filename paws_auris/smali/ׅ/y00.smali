.class public final Lׅ/y00;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:Landroid/database/sqlite/SQLiteStatement;

.field public final B:Lׅ/lw0;

.field public final H:Ljava/util/HashMap;

.field public final K:Ljava/util/regex/Matcher;

.field public final X:Landroid/database/sqlite/SQLiteStatement;

.field public final x:Landroid/database/sqlite/SQLiteStatement;

.field public final y:Lׅ/oy;


# direct methods
.method public constructor <init>(Lׅ/lw0;Ljava/util/regex/Pattern;ILandroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/y00;->B:Lׅ/lw0;

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/y00;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/y00;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 9
    .line 10
    iput-object p6, p0, Lׅ/y00;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 11
    .line 12
    new-instance p1, Lׅ/oy;

    .line 13
    .line 14
    const/16 p4, 0x8

    .line 15
    .line 16
    const-class p5, Ljava/lang/String;

    .line 17
    .line 18
    const/4 p6, 0x1

    .line 19
    invoke-direct {p1, p6, p4, p5}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/y00;->y:Lׅ/oy;

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    const-string p1, ""

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    :goto_0
    iput-object p1, p0, Lׅ/y00;->K:Ljava/util/regex/Matcher;

    .line 35
    .line 36
    new-instance p1, Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-direct {p1, p3}, Ljava/util/HashMap;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lׅ/y00;->H:Ljava/util/HashMap;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/y00;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/y00;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/y00;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
