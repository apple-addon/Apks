.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment$a;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$FlowScaffold"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    new-instance p1, Lcom/apple/android/music/icloud2/fragment/e;

    .line 34
    .line 35
    iget-object p3, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment$a;->a:Lz0/t0;

    .line 36
    .line 37
    invoke-direct {p1, p3}, Lcom/apple/android/music/icloud2/fragment/e;-><init>(Lz0/t0;)V

    .line 38
    .line 39
    .line 40
    const p3, 0x38ccf6a5

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-static {p3, v0, p1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance p3, Lcom/apple/android/music/icloud2/fragment/f;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment$a;->b:Lz0/t0;

    .line 51
    .line 52
    invoke-direct {p3, p0}, Lcom/apple/android/music/icloud2/fragment/f;-><init>(Lz0/t0;)V

    .line 53
    .line 54
    .line 55
    const p0, -0x6c0fec83

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v0, p3, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p3, Lcom/apple/android/music/icloud2/fragment/d;

    .line 63
    .line 64
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/icloud2/fragment/d;-><init>(LH0/h;LH0/h;)V

    .line 65
    .line 66
    .line 67
    const p0, -0x25a836b

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, p3, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const/16 p1, 0x30

    .line 75
    .line 76
    const/4 p3, 0x0

    .line 77
    invoke-static {p3, p0, p2, p1, v0}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 78
    .line 79
    .line 80
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
