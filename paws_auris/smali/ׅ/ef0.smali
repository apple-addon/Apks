.class public final synthetic Lׅ/ef0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic B:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic x:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic y:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ef0;->B:Lkotlin/jvm/internal/Ref$IntRef;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ef0;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ef0;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/ef0;->x:Lkotlin/jvm/internal/Ref$IntRef;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ef0;->y:Lkotlin/jvm/internal/Ref$IntRef;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-string v0, "SELECT COUNT(*) FROM playlists"

    .line 6
    .line 7
    const-string v1, "ImporterImpl"

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    long-to-int v0, v4

    .line 16
    iget-object v4, p0, Lׅ/ef0;->B:Lkotlin/jvm/internal/Ref$IntRef;

    .line 17
    .line 18
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 19
    .line 20
    const-string v0, "SELECT COUNT(*) FROM tracks WHERE export_type=2"

    .line 21
    .line 22
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    long-to-int v0, v4

    .line 27
    iget-object v4, p0, Lׅ/ef0;->A:Lkotlin/jvm/internal/Ref$IntRef;

    .line 28
    .line 29
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 30
    .line 31
    const-string v0, "SELECT COUNT(*) FROM tracks WHERE export_type=3"

    .line 32
    .line 33
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    long-to-int v0, v4

    .line 38
    iget-object v4, p0, Lׅ/ef0;->X:Lkotlin/jvm/internal/Ref$IntRef;

    .line 39
    .line 40
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 41
    .line 42
    const-string v0, "SELECT COUNT(*) FROM folders"

    .line 43
    .line 44
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 45
    .line 46
    .line 47
    move-result-wide v4

    .line 48
    long-to-int v0, v4

    .line 49
    iget-object v4, p0, Lׅ/ef0;->x:Lkotlin/jvm/internal/Ref$IntRef;

    .line 50
    .line 51
    iput v0, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 52
    .line 53
    const-string v0, "SELECT COUNT(*) FROM tracks WHERE export_type=4"

    .line 54
    .line 55
    invoke-static {v1, p1, v0, v2, v3}, Lׅ/l2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    long-to-int p1, v0

    .line 60
    iget-object v0, p0, Lׅ/ef0;->y:Lkotlin/jvm/internal/Ref$IntRef;

    .line 61
    .line 62
    iput p1, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 63
    .line 64
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p1
.end method
