.class public final Lׅ/i50;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Ljava/lang/String;

.field public final synthetic А:Landroid/content/Context;

.field public final synthetic В:I

.field public final synthetic х:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/i50;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/i50;->B:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/i50;->А:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/i50;->х:Ljava/lang/Object;

    .line 8
    .line 9
    iput p4, p0, Lׅ/i50;->A:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/i50;->В:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/i50;->A:I

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/i50;->х:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/i50;->А:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/i50;->B:Ljava/lang/String;

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    :try_start_0
    check-cast v2, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-static {v4, v3, v2, v1}, Lׅ/l50;->B(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Lׅ/k50;

    .line 17
    .line 18
    .line 19
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    new-instance v0, Lׅ/k50;

    .line 22
    .line 23
    const/4 v1, -0x3

    .line 24
    invoke-direct {v0, v1}, Lׅ/k50;-><init>(I)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-object v0

    .line 28
    :pswitch_0
    check-cast v2, Lׅ/e50;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    new-array v5, v0, [Ljava/lang/Object;

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    aput-object v2, v5, v6

    .line 35
    .line 36
    new-instance v2, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    aget-object v0, v5, v6

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-static {v2}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v4, v3, v0, v1}, Lׅ/l50;->B(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Lׅ/k50;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
