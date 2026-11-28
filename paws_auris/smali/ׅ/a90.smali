.class public final Lׅ/a90;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Landroidx/fragment/app/B;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/B;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/a90;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/a90;->A:Landroidx/fragment/app/B;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/a90;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/a90;->A:Landroidx/fragment/app/B;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getDefaultViewModelProviderFactory()Lׅ/f82;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :pswitch_0
    iget-object v0, p0, Lׅ/a90;->A:Landroidx/fragment/app/B;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getDefaultViewModelCreationExtras()Lׅ/vq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
