.class public final synthetic Lׅ/lc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/a71;


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/lc;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget v0, p0, Lׅ/lc;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Landroid/net/Uri;

    .line 9
    .line 10
    return v2

    .line 11
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    return v2

    .line 14
    :pswitch_1
    check-cast p1, Landroid/content/ClipData;

    .line 15
    .line 16
    return v1

    .line 17
    :pswitch_2
    check-cast p1, Landroid/content/ComponentName;

    .line 18
    .line 19
    return v1

    .line 20
    :pswitch_3
    check-cast p1, Landroid/net/Uri;

    .line 21
    .line 22
    return v1

    .line 23
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 24
    .line 25
    return v1

    .line 26
    :pswitch_5
    check-cast p1, Landroid/net/Uri;

    .line 27
    .line 28
    :goto_0
    sget-object p1, Lcom/maxmpz/audioplayer/common/BaseActivity;->a:Lׅ/bx;

    .line 29
    .line 30
    return v2

    .line 31
    :pswitch_6
    check-cast p1, Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final В(Lׅ/a71;)Lׅ/z61;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/lc;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/z61;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_0
    new-instance v0, Lׅ/z61;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_1
    new-instance v0, Lׅ/z61;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_2
    new-instance v0, Lׅ/z61;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_3
    new-instance v0, Lׅ/z61;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :pswitch_4
    new-instance v0, Lׅ/z61;

    .line 37
    .line 38
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_5
    new-instance v0, Lׅ/z61;

    .line 43
    .line 44
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_6
    new-instance v0, Lׅ/z61;

    .line 49
    .line 50
    invoke-direct {v0, p0, p1}, Lׅ/z61;-><init>(Lׅ/a71;Lׅ/a71;)V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
