.class public final Lׅ/ep0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/fp0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/fp0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ep0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ep0;->A:Lׅ/fp0;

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
    iget v0, p0, Lׅ/ep0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ep0;->A:Lׅ/fp0;

    .line 7
    .line 8
    invoke-static {v0}, Lׅ/fp0;->R0(Lׅ/fp0;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    const/16 v0, 0xf

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/ep0;->A:Lׅ/fp0;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lׅ/fp0;->Y0(Lׅ/fp0;I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v1, Lׅ/fp0;->l:Lׅ/al0;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/al0;->A()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, v1, Lׅ/fp0;->u:Landroid/os/Handler;

    .line 30
    .line 31
    const-wide/16 v1, 0xfa

    .line 32
    .line 33
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v1}, Lׅ/fp0;->Z0()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :cond_1
    const-string v0, "lyricsPageState"

    .line 42
    .line 43
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    throw v0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
