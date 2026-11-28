.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationStartFragment;",
        "Lb9/b;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic e:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->setChildAccountToCreate(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-super {p0, p1}, Lb9/b;->onCreate(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, -0x126721da

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f1403a5

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v0, 0x7f140787

    .line 15
    .line 16
    .line 17
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v2, 0x7a9c0fa6

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    and-int/lit8 v2, p2, 0xe

    .line 28
    .line 29
    xor-int/lit8 v2, v2, 0x6

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x4

    .line 33
    if-le v2, v4, :cond_0

    .line 34
    .line 35
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    :cond_0
    and-int/lit8 p2, p2, 0x6

    .line 42
    .line 43
    if-ne p2, v4, :cond_2

    .line 44
    .line 45
    :cond_1
    move p2, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p2, 0x0

    .line 48
    :goto_0
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-nez p2, :cond_3

    .line 53
    .line 54
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 55
    .line 56
    if-ne v2, p2, :cond_4

    .line 57
    .line 58
    :cond_3
    new-instance v2, LAa/f;

    .line 59
    .line 60
    const/4 p2, 0x3

    .line 61
    invoke-direct {v2, p0, p2}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    check-cast v2, Loi/a;

    .line 68
    .line 69
    invoke-interface {p1}, Lz0/n;->J()V

    .line 70
    .line 71
    .line 72
    new-instance v4, La9/i;

    .line 73
    .line 74
    invoke-direct {v4, v0, v3, v2}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 75
    .line 76
    .line 77
    sget-object v5, Lb9/D;->a:LH0/h;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    const/4 v3, 0x0

    .line 81
    const/high16 v7, 0x30000

    .line 82
    .line 83
    const/16 v8, 0x16

    .line 84
    .line 85
    move-object v6, p1

    .line 86
    invoke-static/range {v1 .. v8}, La9/m;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;LH0/h;Lz0/n;II)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v6}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    return-void
.end method
