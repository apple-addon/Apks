.class public final Lׅ/g32;
.super Lׅ/e32;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/h32;

.field public final synthetic В:Lׅ/h9;


# direct methods
.method public constructor <init>(Lׅ/h32;Lׅ/h9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/g32;->B:Lׅ/h32;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/g32;->В:Lׅ/h9;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final х(Lׅ/d32;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/g32;->B:Lׅ/h32;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/h32;->A:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/g32;->В:Lׅ/h9;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lׅ/d32;->o(Lׅ/c32;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
