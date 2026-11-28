.class public LA7/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/b;


# direct methods
.method public constructor <init>(LA7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$a;->a:LA7/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public I(Lr7/A;)V
    .locals 1

    .line 1
    new-instance v0, LA7/b$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LA7/b$a$a;-><init>(LA7/b$a;Lr7/A;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LA7/d;->setSocket(Lr7/A;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lr7/I;->resume()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public l(Lr7/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b$a;->a:LA7/b;

    .line 2
    .line 3
    iget-object v0, v0, LA7/b;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b$a;->a:LA7/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LA7/b;->B(LA7/b;Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
