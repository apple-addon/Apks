.class public final synthetic Lba/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/a;


# instance fields
.field public final synthetic a:Lio/objectbox/query/Query;

.field public final synthetic b:J

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lio/objectbox/query/Query;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lba/I;->a:Lio/objectbox/query/Query;

    .line 5
    .line 6
    iput-wide p2, p0, Lba/I;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lba/I;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(J)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lba/I;->a:Lio/objectbox/query/Query;

    .line 2
    .line 3
    iget-wide v1, p0, Lba/I;->b:J

    .line 4
    .line 5
    iget-wide v3, p0, Lba/I;->c:J

    .line 6
    .line 7
    move-wide v5, p1

    .line 8
    invoke-static/range {v0 .. v6}, Lio/objectbox/query/Query;->k(Lio/objectbox/query/Query;JJJ)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
