.class public final Lxh/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Lxh/Q;

.field public final synthetic b:Lxh/G;


# direct methods
.method public constructor <init>(Lxh/Q;Lxh/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxh/F;->a:Lxh/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lxh/F;->b:Lxh/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxh/F;->a:Lxh/Q;

    .line 2
    .line 3
    iget-object v0, v0, Lxh/Q;->d:Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    iget-object p0, p0, Lxh/F;->b:Lxh/G;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
