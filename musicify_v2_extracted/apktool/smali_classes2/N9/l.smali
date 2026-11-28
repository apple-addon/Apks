.class public final LN9/l;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LN9/l;

.field public static final b:Ljava/lang/String;

.field public static final c:Lcom/apple/android/music/navigation/deeplink/j;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v2, LN9/l;

    .line 2
    .line 3
    invoke-direct {v2}, LN9/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v2, LN9/l;->a:LN9/l;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, LN9/l;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, LN9/l;->b:Ljava/lang/String;

    .line 21
    .line 22
    const-string v0, "/song/{id}"

    .line 23
    .line 24
    const-string v1, "/song/{name}/{id}"

    .line 25
    .line 26
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    move-object v8, v7

    .line 31
    sget-object v7, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 32
    .line 33
    new-instance v10, LN9/a;

    .line 34
    .line 35
    new-instance v0, LN9/l$a;

    .line 36
    .line 37
    const-string v5, "handleSongUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v1, 0x2

    .line 41
    const-class v3, LN9/l;

    .line 42
    .line 43
    const-string v4, "handleSongUri"

    .line 44
    .line 45
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    new-instance v1, LI/X0;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v1, v2}, LI/X0;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v10, v1, v0}, LN9/a;-><init>(Loi/l;Loi/p;)V

    .line 55
    .line 56
    .line 57
    new-instance v3, Lcom/apple/android/music/navigation/deeplink/j;

    .line 58
    .line 59
    new-instance v14, LN9/j;

    .line 60
    .line 61
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    const/4 v13, 0x0

    .line 65
    const/4 v15, 0x0

    .line 66
    const/4 v5, 0x0

    .line 67
    const v6, 0x7f0a0099

    .line 68
    .line 69
    .line 70
    move-object v4, v8

    .line 71
    const/4 v8, 0x0

    .line 72
    const/4 v9, 0x0

    .line 73
    const/4 v11, 0x0

    .line 74
    const/4 v12, 0x0

    .line 75
    const/16 v16, 0xbb2

    .line 76
    .line 77
    invoke-direct/range {v3 .. v16}, Lcom/apple/android/music/navigation/deeplink/j;-><init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V

    .line 78
    .line 79
    .line 80
    sput-object v3, LN9/l;->c:Lcom/apple/android/music/navigation/deeplink/j;

    .line 81
    .line 82
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
