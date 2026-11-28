.class public final synthetic Lb9/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILm1/y0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lb9/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb9/t;->b:I

    iput-object p2, p0, Lb9/t;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lb9/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/t;->c:Ljava/lang/Object;

    iput p2, p0, Lb9/t;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lb9/t;->b:I

    .line 2
    .line 3
    iget-object v1, p0, Lb9/t;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/t;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lm1/y0$a;

    .line 11
    .line 12
    const-string p0, "$this$layout"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v1, Lm1/y0;

    .line 18
    .line 19
    iget p0, v1, Lm1/y0;->a:I

    .line 20
    .line 21
    sub-int p0, v0, p0

    .line 22
    .line 23
    int-to-float p0, p0

    .line 24
    const/high16 v2, 0x3f000000    # 0.5f

    .line 25
    .line 26
    mul-float/2addr p0, v2

    .line 27
    float-to-int p0, p0

    .line 28
    iget v3, v1, Lm1/y0;->b:I

    .line 29
    .line 30
    sub-int/2addr v0, v3

    .line 31
    int-to-float v0, v0

    .line 32
    mul-float/2addr v0, v2

    .line 33
    float-to-int v0, v0

    .line 34
    invoke-static {p1, v1, p0, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_0
    check-cast p1, Ljava/lang/String;

    .line 41
    .line 42
    const-string p0, "it"

    .line 43
    .line 44
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->f:I

    .line 48
    .line 49
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->setAnswer(ILjava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
