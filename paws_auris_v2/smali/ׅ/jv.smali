.class public final Lׅ/jv;
.super Lׅ/vk1;
.source "_"

# interfaces
.implements Lׅ/iv;


# instance fields
.field public final p:Lׅ/hv;


# direct methods
.method public constructor <init>(Lׅ/ju;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, v0}, Lׅ/ws;-><init>(Lׅ/ju;I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Lׅ/hv;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lׅ/hv;-><init>(Lׅ/of;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/jv;->p:Lׅ/hv;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A(JZI)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/vk1;->A(JZI)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/jv;->p:Lׅ/hv;

    .line 5
    .line 6
    invoke-virtual {p1, p4}, Lׅ/hv;->B(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final X()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jv;->p:Lׅ/hv;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/hv;->В()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 8
    .line 9
    return-void
.end method

.method public final y(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jv;->p:Lׅ/hv;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/hv;->А(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
