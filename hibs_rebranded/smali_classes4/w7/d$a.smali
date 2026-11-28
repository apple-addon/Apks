.class public Lw7/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/d;->s(Lr7/I;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu7/C<",
        "Lorg/w3c/dom/Document;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ls7/a;

.field public final synthetic b:Lw7/d;


# direct methods
.method public constructor <init>(Lw7/d;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/d$a;->b:Lw7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/d$a;->a:Ls7/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lorg/w3c/dom/Document;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/d$a;->b:Lw7/d;

    .line 2
    .line 3
    iput-object p2, v0, Lw7/d;->b:Lorg/w3c/dom/Document;

    .line 4
    .line 5
    iget-object p2, p0, Lw7/d$a;->a:Ls7/a;

    .line 6
    .line 7
    invoke-interface {p2, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lorg/w3c/dom/Document;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lw7/d$a;->a(Ljava/lang/Exception;Lorg/w3c/dom/Document;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
