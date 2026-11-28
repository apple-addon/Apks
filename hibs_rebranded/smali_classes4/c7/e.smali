.class public final synthetic Lc7/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lc7/m;

.field public final synthetic b:Le7/a;


# direct methods
.method public synthetic constructor <init>(Lc7/m;Le7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc7/e;->a:Lc7/m;

    .line 5
    .line 6
    iput-object p2, p0, Lc7/e;->b:Le7/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc7/e;->a:Lc7/m;

    .line 2
    .line 3
    iget-object v1, p0, Lc7/e;->b:Le7/a;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lc7/m;->i(Lc7/m;Le7/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
