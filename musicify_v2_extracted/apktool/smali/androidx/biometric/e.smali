.class public final Landroidx/biometric/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/biometric/f;Landroidx/biometric/h;)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, Landroidx/biometric/e;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/biometric/e;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lle/O;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Landroidx/biometric/e;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Landroidx/biometric/e;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/biometric/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lje/b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x4

    .line 10
    invoke-direct {v0, v2, v1, v1}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Landroidx/biometric/e;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lle/O;

    .line 16
    .line 17
    iget-object p0, p0, Lle/O;->l:Lle/B;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lle/B;->b(Lje/b;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object p0, p0, Landroidx/biometric/e;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Landroidx/biometric/f;

    .line 26
    .line 27
    iget-object p0, p0, Landroidx/biometric/f;->a:Landroidx/biometric/BiometricViewModel;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/biometric/BiometricViewModel;->getClientCallback()Landroidx/biometric/g;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
