.class public Lu7/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/b;->l(Lu7/u;)Lu7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lu7/u;

.field public final synthetic b:Lu7/b;


# direct methods
.method public constructor <init>(Lu7/b;Lu7/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/b$c;->b:Lu7/b;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/b$c;->a:Lu7/u;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lu7/b;Ls7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lu7/b$c;->a:Lu7/u;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-interface {p2, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
