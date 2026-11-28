.class public final synthetic Lׅ/w40;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/y40;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/y40;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/w40;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/w40;->A:Lׅ/y40;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/w40;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/w40;->A:Lׅ/y40;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1, v1}, Lׅ/y40;->C(ZZ)Z

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    iget-object v2, p0, Lׅ/w40;->A:Lׅ/y40;

    .line 16
    .line 17
    invoke-virtual {v2, v0, v1}, Lׅ/y40;->C(ZZ)Z

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
