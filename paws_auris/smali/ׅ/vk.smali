.class public final Lׅ/vk;
.super Lׅ/r32;
.source "_"


# instance fields
.field public final synthetic B:Landroid/view/ViewGroup;

.field public В:Z


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/vk;->B:Landroid/view/ViewGroup;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lׅ/vk;->В:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vk;->B:Landroid/view/ViewGroup;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lׅ/v8;->p(Landroid/view/ViewGroup;Z)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lׅ/vk;->В:Z

    .line 9
    .line 10
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vk;->B:Landroid/view/ViewGroup;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lׅ/v8;->p(Landroid/view/ViewGroup;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final А()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/vk;->B:Landroid/view/ViewGroup;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lׅ/v8;->p(Landroid/view/ViewGroup;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final х(Lׅ/q32;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/vk;->В:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/vk;->B:Landroid/view/ViewGroup;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1}, Lׅ/v8;->p(Landroid/view/ViewGroup;Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p1, p0}, Lׅ/q32;->o(Lׅ/p32;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
