.class public final synthetic LJ4/p4;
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
    iput p2, p0, LJ4/p4;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/p4;->b:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget v0, p0, LJ4/p4;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/p4;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LL3/m;

    .line 9
    .line 10
    iget-object v0, p0, LL3/m;->Y:[LL3/m$b;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    aget-object v3, v0, v2

    .line 17
    .line 18
    iget-wide v4, p0, LL3/m;->x0:J

    .line 19
    .line 20
    invoke-virtual {v3, v4, v5}, LR3/I;->B(J)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, LL3/m;->f0:Z

    .line 28
    .line 29
    invoke-virtual {p0}, LL3/m;->u()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    iget-object p0, p0, LJ4/p4;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, LJ4/q4;

    .line 36
    .line 37
    invoke-virtual {p0}, LJ4/q4;->c()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
