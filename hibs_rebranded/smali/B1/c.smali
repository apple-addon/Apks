.class public final synthetic LB1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LB1/i;

.field public final synthetic b:LB1/i$c;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB1/c;->a:LB1/i;

    .line 5
    .line 6
    iput-object p2, p0, LB1/c;->b:LB1/i$c;

    .line 7
    .line 8
    iput-object p3, p0, LB1/c;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LB1/c;->d:Ljava/util/Set;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LB1/c;->a:LB1/i;

    .line 2
    .line 3
    iget-object v1, p0, LB1/c;->b:LB1/i$c;

    .line 4
    .line 5
    iget-object v2, p0, LB1/c;->c:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, LB1/c;->d:Ljava/util/Set;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LB1/i;->e(LB1/i;LB1/i$c;Ljava/util/List;Ljava/util/Set;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
