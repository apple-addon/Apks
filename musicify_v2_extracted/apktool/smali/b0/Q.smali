.class public final synthetic Lb0/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb0/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb0/Q;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lb0/Q;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb0/Q;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/l;

    .line 11
    .line 12
    check-cast v0, Lz0/t0;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/SendSMSViewKt;->b(Loi/l;Lz0/t0;)Lkotlin/Unit;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 20
    .line 21
    check-cast v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast v0, Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v1}, Lcom/apple/android/music/library2/J;->f()V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast v1, Lb0/T1;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iget-object p0, v1, Lb0/T1;->c:LM0/q;

    .line 43
    .line 44
    invoke-virtual {p0}, LM0/q;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    iget-object p0, v1, Lb0/T1;->b:Lz1/c;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    new-instance v2, Lb0/h1;

    .line 54
    .line 55
    iget-object v3, v1, Lb0/T1;->b:Lz1/c;

    .line 56
    .line 57
    invoke-direct {v2, v3}, Lb0/h1;-><init>(Lz1/c;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, LM0/q;->size()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x0

    .line 65
    :goto_0
    if-ge v4, v3, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0, v4}, LM0/q;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Loi/l;

    .line 72
    .line 73
    invoke-interface {v5, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    add-int/lit8 v4, v4, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object p0, v2, Lb0/h1;->b:Lz1/c;

    .line 80
    .line 81
    :goto_1
    iput-object p0, v1, Lb0/T1;->b:Lz1/c;

    .line 82
    .line 83
    if-nez p0, :cond_3

    .line 84
    .line 85
    :cond_2
    move-object p0, v0

    .line 86
    check-cast p0, Lz1/c;

    .line 87
    .line 88
    :cond_3
    return-object p0

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
