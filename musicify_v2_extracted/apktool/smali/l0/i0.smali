.class public final synthetic Ll0/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/CancellationSignal$OnCancelListener;


# instance fields
.field public final synthetic a:Ll0/m1;


# direct methods
.method public synthetic constructor <init>(Ll0/m1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/i0;->a:Ll0/m1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCancel()V
    .locals 5

    .line 1
    iget-object p0, p0, Ll0/i0;->a:Ll0/m1;

    .line 2
    .line 3
    iget-object v0, p0, Ll0/m1;->a:Lk0/e;

    .line 4
    .line 5
    iget-object v1, p0, Ll0/m1;->b:Lb0/b1;

    .line 6
    .line 7
    sget-object v2, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 8
    .line 9
    iget-object v3, v0, Lk0/e;->b:Lk0/a;

    .line 10
    .line 11
    invoke-virtual {v3}, Lk0/a;->a()Ll0/n;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Ll0/n;->b()V

    .line 16
    .line 17
    .line 18
    iget-object v3, v0, Lk0/e;->b:Lk0/a;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    iput-object v4, v3, Lk0/a;->g:Lkotlin/Pair;

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Ll0/m1;->l(Lk0/a;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    invoke-static {v0, v1, p0, v2}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
