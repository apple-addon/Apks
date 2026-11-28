.class public final Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$a;,
        Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;,
        Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0003\'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0019\u0010\nR\u001a\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
        "familyViewModel",
        "",
        "loadQuestions",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V",
        "onLoadFailed",
        "()V",
        "",
        "slot",
        "questionId",
        "selectQuestion",
        "(II)V",
        "",
        "answer",
        "setAnswer",
        "(ILjava/lang/String;)V",
        "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;",
        "validate",
        "()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;",
        "applyTo",
        "LQj/j0;",
        "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "",
        "hasLoaded",
        "Z",
        "Companion",
        "b",
        "c",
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$a;

.field private static final MIN_ANSWER_LENGTH:I = 0x3

.field public static final QUESTION_COUNT:I = 0x3

.field private static final TAG:Ljava/lang/String; = "ChildAccountQuestionsViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private hasLoaded:Z

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->Companion:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p1, v0}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->state:LQj/x0;

    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final applyTo(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 5

    .line 1
    const-string v0, "familyViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getChildAccountToCreate()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->b:Ljava/util/List;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {v1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Integer;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v0, v2

    .line 38
    :goto_0
    iput-object v0, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->b:Ljava/util/List;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-static {v3, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Ljava/lang/Integer;

    .line 48
    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object v4, v2

    .line 57
    :goto_1
    iput-object v4, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

    .line 58
    .line 59
    const/4 v4, 0x2

    .line 60
    invoke-static {v4, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/Integer;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    :cond_2
    iput-object v2, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

    .line 73
    .line 74
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->c:Ljava/util/List;

    .line 75
    .line 76
    invoke-static {v1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Ljava/lang/String;

    .line 81
    .line 82
    iput-object v0, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v3, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/String;

    .line 89
    .line 90
    iput-object v0, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {v4, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Ljava/lang/String;

    .line 97
    .line 98
    iput-object p0, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

    .line 99
    .line 100
    :cond_3
    return-void
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadQuestions(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 3

    .line 1
    const-string v0, "familyViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->hasLoaded:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->hasLoaded:Z

    .line 13
    .line 14
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x3

    .line 25
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onLoadFailed()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 9
    .line 10
    const/4 v2, 0x7

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v1, v3, v3, v3, v2}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->a(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;I)Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-void
.end method

.method public final selectQuestion(II)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 9
    .line 10
    iget-object v2, v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {v2, p1, v3}, Lcom/apple/android/music/library3/X0;->b(Ljava/util/List;ILjava/lang/Object;)Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/16 v3, 0xd

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static {v1, v4, v2, v4, v3}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->a(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;I)Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return-void
.end method

.method public final setAnswer(ILjava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, "answer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 14
    .line 15
    iget-object v2, v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v2, p1, p2}, Lcom/apple/android/music/library3/X0;->b(Ljava/util/List;ILjava/lang/Object;)Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/16 v3, 0xb

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-static {v1, v4, v4, v2, v3}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->a(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;I)Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    return-void
.end method

.method public final validate()Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->b:Ljava/util/List;

    .line 10
    .line 11
    check-cast v0, Ljava/lang/Iterable;

    .line 12
    .line 13
    instance-of v1, v0, Ljava/util/Collection;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    move-object v1, v0

    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/lang/Integer;

    .line 42
    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;->QUESTION_NOT_CHOSEN:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->c:Ljava/util/List;

    .line 49
    .line 50
    move-object v0, p0

    .line 51
    check-cast v0, Ljava/lang/Iterable;

    .line 52
    .line 53
    instance-of v1, v0, Ljava/util/Collection;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    move-object v1, v0

    .line 58
    check-cast v1, Ljava/util/Collection;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x3

    .line 88
    if-ge v1, v2, :cond_4

    .line 89
    .line 90
    sget-object p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;->ANSWER_TOO_SHORT:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_5
    :goto_1
    move-object v0, p0

    .line 94
    check-cast v0, Ljava/lang/Iterable;

    .line 95
    .line 96
    invoke-static {v0}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-eq v0, p0, :cond_6

    .line 109
    .line 110
    sget-object p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;->DUPLICATE_ANSWERS:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$c;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_6
    const/4 p0, 0x0

    .line 114
    return-object p0
.end method
