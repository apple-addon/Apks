.class public final LVe/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LVe/q;LVe/k;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LVe/p;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LVe/p;->b:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LVe/p;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Loi/l;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LVe/p;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVe/p;->b:Ljava/lang/Object;

    iput-object p2, p0, LVe/p;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LVe/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LVe/p;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Loi/l;

    .line 9
    .line 10
    iget-object p0, p0, LVe/p;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LVe/p;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LVe/k;

    .line 21
    .line 22
    invoke-virtual {v0}, LVe/k;->m()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object p0, p0, LVe/p;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LVe/q;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    iget-object p0, p0, LVe/q;->c:LVe/F;

    .line 33
    .line 34
    invoke-virtual {p0}, LVe/F;->u()V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    :try_start_0
    iget-object v1, p0, LVe/q;->b:LVe/b;

    .line 39
    .line 40
    invoke-interface {v1, v0}, LVe/b;->c(LVe/k;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0
    :try_end_0
    .catch LVe/i; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    iget-object p0, p0, LVe/q;->c:LVe/F;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, LVe/F;->r(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception v0

    .line 51
    goto :goto_0

    .line 52
    :catch_1
    move-exception v0

    .line 53
    goto :goto_1

    .line 54
    :goto_0
    iget-object p0, p0, LVe/q;->c:LVe/F;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    instance-of v1, v1, Ljava/lang/Exception;

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Ljava/lang/Exception;

    .line 73
    .line 74
    iget-object p0, p0, LVe/q;->c:LVe/F;

    .line 75
    .line 76
    invoke-virtual {p0, v0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_1
    iget-object p0, p0, LVe/q;->c:LVe/F;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, LVe/F;->t(Ljava/lang/Exception;)V

    .line 83
    .line 84
    .line 85
    :goto_2
    return-void

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
