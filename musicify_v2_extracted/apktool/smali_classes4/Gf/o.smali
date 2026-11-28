.class public final synthetic LGf/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LGf/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LGf/o;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, LGf/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LGf/o;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lx1/c;

    .line 9
    .line 10
    invoke-virtual {p0}, Lx1/c;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, LGf/o;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LGf/q;

    .line 17
    .line 18
    iget-object v0, p0, LGf/q;->h:Landroid/widget/AutoCompleteTextView;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, v0}, LGf/q;->t(Z)V

    .line 25
    .line 26
    .line 27
    iput-boolean v0, p0, LGf/q;->m:Z

    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
