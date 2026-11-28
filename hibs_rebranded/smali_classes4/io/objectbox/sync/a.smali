.class public final Lio/objectbox/sync/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/sync/a$a;
    }
.end annotation


# instance fields
.field public final a:Lfa/a;

.field public final b:Lio/objectbox/BoxStore;

.field public c:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lea/h;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lga/e;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public f:Lga/b;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public g:Lio/objectbox/sync/listener/SyncChangeListener;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public h:Lga/c;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public i:Lga/f;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public j:Lga/d;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public k:[Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public l:Z

.field public m:Lio/objectbox/sync/a$a;


# direct methods
.method public constructor <init>(Lio/objectbox/BoxStore;Lea/h;)V
    .locals 1
    .param p2    # Lea/h;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build LV9/c;
    .end annotation

    .line 1
    const/4 v0, 0x0

    if-nez p2, :cond_0

    move-object p2, v0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    :goto_0
    invoke-direct {p0, p1, v0, p2}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)V
    .locals 0
    .param p3    # Lea/h;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build LV9/c;
    .end annotation

    .line 3
    if-nez p3, :cond_0

    const/4 p3, 0x0

    goto :goto_0

    .line 4
    :cond_0
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/BoxStore;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lea/h;",
            ">;)V"
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    sget-object v0, Lio/objectbox/sync/a$a;->b:Lio/objectbox/sync/a$a;

    iput-object v0, p0, Lio/objectbox/sync/a;->m:Lio/objectbox/sync/a$a;

    .line 9
    const-string v0, "BoxStore is required."

    invoke-virtual {p0, p1, v0}, Lio/objectbox/sync/a;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "Sync credentials are required."

    invoke-virtual {p0, p3, v0}, Lio/objectbox/sync/a;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iput-object p1, p0, Lio/objectbox/sync/a;->b:Lio/objectbox/BoxStore;

    .line 12
    iput-object p2, p0, Lio/objectbox/sync/a;->c:Ljava/lang/String;

    .line 13
    iput-object p3, p0, Lio/objectbox/sync/a;->d:Ljava/util/List;

    .line 14
    invoke-static {}, Lio/objectbox/sync/a;->e()V

    .line 15
    invoke-static {}, Lfa/a;->a()Lfa/a;

    move-result-object p1

    iput-object p1, p0, Lio/objectbox/sync/a;->a:Lfa/a;

    return-void
.end method

.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)V
    .locals 0
    .param p3    # [Lea/h;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation build LV9/c;
    .end annotation

    .line 5
    if-nez p3, :cond_0

    const/4 p3, 0x0

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lio/objectbox/sync/a;-><init>(Lio/objectbox/BoxStore;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public static e()V
    .locals 2

    .line 1
    invoke-static {}, Lio/objectbox/BoxStore;->e3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lio/objectbox/exception/FeatureNotAvailableException;

    .line 9
    .line 10
    const-string v1, "This library does not include ObjectBox Sync. Please visit https://objectbox.io/sync/ for options."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lio/objectbox/exception/FeatureNotAvailableException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method


# virtual methods
.method public a()Lea/g;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/a;->b:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/objectbox/BoxStore;->J1()Lea/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lio/objectbox/sync/a;->c:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "Sync Server URL is required."

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lio/objectbox/sync/a;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lio/objectbox/sync/SyncClientImpl;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lio/objectbox/sync/SyncClientImpl;-><init>(Lio/objectbox/sync/a;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v1, "The given store is already associated with a Sync client, close it first."

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public b()Lea/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/a;->a()Lea/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lea/g;->start()V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public c(Lio/objectbox/sync/listener/SyncChangeListener;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->g:Lio/objectbox/sync/listener/SyncChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public f(Lga/b;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->f:Lga/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Lga/c;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->h:Lga/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lga/d;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->j:Lga/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Lga/e;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->e:Lga/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public j(Lio/objectbox/sync/a$a;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->m:Lio/objectbox/sync/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public k(Ljava/lang/String;)Lio/objectbox/sync/a;
    .locals 0
    .annotation build LV9/c;
    .end annotation

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Ljava/lang/String;
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Sync Server URL is null."

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lio/objectbox/sync/a;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lio/objectbox/sync/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-object v0
.end method

.method public m(Lga/f;)Lio/objectbox/sync/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/a;->i:Lga/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public n([Ljava/lang/String;)Lio/objectbox/sync/a;
    .locals 1

    .line 1
    array-length v0, p1

    .line 2
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    check-cast p1, [Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lio/objectbox/sync/a;->k:[Ljava/lang/String;

    .line 9
    .line 10
    return-object p0
.end method

.method public o()Lio/objectbox/sync/a;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/objectbox/sync/a;->l:Z

    .line 3
    .line 4
    return-object p0
.end method
