.class public LS9/j;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LV9/c;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(LS9/f;Ljava/lang/String;)LS9/f;
    .locals 0
    .annotation build LV9/c;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS9/f;->j(Ljava/lang/String;)LS9/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(LS9/a;Lio/objectbox/Cursor;)V
    .locals 0
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LS9/a<",
            "TT;>;",
            "Lio/objectbox/Cursor<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS9/a;->c(Lio/objectbox/Cursor;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c()V
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lio/objectbox/Transaction;->g:Z

    .line 3
    .line 4
    sput-boolean v0, Lio/objectbox/Cursor;->h:Z

    .line 5
    .line 6
    return-void
.end method

.method public static d(Lio/objectbox/BoxStore;)Lio/objectbox/Transaction;
    .locals 1
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-object p0, p0, Lio/objectbox/BoxStore;->p:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/objectbox/Transaction;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lio/objectbox/Transaction;->e()V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "No active transaction"

    .line 18
    .line 19
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0
.end method

.method public static e(LS9/a;)Lio/objectbox/Cursor;
    .locals 0
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LS9/a<",
            "TT;>;)",
            "Lio/objectbox/Cursor<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/a;->j()Lio/objectbox/Cursor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(LS9/a;)J
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LS9/a<",
            "TT;>;)J"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/a;->j()Lio/objectbox/Cursor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lio/objectbox/Cursor;->a0()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public static g(Lio/objectbox/Transaction;)J
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/Transaction;->m()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static h(LS9/a;)Lio/objectbox/Cursor;
    .locals 0
    .annotation build LV9/c;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LS9/a<",
            "TT;>;)",
            "Lio/objectbox/Cursor<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS9/a;->x()Lio/objectbox/Cursor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static i(Lio/objectbox/BoxStore;Lea/g;)V
    .locals 0
    .param p1    # Lea/g;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build LV9/c;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/BoxStore;->v3(Lea/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
