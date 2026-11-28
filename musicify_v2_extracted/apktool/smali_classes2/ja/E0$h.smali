.class public final Lja/E0$h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.PreferencesManager"
    f = "PreferencesManager.kt"
    l = {
        0x67,
        0x6b
    }
    m = "setPreference"
.end annotation


# instance fields
.field public a:LO2/e$a;

.field public b:Ljava/lang/Object;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lja/E0;

.field public e:I


# direct methods
.method public constructor <init>(Lja/E0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/E0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lja/E0$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lja/E0$h;->d:Lja/E0;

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
    iput-object p1, p0, Lja/E0$h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lja/E0$h;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lja/E0$h;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lja/E0$h;->d:Lja/E0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
