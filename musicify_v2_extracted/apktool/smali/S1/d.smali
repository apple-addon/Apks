.class public final LS1/d;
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
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LS1/H;

.field public final synthetic c:LH0/h;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Loi/a;LS1/H;LH0/h;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/d;->a:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, LS1/d;->b:LS1/H;

    .line 4
    .line 5
    iput-object p3, p0, LS1/d;->c:LH0/h;

    .line 6
    .line 7
    iput p4, p0, LS1/d;->d:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    iget p2, p0, LS1/d;->d:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget-object v0, p0, LS1/d;->c:LH0/h;

    .line 17
    .line 18
    iget-object v1, p0, LS1/d;->a:Loi/a;

    .line 19
    .line 20
    iget-object p0, p0, LS1/d;->b:LS1/H;

    .line 21
    .line 22
    invoke-static {v1, p0, v0, p1, p2}, LS1/j;->a(Loi/a;LS1/H;LH0/h;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
