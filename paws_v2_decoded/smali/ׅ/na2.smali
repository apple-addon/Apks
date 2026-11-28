.class public Lׅ/na2;
.super Lׅ/ma2;
.source "_"


# instance fields
.field public K:Lׅ/jf0;


# direct methods
.method public constructor <init>(Lׅ/ua2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/ma2;-><init>(Lׅ/ua2;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lׅ/na2;->K:Lׅ/jf0;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public B()Lׅ/ua2;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ma2;->А:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, v0}, Lׅ/ua2;->X(Landroid/view/View;Landroid/view/WindowInsets;)Lׅ/ua2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final X()Lׅ/jf0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/na2;->K:Lׅ/jf0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ma2;->А:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetTop()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetRight()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v1, v2, v3, v0}, Lׅ/jf0;->В(IIII)Lׅ/jf0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lׅ/na2;->K:Lׅ/jf0;

    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lׅ/na2;->K:Lׅ/jf0;

    .line 30
    .line 31
    return-object v0
.end method

.method public y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ma2;->А:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public А()Lׅ/ua2;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ma2;->А:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, v0}, Lׅ/ua2;->X(Landroid/view/View;Landroid/view/WindowInsets;)Lׅ/ua2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public Н(Lׅ/jf0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/na2;->K:Lׅ/jf0;

    .line 2
    .line 3
    return-void
.end method
