.class public final synthetic Lba/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/objectbox/query/Query;

.field public final synthetic b:Lba/S;


# direct methods
.method public synthetic constructor <init>(Lio/objectbox/query/Query;Lba/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lba/H;->a:Lio/objectbox/query/Query;

    .line 5
    .line 6
    iput-object p2, p0, Lba/H;->b:Lba/S;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lba/H;->a:Lio/objectbox/query/Query;

    .line 2
    .line 3
    iget-object v1, p0, Lba/H;->b:Lba/S;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/objectbox/query/Query;->g(Lio/objectbox/query/Query;Lba/S;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
