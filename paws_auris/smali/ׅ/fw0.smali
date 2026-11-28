.class public final synthetic Lׅ/fw0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/iw0;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/kw0;


# direct methods
.method public synthetic constructor <init>(Lׅ/iw0;Lׅ/kw0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/fw0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/fw0;->A:Lׅ/iw0;

    iput-object p2, p0, Lׅ/fw0;->X:Lׅ/kw0;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/kw0;Lׅ/iw0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/fw0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/fw0;->X:Lׅ/kw0;

    iput-object p2, p0, Lׅ/fw0;->A:Lׅ/iw0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/fw0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/gw0;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/fw0;->A:Lׅ/iw0;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/fw0;->X:Lׅ/kw0;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/gw0;-><init>(Lׅ/iw0;Lׅ/kw0;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    new-instance v0, Lׅ/hw0;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/fw0;->X:Lׅ/kw0;

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/fw0;->A:Lׅ/iw0;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lׅ/hw0;-><init>(Lׅ/kw0;Lׅ/iw0;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
