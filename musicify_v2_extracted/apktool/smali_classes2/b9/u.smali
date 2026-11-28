.class public final synthetic Lb9/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/u;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 5
    .line 6
    iput p2, p0, Lb9/u;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lb9/u;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    sget v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->f:I

    .line 2
    .line 3
    iget-object v0, p0, Lb9/u;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 4
    .line 5
    const v1, 0x7f140901

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget-object v1, p0, Lb9/u;->c:Ljava/util/List;

    .line 13
    .line 14
    check-cast v1, Ljava/lang/Iterable;

    .line 15
    .line 16
    new-instance v5, Ljava/util/ArrayList;

    .line 17
    .line 18
    const/16 v2, 0xa

    .line 19
    .line 20
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;

    .line 42
    .line 43
    new-instance v4, Lcom/apple/android/music/ui/modal/V$b;

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;->getValue()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-nez v6, :cond_0

    .line 50
    .line 51
    const-string v6, ""

    .line 52
    .line 53
    :cond_0
    new-instance v7, Lb9/s;

    .line 54
    .line 55
    iget v8, p0, Lb9/u;->b:I

    .line 56
    .line 57
    invoke-direct {v7, v0, v8, v2}, Lb9/s;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;ILcom/apple/android/music/storeapi/model/responses/icloud/Question;)V

    .line 58
    .line 59
    .line 60
    const/4 v2, 0x2

    .line 61
    invoke-direct {v4, v6, v7, v2}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sget-object v6, Lcom/apple/android/music/ui/modal/V$a;->VERTICAL:Lcom/apple/android/music/ui/modal/V$a;

    .line 69
    .line 70
    new-instance v2, Lcom/apple/android/music/ui/modal/V;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const/16 v7, 0x22

    .line 74
    .line 75
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v2}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
