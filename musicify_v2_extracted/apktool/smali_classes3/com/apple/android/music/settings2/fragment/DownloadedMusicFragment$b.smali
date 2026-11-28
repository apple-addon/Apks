.class public final Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;->PageContent(Lz0/n;I)V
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
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$b;->a:Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    move-object/from16 p1, p2

    .line 5
    .line 6
    check-cast p1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    and-int/lit8 p1, p1, 0x3

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const p1, 0x7f1407a7

    .line 29
    .line 30
    .line 31
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const p1, 0x5bba1ddf

    .line 36
    .line 37
    .line 38
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    iget-object v9, p0, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment$b;->a:Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 42
    .line 43
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-nez p0, :cond_2

    .line 52
    .line 53
    sget-object p0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-ne p1, p0, :cond_3

    .line 56
    .line 57
    :cond_2
    new-instance v7, Lcom/apple/android/music/settings2/fragment/x;

    .line 58
    .line 59
    const-class v10, Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;

    .line 60
    .line 61
    const-string v11, "navigateUp"

    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const-string v12, "navigateUp()V"

    .line 65
    .line 66
    const/4 v13, 0x0

    .line 67
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-object p1, v7

    .line 74
    :cond_3
    check-cast p1, Lvi/g;

    .line 75
    .line 76
    invoke-interface {v6}, Lz0/n;->J()V

    .line 77
    .line 78
    .line 79
    move-object v1, p1

    .line 80
    check-cast v1, Loi/a;

    .line 81
    .line 82
    const/4 v7, 0x0

    .line 83
    const/16 v8, 0x1c

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    const-wide/16 v3, 0x0

    .line 87
    .line 88
    const/4 v5, 0x0

    .line 89
    invoke-static/range {v0 .. v8}, Lac/b;->a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
