.class public final Lle/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lke/h$a;


# instance fields
.field public final synthetic a:Lae/l;

.field public final synthetic b:Lle/r;


# direct methods
.method public constructor <init>(Lle/r;Lae/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lle/f0;->a:Lae/l;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lle/f0;->b:Lle/r;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/common/api/Status;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lle/f0;->b:Lle/r;

    .line 2
    .line 3
    iget-object p1, p1, Lle/r;->a:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lle/f0;->a:Lae/l;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
