.class public final synthetic Lׅ/cy1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

.field public final synthetic B:I

.field public final synthetic X:Z


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/player/SubAAButtonsLayout;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/cy1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cy1;->A:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 4
    .line 5
    iput-boolean p2, p0, Lׅ/cy1;->X:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/cy1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cy1;->A:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 7
    .line 8
    iget-boolean v1, p0, Lׅ/cy1;->X:Z

    .line 9
    .line 10
    iput-boolean v1, v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->U:Z

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Lׅ/cy1;->A:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 16
    .line 17
    iget-boolean v1, p0, Lׅ/cy1;->X:Z

    .line 18
    .line 19
    iput-boolean v1, v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->W:Z

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_1
    iget-object v0, p0, Lׅ/cy1;->A:Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 23
    .line 24
    iget-boolean v1, p0, Lׅ/cy1;->X:Z

    .line 25
    .line 26
    iput-boolean v1, v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->V:Z

    .line 27
    .line 28
    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
