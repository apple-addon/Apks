.class public LT9/e$a;
.super Landroidx/paging/DataSource$Factory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Item:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/DataSource$Factory<",
        "Ljava/lang/Integer;",
        "TItem;>;"
    }
.end annotation


# instance fields
.field public final a:Lio/objectbox/query/Query;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/objectbox/query/Query<",
            "TItem;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/objectbox/query/Query;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/Query<",
            "TItem;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/paging/DataSource$Factory;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT9/e$a;->a:Lio/objectbox/query/Query;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Landroidx/paging/DataSource;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/DataSource<",
            "Ljava/lang/Integer;",
            "TItem;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, LT9/e;

    .line 2
    .line 3
    iget-object v1, p0, LT9/e$a;->a:Lio/objectbox/query/Query;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LT9/e;-><init>(Lio/objectbox/query/Query;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
