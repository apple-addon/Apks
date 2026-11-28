.class public final Lm1/K0$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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

.field public final synthetic b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lm1/N0;",
            "LO1/a;",
            "Lm1/b0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public constructor <init>(LO0/i;Loi/p;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/p<",
            "-",
            "Lm1/N0;",
            "-",
            "LO1/a;",
            "+",
            "Lm1/b0;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm1/K0$b;->a:LO0/i;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/K0$b;->b:Loi/p;

    .line 4
    .line 5
    iput p3, p0, Lm1/K0$b;->c:I

    .line 6
    .line 7
    iput p4, p0, Lm1/K0$b;->d:I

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
    iget p2, p0, Lm1/K0$b;->c:I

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
    iget-object v0, p0, Lm1/K0$b;->b:Loi/p;

    .line 17
    .line 18
    iget v1, p0, Lm1/K0$b;->d:I

    .line 19
    .line 20
    iget-object p0, p0, Lm1/K0$b;->a:LO0/i;

    .line 21
    .line 22
    invoke-static {p0, v0, p1, p2, v1}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
