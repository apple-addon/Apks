.class public final Lwa/H$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/H$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lwa/H$a;


# direct methods
.method public constructor <init>(Lwa/H$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/H$a$a;->a:Lwa/H$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/H$a$a;->a:Lwa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/H$a;->a:Lja/f;

    .line 4
    .line 5
    invoke-interface {v0}, Lja/f;->onComplete()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/H$a$a;->a:Lwa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/H$a;->a:Lja/f;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/H$a$a;->a:Lwa/H$a;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/H$a;->b:Lsa/g;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lsa/g;->b(Loa/c;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
