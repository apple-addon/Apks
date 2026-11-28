.class public final synthetic Lcom/apple/android/music/settings2/fragment/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;Ljava/util/List;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/B;->a:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/fragment/B;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/settings2/fragment/B;->c:Lz0/r0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LU/E;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->g:I

    .line 4
    .line 5
    const-string v0, "$this$LazyColumn"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/B;->a:Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/settings2/fragment/B;->c:Lz0/r0;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/B;->b:Ljava/util/List;

    .line 17
    .line 18
    invoke-direct {v0, v1, p0, v2}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;Ljava/util/List;Lz0/r0;)V

    .line 19
    .line 20
    .line 21
    new-instance p0, LH0/h;

    .line 22
    .line 23
    const v2, 0x227a6236

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-direct {p0, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    const/4 v2, 0x3

    .line 32
    invoke-static {p1, v0, p0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, v1, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->f:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    new-instance v1, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$b;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment$b;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, LH0/h;

    .line 45
    .line 46
    const v4, -0x104562ea

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, v4, v1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v0, p0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 53
    .line 54
    .line 55
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
