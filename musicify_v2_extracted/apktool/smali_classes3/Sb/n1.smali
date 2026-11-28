.class public final synthetic LSb/n1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:[Ljava/lang/String;

.field public final synthetic b:Lkotlin/jvm/internal/F;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Landroidx/fragment/app/o;

.field public final synthetic f:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>([Ljava/lang/String;Lkotlin/jvm/internal/F;Loi/a;Loi/a;Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/n1;->a:[Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LSb/n1;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, LSb/n1;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LSb/n1;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LSb/n1;->e:Landroidx/fragment/app/o;

    .line 13
    .line 14
    iput-object p6, p0, LSb/n1;->f:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 7

    .line 1
    const/4 p1, 0x1

    .line 2
    sget-object v0, Lcom/apple/android/music/utils/A0;->Companion:Lcom/apple/android/music/utils/A0$a;

    .line 3
    .line 4
    iget-object v1, p0, LSb/n1;->a:[Ljava/lang/String;

    .line 5
    .line 6
    aget-object p2, v1, p2

    .line 7
    .line 8
    const-string v1, "get(...)"

    .line 9
    .line 10
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/utils/A0;->values()[Lcom/apple/android/music/utils/A0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    array-length v1, v0

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    const/4 v3, 0x0

    .line 23
    if-ge v2, v1, :cond_1

    .line 24
    .line 25
    aget-object v4, v0, v2

    .line 26
    .line 27
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v4}, Lcom/apple/android/music/utils/A0;->a()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-static {v5, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_0
    add-int/2addr v2, p1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v4, v3

    .line 51
    :goto_1
    if-nez v4, :cond_2

    .line 52
    .line 53
    const/4 p2, -0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    sget-object p2, LSb/q1$a;->a:[I

    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    aget p2, p2, v0

    .line 62
    .line 63
    :goto_2
    if-eq p2, p1, :cond_7

    .line 64
    .line 65
    const/4 p1, 0x2

    .line 66
    if-eq p2, p1, :cond_5

    .line 67
    .line 68
    const/4 p1, 0x3

    .line 69
    if-eq p2, p1, :cond_4

    .line 70
    .line 71
    const/4 p1, 0x4

    .line 72
    if-eq p2, p1, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    iget-object p0, p0, LSb/n1;->d:Loi/a;

    .line 76
    .line 77
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    iget-object p0, p0, LSb/n1;->c:Loi/a;

    .line 82
    .line 83
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    iget-object p0, p0, LSb/n1;->b:Lkotlin/jvm/internal/F;

    .line 88
    .line 89
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p0, Lh/c;

    .line 92
    .line 93
    if-eqz p0, :cond_6

    .line 94
    .line 95
    invoke-static {}, Lh/l;->a()Lh/k;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p0, p1, v3}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_3
    return-void

    .line 103
    :cond_7
    iget-object p1, p0, LSb/n1;->e:Landroidx/fragment/app/o;

    .line 104
    .line 105
    iget-object p0, p0, LSb/n1;->f:Lkotlin/jvm/internal/F;

    .line 106
    .line 107
    invoke-static {p1, p0}, LSb/q1;->b(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method
