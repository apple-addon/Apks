.class public final LOa/j;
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
    iput p2, p0, LOa/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LOa/j;->b:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LOa/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LOa/j;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/gms/internal/cast/d0;

    .line 9
    .line 10
    iget v0, p0, Lcom/google/android/gms/internal/cast/d0;->e:I

    .line 11
    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 21
    .line 22
    const-string v2, "transfer with type = %d has timed out"

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x65

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/d0;->c(I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    iget-object p0, p0, LOa/j;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Landroidx/fragment/app/t;

    .line 36
    .line 37
    invoke-static {p0}, LOa/o;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    sget v0, LOa/o;->a:I

    .line 41
    .line 42
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    sput v0, LOa/o;->a:I

    .line 45
    .line 46
    invoke-static {p0}, LOa/o;->e(Landroidx/fragment/app/t;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
