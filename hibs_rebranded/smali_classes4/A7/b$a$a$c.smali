.class public LA7/b$a$a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/b$a$a;->W()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/b$a$a;


# direct methods
.method public constructor <init>(LA7/b$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$a$a$c;->a:LA7/b$a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b$a$a$c;->a:LA7/b$a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LA7/d;->resume()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LA7/b$a$a$c;->a:LA7/b$a$a;

    .line 9
    .line 10
    invoke-static {v0, p1}, LA7/b$a$a;->Z(LA7/b$a$a;Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, LA7/b$a$a$c;->a:LA7/b$a$a;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p1, LA7/b$a$a;->y:Z

    .line 18
    .line 19
    invoke-virtual {p1}, LA7/b$a$a;->W()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
