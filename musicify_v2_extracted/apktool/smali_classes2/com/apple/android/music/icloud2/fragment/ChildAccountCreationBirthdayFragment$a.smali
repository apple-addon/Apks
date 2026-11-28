.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;->s1(Lz0/n;I)V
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
.field public final synthetic a:Ljava/util/Date;

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;


# direct methods
.method public constructor <init>(Ljava/util/Date;Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;->a:Ljava/util/Date;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;->b:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;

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
    goto :goto_3

    .line 26
    :cond_1
    :goto_0
    const p1, 0x7f140374

    .line 27
    .line 28
    .line 29
    invoke-static {v4, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;->a:Ljava/util/Date;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    :goto_1
    move v1, p2

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    const/4 p2, 0x0

    .line 41
    goto :goto_1

    .line 42
    :goto_2
    const p2, -0x76d1bca7

    .line 43
    .line 44
    .line 45
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment$a;->b:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;

    .line 53
    .line 54
    invoke-interface {v4, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    or-int/2addr p2, v2

    .line 59
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 66
    .line 67
    if-ne v2, p2, :cond_4

    .line 68
    .line 69
    :cond_3
    new-instance v2, Lb9/h;

    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    invoke-direct {v2, p1, p2, p0}, Lb9/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    move-object v3, v2

    .line 79
    check-cast v3, Loi/a;

    .line 80
    .line 81
    invoke-interface {v4}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    const/4 v5, 0x0

    .line 86
    const/4 v6, 0x4

    .line 87
    invoke-static/range {v0 .. v6}, La9/o;->a(Ljava/lang/String;ZILoi/a;Lz0/n;II)V

    .line 88
    .line 89
    .line 90
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method
