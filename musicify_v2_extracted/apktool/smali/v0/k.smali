.class public final Lv0/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lv0/b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/ArrayList;

.field public e:LQ/j;


# direct methods
.method public constructor <init>(Loi/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lv0/k;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lv0/k;->b:Loi/a;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, LI/e;->a(F)LI/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lv0/k;->c:LI/c;

    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lv0/k;->d:Ljava/util/ArrayList;

    .line 21
    .line 22
    return-void
.end method
