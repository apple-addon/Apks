.class public final synthetic Lׅ/l11;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Lׅ/m11;


# direct methods
.method public synthetic constructor <init>(ILׅ/m11;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/l11;->B:I

    .line 2
    .line 3
    iput p1, p0, Lׅ/l11;->A:I

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/l11;->X:Lׅ/m11;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/l11;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/l11;->X:Lׅ/m11;

    .line 7
    .line 8
    iget v1, v0, Lׅ/m11;->X:I

    .line 9
    .line 10
    iget v2, p0, Lׅ/l11;->A:I

    .line 11
    .line 12
    if-eq v2, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    iput-object v1, v0, Lׅ/m11;->у:Lׅ/l11;

    .line 17
    .line 18
    iget-boolean v1, v0, Lׅ/m11;->х:Z

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v1, v0, Lׅ/m11;->A:Landroid/media/AudioTrack;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget v1, v0, Lׅ/m11;->y:I

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    iput v1, v0, Lׅ/m11;->y:I

    .line 32
    .line 33
    invoke-virtual {v0}, Lׅ/m11;->B()V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void

    .line 37
    :pswitch_0
    iget v0, p0, Lׅ/l11;->A:I

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/l11;->X:Lׅ/m11;

    .line 40
    .line 41
    invoke-static {v0, v1}, Lׅ/m11;->В(ILׅ/m11;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
