.class public final Lׅ/vw;
.super Lׅ/hm1;
.source "_"

# interfaces
.implements Lׅ/uw;


# instance fields
.field public final p:Lׅ/tw;


# direct methods
.method public constructor <init>(Lׅ/wv;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, v0}, Lׅ/gu;-><init>(Lׅ/wv;I)V

    .line 3
    .line 4
    .line 5
    new-instance p1, Lׅ/tw;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lׅ/tw;-><init>(Lׅ/nf;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/vw;->p:Lׅ/tw;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vw;->p:Lׅ/tw;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/tw;->В()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/hm1;->H:Z

    .line 8
    .line 9
    return-void
.end method

.method public final А(JZI)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/hm1;->А(JZI)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/vw;->p:Lׅ/tw;

    .line 5
    .line 6
    invoke-virtual {p1, p4}, Lׅ/tw;->B(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final у(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vw;->p:Lׅ/tw;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/tw;->А(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
