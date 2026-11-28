.class public Lw5/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw5/b;->k(Lw5/b$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw5/b$d;

.field public final synthetic b:Lw5/b;


# direct methods
.method public constructor <init>(Lw5/b;Lw5/b$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw5/b$a;->b:Lw5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lw5/b$a;->a:Lw5/b$d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw5/b$a;->b(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ly4/r;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lw5/b$a;->b:Lw5/b;

    .line 2
    .line 3
    iget-object v0, p0, Lw5/b$a;->a:Lw5/b$d;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lw5/b;->k(Lw5/b$d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lw5/b$a;->a:Lw5/b$d;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-interface {p2, p1, v0}, Lw5/b$d;->a(Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    iget-object v0, p0, Lw5/b$a;->a:Lw5/b$d;

    .line 2
    .line 3
    const-string v1, "0%"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {v0, v1, v2}, Lw5/b$d;->a(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
