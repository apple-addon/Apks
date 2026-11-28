.class public final Lׅ/cw1;
.super Lׅ/mc1;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/s11;

.field public В:Z


# direct methods
.method public constructor <init>(Lׅ/s11;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/cw1;->B:Lׅ/s11;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lׅ/cw1;->В:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final B(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    return-void

    .line 7
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lׅ/cw1;->В:Z

    .line 9
    .line 10
    return-void
.end method

.method public final В(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lׅ/cw1;->В:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lׅ/cw1;->В:Z

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/cw1;->B:Lׅ/s11;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/s11;->f()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
