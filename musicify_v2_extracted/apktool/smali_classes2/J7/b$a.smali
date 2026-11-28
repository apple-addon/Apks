.class public final LJ7/b$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/b;->changeSku(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.network.CommerceApiImpl"
    f = "CommerceApiImpl.kt"
    l = {
        0xce
    }
    m = "changeSku"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LJ7/b;

.field public d:I


# direct methods
.method public constructor <init>(LJ7/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LJ7/b$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ7/b$a;->c:LJ7/b;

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
    iput-object p1, p0, LJ7/b$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LJ7/b$a;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LJ7/b$a;->d:I

    .line 9
    .line 10
    iget-object p1, p0, LJ7/b$a;->c:LJ7/b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, LJ7/b;->changeSku(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
