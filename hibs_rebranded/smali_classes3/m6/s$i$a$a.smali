.class public Lm6/s$i$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s$i$a;->a(Lc6/b;)V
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
.field public final synthetic a:Lm6/s$i$a;


# direct methods
.method public constructor <init>(Lm6/s$i$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$i$a$a;->a:Lm6/s$i$a;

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
    iget-object v0, p0, Lm6/s$i$a$a;->a:Lm6/s$i$a;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 4
    .line 5
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {v0, p1}, Lc6/f;->n(Landroid/content/Context;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lm6/s$i$a$a;->a:Lm6/s$i$a;

    .line 19
    .line 20
    iget-object p1, p1, Lm6/s$i$a;->a:Lm6/s$i;

    .line 21
    .line 22
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {p1, v0}, Lm6/s;->i2(Lm6/s;Z)V

    .line 26
    .line 27
    .line 28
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
    invoke-virtual {p0, p1}, Lm6/s$i$a$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
