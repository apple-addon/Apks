.class public abstract Lio/objectbox/query/a;
.super Lba/Q;
.source "SourceFile"

# interfaces
.implements Lba/C;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$i;,
        Lio/objectbox/query/a$b;,
        Lio/objectbox/query/a$k;,
        Lio/objectbox/query/a$m;,
        Lio/objectbox/query/a$n;,
        Lio/objectbox/query/a$o;,
        Lio/objectbox/query/a$l;,
        Lio/objectbox/query/a$d;,
        Lio/objectbox/query/a$c;,
        Lio/objectbox/query/a$f;,
        Lio/objectbox/query/a$h;,
        Lio/objectbox/query/a$g;,
        Lio/objectbox/query/a$e;,
        Lio/objectbox/query/a$j;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lba/Q<",
        "TT;>;",
        "Lba/C<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LS9/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>(LS9/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lba/Q;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lba/Q;->a(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public alias(Ljava/lang/String;)Lba/P;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lba/P<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lio/objectbox/query/a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic b(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lba/Q;->b(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Lio/objectbox/query/QueryBuilder;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lio/objectbox/query/a;->d(Lio/objectbox/query/QueryBuilder;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/query/a;->b:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lio/objectbox/query/a;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lio/objectbox/query/QueryBuilder;->C0(Ljava/lang/String;)Lio/objectbox/query/QueryBuilder;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public abstract d(Lio/objectbox/query/QueryBuilder;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation
.end method
