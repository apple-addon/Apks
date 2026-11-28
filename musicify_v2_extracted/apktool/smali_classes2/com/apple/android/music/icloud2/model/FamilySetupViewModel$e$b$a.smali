.class public final Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.icloud2.model.FamilySetupViewModel$createFamily$2$2"
    f = "FamilySetupViewModel.kt"
    l = {
        0x73,
        0x7b,
        0x7f
    }
    m = "emit"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

.field public b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->e:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->e:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
