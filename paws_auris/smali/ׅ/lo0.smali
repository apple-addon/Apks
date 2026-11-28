.class public final synthetic Lׅ/lo0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/mo0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/mo0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/lo0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/lo0;->A:Lׅ/mo0;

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
    iget v0, p0, Lׅ/lo0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/lo0;->A:Lׅ/mo0;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/mo0;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    const-string v1, "UPDATE lrc_files SET tag_status=? WHERE _id=? AND tag_status IS NOT ?"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :pswitch_0
    iget-object v0, p0, Lׅ/lo0;->A:Lׅ/mo0;

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/mo0;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 20
    .line 21
    const-string v1, "UPDATE lrc_files SET title=?, artist=?, album=?, length=?, tag_status=? WHERE _id=? AND (title IS NOT ? COLLATE NOCASE OR artist IS NOT ? COLLATE NOCASE OR album IS NOT ? COLLATE NOCASE OR length IS NOT ?)"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
