.class public final Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$a;,
        Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;,
        Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0003\'()B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\r\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u0011R\u001d\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020 0\u00128\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u0014\u001a\u0004\u0008#\u0010\u0016R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
        "familyViewModel",
        "",
        "checkEligibility",
        "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V",
        "createFamily",
        "onRequestFailed",
        "()V",
        "LQj/j0;",
        "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "LPj/h;",
        "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;",
        "_createOutcome",
        "LPj/h;",
        "LQj/g;",
        "createOutcome",
        "LQj/g;",
        "getCreateOutcome",
        "()LQj/g;",
        "",
        "_navigateToFamilyInfo",
        "navigateToFamilyInfo",
        "getNavigateToFamilyInfo",
        "hasCheckedEligibility",
        "Z",
        "Companion",
        "c",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$a;

.field private static final TAG:Ljava/lang/String; = "FamilySetupViewModel"


# instance fields
.field private final _createOutcome:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final _navigateToFamilyInfo:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;",
            ">;"
        }
    .end annotation
.end field

.field private final createOutcome:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private hasCheckedEligibility:Z

.field private final navigateToFamilyInfo:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->Companion:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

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
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p1, v0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->state:LQj/x0;

    .line 26
    .line 27
    const/4 p1, -0x2

    .line 28
    const/4 v0, 0x6

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {p1, v0, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_createOutcome:LPj/h;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->createOutcome:LQj/g;

    .line 41
    .line 42
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_navigateToFamilyInfo:LQj/j0;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->navigateToFamilyInfo:LQj/x0;

    .line 55
    .line 56
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_createOutcome$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_createOutcome:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_navigateToFamilyInfo$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_navigateToFamilyInfo:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final checkEligibility(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 4

    .line 1
    const-string v0, "familyViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->hasCheckedEligibility:Z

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
    iput-boolean v0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->hasCheckedEligibility:Z

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

    .line 15
    .line 16
    :cond_1
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    move-object v3, v2

    .line 21
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 22
    .line 23
    invoke-static {v3, v0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;Z)Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$d;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x3

    .line 44
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final createFamily(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 4

    .line 1
    const-string v0, "familyViewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 13
    .line 14
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->b:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

    .line 20
    .line 21
    :cond_1
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-static {v2, v3}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;Z)Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;Lkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x3

    .line 50
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final getCreateOutcome()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->createOutcome:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNavigateToFamilyInfo()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->navigateToFamilyInfo:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onRequestFailed()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->_state:LQj/j0;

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
    check-cast v1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;Z)Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    return-void
.end method
