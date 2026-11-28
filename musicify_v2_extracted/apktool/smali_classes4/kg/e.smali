.class public final synthetic Lkg/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkg/f$a;


# instance fields
.field public final synthetic a:Lkg/f;


# direct methods
.method public synthetic constructor <init>(Lkg/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkg/e;->a:Lkg/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lkg/e;->a:Lkg/f;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lkg/f;->h:LPg/b;

    .line 6
    .line 7
    invoke-interface {p0}, LPg/b;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LNg/e;

    .line 12
    .line 13
    invoke-virtual {p0}, LNg/e;->c()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    return-void
.end method
