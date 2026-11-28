.class public Lm6/s$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s;->A2()V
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
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$d;->a:Lm6/s;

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
    iget-object v0, p0, Lm6/s$d;->a:Lm6/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lc6/f;->u(Landroid/content/Context;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lm6/s$d;->a:Lm6/s;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {p1, v0}, Lm6/s;->i2(Lm6/s;Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lm6/s$d;->a:Lm6/s;

    .line 21
    .line 22
    invoke-static {p1, v0}, Lm6/s;->H1(Lm6/s;Z)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/s$d;->a:Lm6/s;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lc6/f;->a(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lm6/s$d;->a:Lm6/s;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0}, Lm6/s;->i2(Lm6/s;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lm6/s$d;->a:Lm6/s;

    .line 17
    .line 18
    invoke-static {p1, v0}, Lm6/s;->H1(Lm6/s;Z)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$d;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
