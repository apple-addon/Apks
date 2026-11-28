.class public final synthetic Lba/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/a;


# instance fields
.field public final synthetic a:Lio/objectbox/query/Query;


# direct methods
.method public synthetic constructor <init>(Lio/objectbox/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lba/M;->a:Lio/objectbox/query/Query;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(J)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lba/M;->a:Lio/objectbox/query/Query;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lio/objectbox/query/Query;->f(Lio/objectbox/query/Query;J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
