.class public final Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->s1(LSa/x;Lz0/n;I)V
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
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LSa/x;

.field public final synthetic c:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

.field public final synthetic d:LSa/w;

.field public final synthetic e:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/util/List;LSa/x;Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;LSa/w;[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;",
            "LSa/x;",
            "Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;",
            "LSa/w;",
            "[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->b:LSa/x;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->c:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->d:LSa/w;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->e:[Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->b:LSa/x;

    .line 26
    .line 27
    iget-object p2, p2, LSa/x;->b:Ljava/lang/String;

    .line 28
    .line 29
    const v0, 0x21f3a26f

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->c:Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 36
    .line 37
    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->d:LSa/w;

    .line 42
    .line 43
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    or-int/2addr v1, v3

    .line 48
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->e:[Ljava/lang/String;

    .line 49
    .line 50
    invoke-interface {p1, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    or-int/2addr v1, v4

    .line 55
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-nez v1, :cond_2

    .line 60
    .line 61
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    if-ne v4, v1, :cond_3

    .line 64
    .line 65
    :cond_2
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/d0;

    .line 66
    .line 67
    const/4 v1, 0x1

    .line 68
    invoke-direct {v4, v1, v2, v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/d0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    check-cast v4, Loi/l;

    .line 75
    .line 76
    invoke-interface {p1}, Lz0/n;->J()V

    .line 77
    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;->a:Ljava/util/List;

    .line 81
    .line 82
    invoke-static {p0, p2, v4, p1, v0}, LSb/x2;->a(Ljava/util/List;Ljava/io/Serializable;Loi/l;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
