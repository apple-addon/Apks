.class public final synthetic Lk5/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lk5/x$c;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lp4/c;


# direct methods
.method public synthetic constructor <init>(Lk5/x$c;Ljava/util/List;Lp4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk5/A;->a:Lk5/x$c;

    .line 5
    .line 6
    iput-object p2, p0, Lk5/A;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lk5/A;->c:Lp4/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lk5/A;->a:Lk5/x$c;

    .line 2
    .line 3
    iget-object v1, p0, Lk5/A;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lk5/A;->c:Lp4/c;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lk5/x$c;->d(Lk5/x$c;Ljava/util/List;Lp4/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
