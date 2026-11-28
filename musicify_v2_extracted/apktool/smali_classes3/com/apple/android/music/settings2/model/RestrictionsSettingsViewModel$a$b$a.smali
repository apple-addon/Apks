.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;->c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1$2"
    f = "RestrictionsSettingsViewModel.kt"
    l = {
        0x5d
    }
    m = "emit"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

.field public b:Z

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->d:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b$a;->d:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;->c(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
