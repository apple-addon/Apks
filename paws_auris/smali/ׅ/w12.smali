.class public final Lׅ/w12;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nt0;


# instance fields
.field public final synthetic B:Lcom/google/android/material/appbar/MaterialToolbar;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/appbar/MaterialToolbar;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/w12;->B:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public P(Lׅ/ot0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/w12;->B:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/i2;->с:Lׅ/f2;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/f2;->С:Lׅ/c2;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/au0;->B()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p1, Lcom/google/android/material/appbar/MaterialToolbar;->r:Lׅ/ft0;

    .line 21
    .line 22
    iget-object p1, p1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lׅ/hu0;

    .line 41
    .line 42
    check-cast v0, Lׅ/w70;

    .line 43
    .line 44
    iget-object v0, v0, Lׅ/w70;->В:Landroidx/fragment/app/A;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroidx/fragment/app/A;->O()Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-void
.end method

.method public Х(Lׅ/ot0;Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/w12;->B:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method
