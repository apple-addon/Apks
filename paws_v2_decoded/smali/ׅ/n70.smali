.class public final Lׅ/n70;
.super Lׅ/e32;
.source "_"


# instance fields
.field public final synthetic A:Ljava/util/ArrayList;

.field public final synthetic B:Ljava/util/ArrayList;

.field public final synthetic А:Ljava/lang/Object;

.field public final synthetic В:Ljava/lang/Object;

.field public final synthetic х:Lׅ/o70;


# direct methods
.method public constructor <init>(Lׅ/o70;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/n70;->х:Lׅ/o70;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/n70;->В:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/n70;->B:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/n70;->А:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/n70;->A:Ljava/util/ArrayList;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/n70;->х:Lׅ/o70;

    .line 3
    .line 4
    iget-object v2, p0, Lׅ/n70;->В:Ljava/lang/Object;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    iget-object v3, p0, Lׅ/n70;->B:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1, v2, v3, v0}, Lׅ/o70;->O(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v2, p0, Lׅ/n70;->А:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/n70;->A:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3, v0}, Lׅ/o70;->O(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final х(Lׅ/d32;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lׅ/d32;->o(Lׅ/c32;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
