.class public final Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->s1(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;",
            "Lz0/t0<",
            "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$c;->a:Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$c;->b:Lz0/t0;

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
    const p1, -0x6d94195d

    .line 34
    .line 35
    .line 36
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$c;->a:Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 40
    .line 41
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$c;->b:Lz0/t0;

    .line 46
    .line 47
    invoke-interface {v4, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    or-int/2addr p2, v1

    .line 52
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-nez p2, :cond_2

    .line 57
    .line 58
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-ne v1, p2, :cond_3

    .line 61
    .line 62
    :cond_2
    new-instance v1, LK/k0;

    .line 63
    .line 64
    const/4 p2, 0x1

    .line 65
    invoke-direct {v1, p1, p2, p0}, LK/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    move-object v3, v1

    .line 72
    check-cast v3, Loi/a;

    .line 73
    .line 74
    invoke-interface {v4}, Lz0/n;->J()V

    .line 75
    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    const/4 v6, 0x6

    .line 79
    const/4 v1, 0x0

    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-static/range {v0 .. v6}, La9/o;->a(Ljava/lang/String;ZILoi/a;Lz0/n;II)V

    .line 82
    .line 83
    .line 84
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
