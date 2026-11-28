.class public LC/c;
.super LB/c;
.source "SourceFile"


# instance fields
.field public e:LB/e$d;

.field public f:I

.field public g:LD/a;


# direct methods
.method public constructor <init>(LB/e;)V
    .locals 1

    .line 1
    sget-object v0, LB/e$e;->e:LB/e$e;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, LB/c;-><init>(LB/e;LB/e$e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LC/c;->c()LD/j;

    .line 2
    .line 3
    .line 4
    sget-object v0, LC/c$a;->a:[I

    .line 5
    .line 6
    iget-object v1, p0, LC/c;->e:LB/e$d;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    aget v0, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_0
    const/4 v1, 0x3

    .line 20
    goto :goto_0

    .line 21
    :pswitch_1
    const/4 v1, 0x2

    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    const/4 v1, 0x1

    .line 24
    :goto_0
    :pswitch_3
    iget-object v0, p0, LC/c;->g:LD/a;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LD/a;->y1(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LC/c;->g:LD/a;

    .line 30
    .line 31
    iget v1, p0, LC/c;->f:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, LD/a;->z1(I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c()LD/j;
    .locals 1

    .line 1
    iget-object v0, p0, LC/c;->g:LD/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LD/a;

    .line 6
    .line 7
    invoke-direct {v0}, LD/a;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LC/c;->g:LD/a;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LC/c;->g:LD/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public f(I)V
    .locals 0

    .line 1
    iput p1, p0, LC/c;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LB/c;->a:LB/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LB/e;->f(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, LC/c;->f(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public h(LB/e$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/c;->e:LB/e$d;

    .line 2
    .line 3
    return-void
.end method
