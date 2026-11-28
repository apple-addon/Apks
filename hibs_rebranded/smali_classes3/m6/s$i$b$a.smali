.class public Lm6/s$i$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s$i$b;->a(Lc6/b;)V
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
.field public final synthetic a:Lm6/s$i$b;


# direct methods
.method public constructor <init>(Lm6/s$i$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$i$b$a;->a:Lm6/s$i$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/s$i$b$a;->a:Lm6/s$i$b;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 4
    .line 5
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 6
    .line 7
    invoke-static {v0}, Lm6/s;->g2(Lm6/s;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lm6/s$i$b$a;->a:Lm6/s$i$b;

    .line 11
    .line 12
    iget-object v0, v0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 13
    .line 14
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {v0, p1}, Lc6/f;->n(Landroid/content/Context;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lm6/s$i$b$a;->a:Lm6/s$i$b;

    .line 28
    .line 29
    iget-object p1, p1, Lm6/s$i$b;->a:Lm6/s$i;

    .line 30
    .line 31
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-static {p1, v0}, Lm6/s;->i2(Lm6/s;Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$i$b$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
