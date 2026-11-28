.class public final Lׅ/gp2;
.super Lׅ/de0;
.source "_"

# interfaces
.implements Lׅ/oe2;


# instance fields
.field public final synthetic Х:Lׅ/b02;

.field public final synthetic х:I


# direct methods
.method public constructor <init>(ILׅ/b02;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/gp2;->х:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/gp2;->Х:Lׅ/b02;

    .line 4
    .line 5
    const-string p1, "com.google.android.gms.cast.internal.IBundleCallback"

    .line 6
    .line 7
    const/4 p2, 0x4

    .line 8
    invoke-direct {p0, p1, p2}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/gp2;->х:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/gp2;->Х:Lׅ/b02;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lׅ/gp2;->Х:Lׅ/b02;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lׅ/gp2;->Х:Lׅ/b02;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final k0(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    if-ne p1, p3, :cond_0

    .line 3
    .line 4
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 5
    .line 6
    invoke-static {p2, p1}, Lׅ/wi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-static {p2}, Lׅ/wi2;->B(Landroid/os/Parcel;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, p1}, Lׅ/oe2;->c(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return p3

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method
