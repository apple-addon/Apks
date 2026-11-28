.class public final synthetic Lׅ/wz1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnShowListener;


# instance fields
.field public final synthetic B:Landroid/content/DialogInterface$OnDismissListener;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/DialogInterface$OnDismissListener;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wz1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wz1;->B:Landroid/content/DialogInterface$OnDismissListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onShow(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/wz1;->В:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/wz1;->B:Landroid/content/DialogInterface$OnDismissListener;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v1, Lru/rustore/sdk/pay/internal/g8;

    .line 9
    .line 10
    invoke-static {v1, p1}, Lru/rustore/sdk/pay/internal/g8;->a(Lru/rustore/sdk/pay/internal/g8;Landroid/content/DialogInterface;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast v1, Lcom/maxmpz/audioplayer/preference/TagsPreference;

    .line 15
    .line 16
    sget p1, Lcom/maxmpz/audioplayer/preference/TagsPreference;->o:I

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/TagsPreference;->A()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
