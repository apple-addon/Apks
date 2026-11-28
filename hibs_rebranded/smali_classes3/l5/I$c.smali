.class public Ll5/I$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/b$p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/I;->F(Lp4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp4/b$p<",
        "Lt4/c2;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp4/c;

.field public final synthetic b:Ll5/I;


# direct methods
.method public constructor <init>(Ll5/I;Lp4/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll5/I$c;->b:Ll5/I;

    .line 2
    .line 3
    iput-object p2, p0, Ll5/I$c;->a:Lp4/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lt4/c2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/I$c;->a:Lp4/c;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lp4/c;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/I$c;->a:Lp4/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, p1, v1}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lt4/c2;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/I$c;->a(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
