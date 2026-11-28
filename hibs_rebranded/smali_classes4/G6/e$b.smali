.class public LG6/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/e;->d(LG6/h;LG6/e$k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG6/h;

.field public final synthetic b:LG6/e$k;


# direct methods
.method public constructor <init>(LG6/h;LG6/e$k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LG6/e$b;->a:LG6/h;

    .line 2
    .line 3
    iput-object p2, p0, LG6/e$b;->b:LG6/e$k;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, LG6/e$b;->a:LG6/h;

    .line 2
    .line 3
    invoke-static {v0}, LG6/e;->e(LG6/h;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, LG6/g;->k()LG6/g;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v1, v2}, LG6/g;->t(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LG6/e$b;->b:LG6/e$k;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, LG6/e$k;->b(Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
