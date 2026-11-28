.class public final synthetic Lׅ/mu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Lׅ/ou1;

.field public final synthetic B:I

.field public final synthetic X:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lׅ/ou1;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/mu1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mu1;->A:Lׅ/ou1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/mu1;->X:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/mu1;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/mu1;->X:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    const-string p2, "Shizuku binder missing"

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/mu1;->A:Lׅ/ou1;

    .line 11
    .line 12
    invoke-virtual {v0, p2, p1}, Lׅ/ou1;->A(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object p1, p0, Lׅ/mu1;->X:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    const-string p2, "Shizuku provider enabled"

    .line 19
    .line 20
    iget-object v0, p0, Lׅ/mu1;->A:Lׅ/ou1;

    .line 21
    .line 22
    invoke-virtual {v0, p2, p1}, Lׅ/ou1;->A(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
