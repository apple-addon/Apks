.class public final Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;
.super Lcom/apple/android/music/widget/WidgetConfigViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0008H\u0094@\u00a2\u0006\u0004\u0008\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R7\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00148F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u000e\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR/\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u001c8G@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u000e\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;",
        "Lcom/apple/android/music/widget/WidgetConfigViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "loadPreview",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "<set-?>",
        "previewTitle$delegate",
        "Lz0/t0;",
        "getPreviewTitle",
        "()Ljava/lang/String;",
        "setPreviewTitle",
        "(Ljava/lang/String;)V",
        "previewTitle",
        "",
        "Lsc/k;",
        "previewItems$delegate",
        "getPreviewItems",
        "()Ljava/util/List;",
        "setPreviewItems",
        "(Ljava/util/List;)V",
        "previewItems",
        "",
        "previewErrorReason$delegate",
        "getPreviewErrorReason",
        "()Ljava/lang/Integer;",
        "setPreviewErrorReason",
        "(Ljava/lang/Integer;)V",
        "previewErrorReason",
        "Companion",
        "a",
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
.field public static final $stable:I = 0x0

.field public static final Companion:Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$a;

.field private static final PREVIEW_ITEM_COUNT:I = 0x6


# instance fields
.field private final previewErrorReason$delegate:Lz0/t0;

.field private final previewItems$delegate:Lz0/t0;

.field private final previewTitle$delegate:Lz0/t0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->Companion:Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/widget/WidgetConfigViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V

    .line 12
    .line 13
    .line 14
    const-string p1, ""

    .line 15
    .line 16
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 21
    .line 22
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 23
    .line 24
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 36
    .line 37
    return-void
.end method

.method private final setPreviewErrorReason(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPreviewItems(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPreviewTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getPreviewErrorReason()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getPreviewItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getPreviewTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public loadPreview(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;-><init>(Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->b:Ltc/g;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->a:Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/lang/Integer;

    .line 56
    .line 57
    const v2, 0x7f1401f4

    .line 58
    .line 59
    .line 60
    invoke-direct {p1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setPreviewTitleRes(Ljava/lang/Integer;)V

    .line 64
    .line 65
    .line 66
    sget-object p1, Ltc/g;->c:Ltc/g;

    .line 67
    .line 68
    iput-object p0, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->a:Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 69
    .line 70
    iput-object p1, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->b:Ltc/g;

    .line 71
    .line 72
    iput v3, v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel$b;->e:I

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ltc/g;->j(Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-ne v0, v1, :cond_3

    .line 79
    .line 80
    return-object v1

    .line 81
    :cond_3
    move-object v4, v0

    .line 82
    move-object v0, p0

    .line 83
    move-object p0, p1

    .line 84
    move-object p1, v4

    .line 85
    :goto_1
    check-cast p1, Ljava/util/List;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Ltc/g;->i(Ljava/util/List;)Ljava/util/ArrayList;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-nez p0, :cond_4

    .line 92
    .line 93
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 94
    .line 95
    :cond_4
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    const/4 v1, 0x0

    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-static {p1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_5

    .line 118
    .line 119
    new-instance v1, Ljava/lang/Integer;

    .line 120
    .line 121
    const p0, 0x7f140208

    .line 122
    .line 123
    .line 124
    invoke-direct {v1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 125
    .line 126
    .line 127
    :cond_5
    invoke-direct {v0, v1}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->setPreviewErrorReason(Ljava/lang/Integer;)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_6
    invoke-direct {v0, v1}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->setPreviewErrorReason(Ljava/lang/Integer;)V

    .line 134
    .line 135
    .line 136
    const/4 p1, 0x6

    .line 137
    invoke-static {p1, p0}, LEi/k0;->k(ILjava/util/List;)Ljava/util/ArrayList;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-direct {v0, p0}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->setPreviewItems(Ljava/util/List;)V

    .line 142
    .line 143
    .line 144
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    return-object p0
.end method
