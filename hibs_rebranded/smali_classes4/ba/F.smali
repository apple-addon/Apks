.class public final synthetic Lba/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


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
    iput-object p1, p0, Lba/F;->a:Lio/objectbox/query/Query;

    .line 5
    .line 6
    iput-wide p2, p0, Lba/F;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lba/F;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lba/F;->a:Lio/objectbox/query/Query;

    .line 2
    .line 3
    iget-wide v1, p0, Lba/F;->b:J

    .line 4
    .line 5
    iget-wide v3, p0, Lba/F;->c:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3, v4}, Lio/objectbox/query/Query;->s(Lio/objectbox/query/Query;JJ)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
