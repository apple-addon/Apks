.class public final Lׅ/sb;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/Object;

.field public B:I

.field public X:Ljava/lang/Object;

.field public А:I

.field public final В:I

.field public Х:Ljava/lang/Object;

.field public х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lׅ/sb;->В:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lcom/maxmpz/audioplayer/player/bt/PaBluetoothCodecConfig;III)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 5
    iput p3, p0, Lׅ/sb;->В:I

    .line 6
    iput p4, p0, Lׅ/sb;->B:I

    .line 7
    iput p5, p0, Lׅ/sb;->А:I

    .line 8
    new-instance p1, Lׅ/rb;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lׅ/rb;-><init>(Lׅ/sb;I)V

    sget-object p2, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    invoke-static {p2, p1}, Lkotlin/LazyKt;->B(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 9
    new-instance p1, Lׅ/rb;

    const/4 p3, 0x1

    invoke-direct {p1, p0, p3}, Lׅ/rb;-><init>(Lׅ/sb;I)V

    invoke-static {p2, p1}, Lkotlin/LazyKt;->B(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Lׅ/sb;->Х:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/qi0;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/qi0;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Lׅ/qi0;

    .line 16
    .line 17
    iget v1, p0, Lׅ/sb;->В:I

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v2, Lׅ/qi0;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lׅ/qi0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 30
    .line 31
    iget v1, p0, Lׅ/sb;->B:I

    .line 32
    .line 33
    iget v3, p0, Lׅ/sb;->А:I

    .line 34
    .line 35
    const/high16 v4, 0x3f400000    # 0.75f

    .line 36
    .line 37
    invoke-virtual {v0, v1, v3, v4}, Lׅ/qi0;->X(IIF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v1, v3, v4}, Lׅ/qi0;->X(IIF)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public А()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/qi0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/qi0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lׅ/qi0;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lׅ/qi0;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 35
    .line 36
    .line 37
    :cond_3
    return-void
.end method

.method public В()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/qi0;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/qi0;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Lׅ/qi0;

    .line 16
    .line 17
    iget v1, p0, Lׅ/sb;->В:I

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v2, Lׅ/qi0;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lׅ/qi0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 30
    .line 31
    iget v1, p0, Lׅ/sb;->B:I

    .line 32
    .line 33
    iget v3, p0, Lׅ/sb;->А:I

    .line 34
    .line 35
    const/high16 v4, 0x3f000000    # 0.5f

    .line 36
    .line 37
    invoke-virtual {v0, v3, v1, v4}, Lׅ/qi0;->X(IIF)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3, v1, v4}, Lׅ/qi0;->X(IIF)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
