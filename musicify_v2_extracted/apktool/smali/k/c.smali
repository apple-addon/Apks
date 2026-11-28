.class public final Lk/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lg/b;


# instance fields
.field public final synthetic a:Lk/d;


# direct methods
.method public constructor <init>(Lk/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk/c;->a:Lk/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Le/i;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lk/c;->a:Lk/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lk/f;->g()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Le/i;->d:Lk5/d;

    .line 11
    .line 12
    iget-object p0, p0, Lk5/d;->b:Lk5/c;

    .line 13
    .line 14
    const-string v0, "androidx:appcompat"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lk5/c;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lk/f;->j()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
