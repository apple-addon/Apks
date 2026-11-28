.class public final synthetic Lׅ/qe;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/qe;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;IZ)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/qe;->В:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    const/4 v0, 0x0

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    sget-object p1, Lׅ/p20;->w1:Lׅ/mt1;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lׅ/hh;->у(Z)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lׅ/p20;->Н:Lׅ/p20;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :pswitch_0
    sget-object p1, Lׅ/u01;->e:Lׅ/gh;

    .line 22
    .line 23
    invoke-virtual {p1, p3}, Lׅ/hh;->у(Z)V

    .line 24
    .line 25
    .line 26
    sget-object p1, Lׅ/u01;->Н:Lׅ/u01;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    if-eqz p3, :cond_1

    .line 33
    .line 34
    sget-object p1, Lׅ/p20;->U1:Lׅ/gh;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lׅ/hh;->у(Z)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lׅ/p20;->Н:Lׅ/p20;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void

    .line 45
    :pswitch_2
    sget-boolean p1, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->r:Z

    .line 46
    .line 47
    if-eqz p3, :cond_2

    .line 48
    .line 49
    sget-object p1, Lׅ/p20;->U1:Lׅ/gh;

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Lׅ/hh;->у(Z)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lׅ/p20;->Н:Lׅ/p20;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
