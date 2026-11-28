.class public final LRe/G2;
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
    iput p2, p0, LRe/G2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRe/G2;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, LRe/G2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/G2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/gms/internal/cast/U;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/U;->e:Lcom/google/android/gms/internal/cast/a0;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v1}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 23
    .line 24
    :cond_0
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/a0;->b:LN4/m;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LN4/m;->j(LN4/m$a;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    :pswitch_0
    iget-object p0, p0, LRe/G2;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, LRe/F2;

    .line 35
    .line 36
    iget-object v0, p0, LRe/F2;->k:LRe/D2;

    .line 37
    .line 38
    iput-object v0, p0, LRe/F2;->e:LRe/D2;

    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
