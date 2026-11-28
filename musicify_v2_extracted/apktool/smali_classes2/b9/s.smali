.class public final synthetic Lb9/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/storeapi/model/responses/icloud/Question;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;ILcom/apple/android/music/storeapi/model/responses/icloud/Question;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/s;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 5
    .line 6
    iput p2, p0, Lb9/s;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lb9/s;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/Question;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->f:I

    .line 2
    .line 3
    iget-object v0, p0, Lb9/s;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->z1()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lb9/s;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/Question;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget p0, p0, Lb9/s;->b:I

    .line 16
    .line 17
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->selectQuestion(II)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
