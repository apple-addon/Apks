.class public final Landroidx/lifecycle/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/u;

.field public final synthetic b:Lk5/c;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Lk5/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/s;->a:Landroidx/lifecycle/u;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/lifecycle/s;->b:Lk5/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Landroidx/lifecycle/s;->a:Landroidx/lifecycle/u;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Landroidx/lifecycle/s;->b:Lk5/c;

    .line 11
    .line 12
    invoke-virtual {p0}, Lk5/c;->d()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
