.class public Lׅ/ha2;
.super Lׅ/la2;
.source "_"


# instance fields
.field public final В:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/la2;-><init>()V

    .line 2
    invoke-static {}, Lׅ/is0;->B()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, Lׅ/ha2;->В:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(Lׅ/ua2;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lׅ/la2;-><init>(Lׅ/ua2;)V

    .line 4
    invoke-virtual {p1}, Lׅ/ua2;->Х()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, Lׅ/is0;->А(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lׅ/is0;->B()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lׅ/ha2;->В:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public A(Lׅ/jf0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ha2;->В:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/jf0;->B()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/WindowInsets$Builder;->setSystemWindowInsets(Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public B()Lׅ/ua2;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/la2;->В()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ha2;->В:Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1, v0}, Lׅ/ua2;->X(Landroid/view/View;Landroid/view/WindowInsets;)Lׅ/ua2;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v2, v0, Lׅ/ua2;->В:Lׅ/ta2;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Lׅ/ta2;->К([Lׅ/jf0;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public А(Lׅ/jf0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ha2;->В:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/jf0;->B()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Landroid/view/WindowInsets$Builder;->setStableInsets(Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method
