.class public final Lru/rustore/sdk/pay/internal/f5;
.super Lׅ/ta1;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/pg;

.field public final b:Lׅ/m9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/pg;)V
    .locals 1

    .line 1
    const-string v0, "onCouponClick"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lׅ/ta1;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/f5;->a:Lru/rustore/sdk/pay/internal/pg;

    .line 10
    .line 11
    new-instance p1, Lru/rustore/sdk/pay/internal/o4;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lׅ/m9;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, Lׅ/m9;-><init>(Lׅ/ta1;Lׅ/st;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/f5;->b:Lׅ/m9;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f5;->b:Lׅ/m9;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final onBindViewHolder(Lׅ/gb1;I)V
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/d5;

    .line 2
    .line 3
    const-string v0, "viewHolder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f5;->b:Lׅ/m9;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lru/rustore/sdk/pay/internal/a5;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lru/rustore/sdk/pay/internal/d5;->a(Lru/rustore/sdk/pay/internal/a5;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;
    .locals 1

    .line 1
    const-string p2, "viewGroup"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Lru/rustore/sdk/pay/internal/d5;

    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f5;->a:Lru/rustore/sdk/pay/internal/pg;

    .line 9
    .line 10
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/d5;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/pg;)V

    .line 11
    .line 12
    .line 13
    return-object p2
.end method
