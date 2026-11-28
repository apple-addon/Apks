.class public final synthetic Lׅ/ux0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic B:Lׅ/wx0;

.field public final synthetic X:I

.field public final synthetic x:I

.field public final synthetic y:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lׅ/wx0;Lkotlin/jvm/internal/Ref$ObjectRef;IILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ux0;->B:Lׅ/wx0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ux0;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    .line 8
    iput p3, p0, Lׅ/ux0;->X:I

    .line 9
    .line 10
    iput p4, p0, Lׅ/ux0;->x:I

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ux0;->y:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/ux0;->B:Lׅ/wx0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/ux0;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    .line 7
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    check-cast v2, Ljava/lang/Runnable;

    .line 13
    .line 14
    if-ne v1, v2, :cond_2

    .line 15
    .line 16
    iput-object v3, v0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/wx0;->V()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v2, p0, Lׅ/ux0;->X:I

    .line 23
    .line 24
    iget v3, p0, Lׅ/ux0;->x:I

    .line 25
    .line 26
    iget-object v4, p0, Lׅ/ux0;->y:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v4, v2, v3}, Lׅ/wx0;->a0(Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iput v2, v0, Lׅ/wx0;->z0:I

    .line 35
    .line 36
    iput v3, v0, Lׅ/wx0;->A0:I

    .line 37
    .line 38
    iput-object v4, v0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget v2, v0, Lׅ/wx0;->E0:I

    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    iput v2, v0, Lׅ/wx0;->E0:I

    .line 55
    .line 56
    :try_start_0
    invoke-virtual {v0, v4}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    iget v2, v0, Lׅ/wx0;->E0:I

    .line 60
    .line 61
    add-int/lit8 v2, v2, -0x1

    .line 62
    .line 63
    iput v2, v0, Lׅ/wx0;->E0:I

    .line 64
    .line 65
    iput-object v1, v0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception v1

    .line 69
    iget v2, v0, Lׅ/wx0;->E0:I

    .line 70
    .line 71
    add-int/lit8 v2, v2, -0x1

    .line 72
    .line 73
    iput v2, v0, Lׅ/wx0;->E0:I

    .line 74
    .line 75
    throw v1

    .line 76
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lׅ/wx0;->W()V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void

    .line 80
    :cond_3
    const-string v0, "runnable"

    .line 81
    .line 82
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v3
.end method
