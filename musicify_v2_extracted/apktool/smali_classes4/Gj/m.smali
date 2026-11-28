.class public final synthetic LGj/m;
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
    iput p2, p0, LGj/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LGj/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LGj/m;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LGj/m;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LGj/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LGj/m;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/a;

    .line 11
    .line 12
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const/16 p0, 0xd

    .line 16
    .line 17
    check-cast v0, Ld1/a;

    .line 18
    .line 19
    invoke-interface {v0, p0}, Ld1/a;->a(I)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/player2/m;->SUBTITLES:Lcom/apple/android/music/player2/m;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/player2/p;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/player2/p;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v1, Loi/p;

    .line 38
    .line 39
    invoke-interface {v1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_1
    sget p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->e:I

    .line 46
    .line 47
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {v1}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 58
    .line 59
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_2
    check-cast v1, Landroid/content/Context;

    .line 66
    .line 67
    check-cast v0, Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v1, v0}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_3
    check-cast v1, LPj/h;

    .line 75
    .line 76
    invoke-interface {v1, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_4
    check-cast v1, LGj/n;

    .line 83
    .line 84
    check-cast v0, Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, LGj/n;->b(Ljava/lang/String;)LGj/k;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
