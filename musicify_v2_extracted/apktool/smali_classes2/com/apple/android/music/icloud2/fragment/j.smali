.class public final Lcom/apple/android/music/icloud2/fragment/j;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.icloud2.fragment.FamilyInviteFragment$respond$1$1"
    f = "FamilyInviteFragment.kt"
    l = {
        0xac
    }
    m = "emit"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/fragment/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/j;->c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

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
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/icloud2/fragment/j;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/j;->c:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$a;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
