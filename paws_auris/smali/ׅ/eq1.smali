.class public final Lׅ/eq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r20;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/eq1;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eq1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sput p1, Lׅ/mq1;->A:I

    .line 7
    .line 8
    return-void

    .line 9
    :pswitch_0
    sput p1, Lׅ/fq1;->A:I

    .line 10
    .line 11
    return-void

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Ljava/lang/String;)Lׅ/q20;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eq1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/mq1;->valueOf(Ljava/lang/String;)Lׅ/mq1;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-static {p1}, Lׅ/fq1;->valueOf(Ljava/lang/String;)Lׅ/fq1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final В()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eq1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget v0, Lׅ/mq1;->A:I

    .line 7
    .line 8
    return v0

    .line 9
    :pswitch_0
    sget v0, Lׅ/fq1;->A:I

    .line 10
    .line 11
    return v0

    .line 12
    nop

    .line 13
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
