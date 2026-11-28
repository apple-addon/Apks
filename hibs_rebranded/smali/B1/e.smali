.class public final synthetic LB1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LB1/i$c;

.field public final synthetic b:J

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LB1/i$c;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB1/e;->a:LB1/i$c;

    .line 5
    .line 6
    iput-wide p2, p0, LB1/e;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LB1/e;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LB1/e;->a:LB1/i$c;

    .line 2
    .line 3
    iget-wide v1, p0, LB1/e;->b:J

    .line 4
    .line 5
    iget-wide v3, p0, LB1/e;->c:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3, v4}, LB1/i;->c(LB1/i$c;JJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
