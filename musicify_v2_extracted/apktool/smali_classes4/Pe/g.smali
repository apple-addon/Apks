.class public final LPe/g;
.super LPe/b;
.source "MusicApp"


# instance fields
.field public final synthetic a:LVe/l;

.field public final synthetic b:LPe/a;


# direct methods
.method public constructor <init>(LPe/a;LVe/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPe/g;->b:LPe/a;

    .line 2
    .line 3
    iput-object p2, p0, LPe/g;->a:LVe/l;

    .line 4
    .line 5
    invoke-direct {p0}, LPe/b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/location/LocationResult;)V
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/google/android/gms/location/LocationResult;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroid/location/Location;

    .line 18
    .line 19
    :goto_0
    iget-object v0, p0, LPe/g;->a:LVe/l;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LPe/g;->b:LPe/a;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, LPe/a;->f(LPe/g;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
