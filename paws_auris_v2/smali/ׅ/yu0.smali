.class public final synthetic Lׅ/yu0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/bv0;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/dv0;


# direct methods
.method public synthetic constructor <init>(Lׅ/bv0;Lׅ/dv0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/yu0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/yu0;->A:Lׅ/bv0;

    iput-object p2, p0, Lׅ/yu0;->X:Lׅ/dv0;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/dv0;Lׅ/bv0;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lׅ/yu0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/yu0;->X:Lׅ/dv0;

    iput-object p2, p0, Lׅ/yu0;->A:Lׅ/bv0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/yu0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/zu0;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/yu0;->A:Lׅ/bv0;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/yu0;->X:Lׅ/dv0;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lׅ/zu0;-><init>(Lׅ/bv0;Lׅ/dv0;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :pswitch_0
    new-instance v0, Lׅ/av0;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/yu0;->X:Lׅ/dv0;

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/yu0;->A:Lׅ/bv0;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lׅ/av0;-><init>(Lׅ/dv0;Lׅ/bv0;)V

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
