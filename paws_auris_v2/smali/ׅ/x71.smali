.class public final Lׅ/x71;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/zj0;


# static fields
.field public static final P:Lׅ/x71;


# instance fields
.field public A:I

.field public B:I

.field public final H:Lׅ/f50;

.field public final K:Lׅ/bk0;

.field public X:Z

.field public x:Z

.field public y:Landroid/os/Handler;

.field public final Р:Lׅ/ul0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/x71;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/x71;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/x71;->P:Lׅ/x71;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/x71;->X:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/x71;->x:Z

    .line 8
    .line 9
    new-instance v0, Lׅ/bk0;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/x71;->K:Lׅ/bk0;

    .line 15
    .line 16
    new-instance v0, Lׅ/f50;

    .line 17
    .line 18
    const/16 v1, 0x1d

    .line 19
    .line 20
    invoke-direct {v0, v1, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/x71;->H:Lׅ/f50;

    .line 24
    .line 25
    new-instance v0, Lׅ/ul0;

    .line 26
    .line 27
    const/16 v1, 0x13

    .line 28
    .line 29
    invoke-direct {v0, v1, p0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lׅ/x71;->Р:Lׅ/ul0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final getLifecycle()Lׅ/tj0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x71;->K:Lׅ/bk0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final В()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/x71;->A:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lׅ/x71;->A:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lׅ/x71;->X:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/x71;->K:Lׅ/bk0;

    .line 14
    .line 15
    sget-object v1, Lׅ/rj0;->ON_RESUME:Lׅ/rj0;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lׅ/x71;->X:Z

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Lׅ/x71;->y:Landroid/os/Handler;

    .line 25
    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lׅ/x71;->H:Lׅ/f50;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method
