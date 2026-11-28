.class public final synthetic Lׅ/gu;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ju;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ju;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/gu;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gu;->A:Lׅ/ju;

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
    .locals 5

    .line 1
    iget v0, p0, Lׅ/gu;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/gu;->A:Lׅ/ju;

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/ju;->О:Lׅ/m31;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/ju;->a:Lׅ/pz0;

    .line 13
    .line 14
    iget v3, v1, Lׅ/pz0;->B:I

    .line 15
    .line 16
    iget v4, v2, Lׅ/pz0;->B:I

    .line 17
    .line 18
    if-ne v3, v4, :cond_0

    .line 19
    .line 20
    iget-object v3, v1, Lׅ/pz0;->X:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, v2, Lׅ/pz0;->X:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/pz0;->x:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v2, v2, Lׅ/pz0;->x:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    iget-object v2, v0, Lׅ/ju;->b:Lׅ/lh0;

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Lׅ/ju;->H(ZLׅ/lh0;)Z

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :pswitch_0
    iget-object v0, p0, Lׅ/gu;->A:Lׅ/ju;

    .line 48
    .line 49
    iget-object v1, v0, Lׅ/ju;->х:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter v1

    .line 52
    :try_start_0
    iget v2, v0, Lׅ/ju;->K:F

    .line 53
    .line 54
    iget v3, v0, Lׅ/ju;->Н:I

    .line 55
    .line 56
    const/high16 v4, -0x40800000    # -1.0f

    .line 57
    .line 58
    iput v4, v0, Lׅ/ju;->K:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    monitor-exit v1

    .line 61
    const/4 v1, 0x0

    .line 62
    cmpg-float v1, v2, v1

    .line 63
    .line 64
    if-gez v1, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {v0, v3, v2}, Lׅ/ju;->К(IF)V

    .line 68
    .line 69
    .line 70
    sget-object v0, Lׅ/p20;->Н:Lׅ/p20;

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 74
    .line 75
    .line 76
    :goto_0
    return-void

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    monitor-exit v1

    .line 79
    throw v0

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
