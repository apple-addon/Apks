.class public final LH/k0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LO0/i;

.field public final synthetic c:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LH0/h;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(LI/C0;LO0/i;LI/E;Loi/l;LH0/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/k0;->a:LI/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH/k0;->b:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, LH/k0;->c:LI/E;

    .line 6
    .line 7
    iput-object p4, p0, LH/k0;->d:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, LH/k0;->e:LH0/h;

    .line 10
    .line 11
    iput p6, p0, LH/k0;->f:I

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH/k0;->f:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v4, p0, LH/k0;->e:LH0/h;

    .line 18
    .line 19
    iget-object v0, p0, LH/k0;->a:LI/C0;

    .line 20
    .line 21
    iget-object v1, p0, LH/k0;->b:LO0/i;

    .line 22
    .line 23
    iget-object v2, p0, LH/k0;->c:LI/E;

    .line 24
    .line 25
    iget-object v3, p0, LH/k0;->d:Loi/l;

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, LH/l0;->a(LI/C0;LO0/i;LI/E;Loi/l;LH0/h;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
