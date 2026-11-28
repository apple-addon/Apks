.class public final Loa/f$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Loa/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/C;

.field public final synthetic b:Loa/e;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;Loa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loa/f$e;->a:Landroidx/lifecycle/C;

    .line 5
    .line 6
    iput-object p2, p0, Loa/f$e;->b:Loa/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Loa/f$e;->a:Landroidx/lifecycle/C;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Loa/f$e;->b:Loa/e;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
