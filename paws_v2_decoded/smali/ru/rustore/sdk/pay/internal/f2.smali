.class public final Lru/rustore/sdk/pay/internal/f2;
.super Lׅ/ta1;
.source "_"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Lru/rustore/sdk/pay/internal/m2;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/m2;)V
    .locals 1

    .line 1
    const-string v0, "bankApps"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onBankAppClick"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lׅ/ta1;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/f2;->a:Ljava/util/ArrayList;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/f2;->b:Lru/rustore/sdk/pay/internal/m2;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f2;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final onBindViewHolder(Lׅ/gb1;I)V
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/e2;

    .line 2
    .line 3
    const-string v0, "viewHolder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f2;->a:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lru/rustore/sdk/pay/internal/y1;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lru/rustore/sdk/pay/internal/e2;->a(Lru/rustore/sdk/pay/internal/y1;)V

    .line 17
    .line 18
    .line 19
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
    new-instance p2, Lru/rustore/sdk/pay/internal/e2;

    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f2;->b:Lru/rustore/sdk/pay/internal/m2;

    .line 9
    .line 10
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/e2;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/m2;)V

    .line 11
    .line 12
    .line 13
    return-object p2
.end method
