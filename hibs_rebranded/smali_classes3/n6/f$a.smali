.class public Ln6/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/f;->h(IILn6/a$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ln6/a$a;

.field public final synthetic b:Ln6/f;


# direct methods
.method public constructor <init>(Ln6/f;Ln6/a$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ln6/f$a;->b:Ln6/f;

    .line 2
    .line 3
    iput-object p2, p0, Ln6/f$a;->a:Ln6/a$a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ln6/f$a;->b:Ln6/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ln6/f;->j(Ln6/f;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ln6/f$a;->a:Ln6/a$a;

    .line 8
    .line 9
    iget-object v1, p0, Ln6/f$a;->b:Ln6/f;

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Ln6/a$a;->b(Ln6/a;Lc6/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ln6/f$a;->b:Ln6/f;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-static {v0, v1}, Ln6/f;->j(Ln6/f;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ln6/f$a;->a:Ln6/a$a;

    .line 8
    .line 9
    iget-object v1, p0, Ln6/f$a;->b:Ln6/f;

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Ln6/a$a;->a(Ln6/a;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ln6/f$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
