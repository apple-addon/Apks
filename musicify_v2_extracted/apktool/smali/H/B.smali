.class public final LH/B;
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

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LO0/i;

.field public final synthetic d:LH/M0;

.field public final synthetic e:LH/O0;

.field public final synthetic f:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LH/m0;",
            "LH/m0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:LH0/h;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/B;->a:LI/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH/B;->b:Loi/l;

    .line 4
    .line 5
    iput-object p3, p0, LH/B;->c:LO0/i;

    .line 6
    .line 7
    iput-object p4, p0, LH/B;->d:LH/M0;

    .line 8
    .line 9
    iput-object p5, p0, LH/B;->e:LH/O0;

    .line 10
    .line 11
    iput-object p6, p0, LH/B;->f:Loi/p;

    .line 12
    .line 13
    iput-object p7, p0, LH/B;->g:LH0/h;

    .line 14
    .line 15
    iput p8, p0, LH/B;->h:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH/B;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v6, p0, LH/B;->g:LH0/h;

    .line 18
    .line 19
    iget-object v4, p0, LH/B;->e:LH/O0;

    .line 20
    .line 21
    iget-object v5, p0, LH/B;->f:Loi/p;

    .line 22
    .line 23
    iget-object v0, p0, LH/B;->a:LI/C0;

    .line 24
    .line 25
    iget-object v1, p0, LH/B;->b:Loi/l;

    .line 26
    .line 27
    iget-object v2, p0, LH/B;->c:LO0/i;

    .line 28
    .line 29
    iget-object v3, p0, LH/B;->d:LH/M0;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LH/S;->a(LI/C0;Loi/l;LO0/i;LH/M0;LH/O0;Loi/p;LH0/h;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
