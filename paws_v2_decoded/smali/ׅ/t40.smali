.class public final Lׅ/t40;
.super Lׅ/n22;
.source "_"


# instance fields
.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[II)V
    .locals 0

    .line 1
    iput p6, p0, Lׅ/t40;->m:I

    .line 2
    .line 3
    invoke-direct/range {p0 .. p5}, Lׅ/n22;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public g(Landroid/database/Cursor;)Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/t40;->m:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/xc;->g(Landroid/database/Cursor;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    const/4 v0, 0x5

    .line 12
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
