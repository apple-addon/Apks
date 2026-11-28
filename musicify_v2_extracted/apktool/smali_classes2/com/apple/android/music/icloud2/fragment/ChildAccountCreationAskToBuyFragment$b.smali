.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->s1(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, 0x7f140787

    .line 27
    .line 28
    .line 29
    invoke-static {v4, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget p1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->f:I

    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 36
    .line 37
    iget-object p2, p1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->e:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    xor-int/lit8 v1, p2, 0x1

    .line 50
    .line 51
    const p2, -0xf1ffa87

    .line 52
    .line 53
    .line 54
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment$b;->b:Lz0/t0;

    .line 62
    .line 63
    invoke-interface {v4, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    or-int/2addr p2, v2

    .line 68
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-nez p2, :cond_2

    .line 73
    .line 74
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v2, p2, :cond_3

    .line 77
    .line 78
    :cond_2
    new-instance v2, Lb9/d;

    .line 79
    .line 80
    const/4 p2, 0x0

    .line 81
    invoke-direct {v2, p1, p2, p0}, Lb9/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    move-object v3, v2

    .line 88
    check-cast v3, Loi/a;

    .line 89
    .line 90
    invoke-interface {v4}, Lz0/n;->J()V

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v5, 0x0

    .line 95
    const/4 v6, 0x4

    .line 96
    invoke-static/range {v0 .. v6}, La9/o;->a(Ljava/lang/String;ZILoi/a;Lz0/n;II)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
