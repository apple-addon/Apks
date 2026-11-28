.class public final synthetic Lce/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;


# instance fields
.field public final synthetic a:Lce/b;


# direct methods
.method public synthetic constructor <init>(Lce/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/M;->a:Lce/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    iget-object p0, p0, Lce/M;->a:Lce/b;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v0, Lce/d;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lce/d;-><init>(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lce/b;->m:Lce/d;

    .line 14
    .line 15
    return-void
.end method
