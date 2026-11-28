.class public final synthetic Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;
.implements Lkotlin/jvm/internal/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b;

    .line 2
    .line 3
    sget p2, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->e:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$a;

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->y1()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    instance-of p0, p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;

    .line 27
    .line 28
    iget-object p0, p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;->a:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v0, Lb9/S;

    .line 31
    .line 32
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 33
    .line 34
    const-string v4, "finish"

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const-string v5, "finish()V"

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;->b:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v2, p0, p1, v0}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_1
    new-instance p0, Lai/n;

    .line 54
    .line 55
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 56
    .line 57
    .line 58
    throw p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LQj/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    instance-of v0, p1, Lkotlin/jvm/internal/h;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Lkotlin/jvm/internal/h;->getFunctionDelegate()Lai/f;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p1, Lkotlin/jvm/internal/h;

    .line 15
    .line 16
    invoke-interface {p1}, Lkotlin/jvm/internal/h;->getFunctionDelegate()Lai/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_0
    return v1
.end method

.method public final getFunctionDelegate()Lai/f;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lai/f<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/a;

    .line 2
    .line 3
    const-string v5, "onCreateOutcome(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$FamilySetupOutcome;)V"

    .line 4
    .line 5
    const/4 v6, 0x4

    .line 6
    const/4 v1, 0x2

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment$d$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 8
    .line 9
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 10
    .line 11
    const-string v4, "onCreateOutcome"

    .line 12
    .line 13
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/a;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-interface {p0}, Lkotlin/jvm/internal/h;->getFunctionDelegate()Lai/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
