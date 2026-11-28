.class public final Lׅ/l2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public А:I

.field public final В:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/l2;->В:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public static В(Landroid/content/Context;)Lׅ/l2;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lׅ/m81;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lׅ/m81;

    .line 10
    .line 11
    invoke-interface {p0}, Lׅ/m81;->getActivityHelper()Lׅ/l2;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/l2;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lׅ/l2;->B:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/l2;->В:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->getRequestedOrientation()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p0, Lׅ/l2;->А:I

    .line 16
    .line 17
    const/16 v1, 0xe

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final А()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/l2;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lׅ/l2;->B:I

    .line 8
    .line 9
    iget v0, p0, Lׅ/l2;->А:I

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/l2;->В:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    if-gtz v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    sub-int/2addr v0, v1

    .line 21
    iput v0, p0, Lׅ/l2;->B:I

    .line 22
    .line 23
    return-void
.end method
