.class public final Lcom/apple/android/music/ui/modal/A0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/ui/modal/A0;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/A0$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/A0$a;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LRb/n;->f:Lz0/E1;

    .line 27
    .line 28
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lbc/f;

    .line 33
    .line 34
    iget-object v1, p1, Lbc/f;->a:La0/g;

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/ui/modal/z0;

    .line 37
    .line 38
    iget-object p2, p0, Lcom/apple/android/music/ui/modal/A0$a;->a:Ljava/lang/String;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/A0$a;->b:Loi/a;

    .line 41
    .line 42
    invoke-direct {p1, p2, p0}, Lcom/apple/android/music/ui/modal/z0;-><init>(Ljava/lang/String;Loi/a;)V

    .line 43
    .line 44
    .line 45
    const p0, -0x40778ff5

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-static {p0, p2, p1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    const/high16 v7, 0x30000

    .line 54
    .line 55
    const/16 v8, 0x1d

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    const/4 v2, 0x0

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-static/range {v0 .. v8}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 62
    .line 63
    .line 64
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
