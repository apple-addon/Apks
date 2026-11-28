.class public final synthetic Lcom/apple/android/music/settings2/fragment/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LSa/d0;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, Lcom/apple/android/music/settings2/fragment/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/view/textclassifier/TextClassification;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/settings2/fragment/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/a;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/settings2/fragment/a;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const p2, 0x38a0c7d5

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/a;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Landroid/view/textclassifier/TextClassification;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p1}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    const/4 p2, 0x1

    .line 36
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/a;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LSa/d0;

    .line 43
    .line 44
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->h(LSa/d0;Lz0/n;I)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
