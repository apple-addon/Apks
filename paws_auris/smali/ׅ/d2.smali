.class public final Lׅ/d2;
.super Lׅ/f70;
.source "_"


# instance fields
.field public final synthetic р:Lׅ/e2;


# direct methods
.method public constructor <init>(Lׅ/e2;Lׅ/e2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/d2;->р:Lׅ/e2;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/f70;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/d2;->р:Lׅ/e2;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/e2;->y:Lׅ/f2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/f2;->с:Lׅ/kk2;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lׅ/f2;->у()Z

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method public final B()Lׅ/iv1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/d2;->р:Lׅ/e2;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/e2;->y:Lׅ/f2;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/f2;->С:Lׅ/c2;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lׅ/au0;->В()Lׅ/yt0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public final А()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/d2;->р:Lׅ/e2;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/e2;->y:Lׅ/f2;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/f2;->К()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
