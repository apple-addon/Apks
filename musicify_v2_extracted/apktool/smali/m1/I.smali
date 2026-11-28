.class public final Lm1/I;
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
.field public final synthetic a:LO0/i;

.field public final synthetic b:LH0/h;

.field public final synthetic c:Lm1/a0;


# direct methods
.method public constructor <init>(LO0/i;LH0/h;Lm1/a0;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/I;->a:LO0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/I;->b:LH0/h;

    .line 4
    .line 5
    iput-object p3, p0, Lm1/I;->c:Lm1/a0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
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
    const/16 p2, 0x31

    .line 9
    .line 10
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    iget-object v0, p0, Lm1/I;->b:LH0/h;

    .line 15
    .line 16
    iget-object v1, p0, Lm1/I;->c:Lm1/a0;

    .line 17
    .line 18
    iget-object p0, p0, Lm1/I;->a:LO0/i;

    .line 19
    .line 20
    invoke-static {p0, v0, v1, p1, p2}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
