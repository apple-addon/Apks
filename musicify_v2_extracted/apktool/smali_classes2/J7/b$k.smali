.class public final LJ7/b$k;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/b;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.network.CommerceApiImpl"
    f = "CommerceApiImpl.kt"
    l = {
        0xee
    }
    m = "updateUnidaysStatus"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;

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
            "LJ7/b$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LJ7/b$k;->c:LJ7/b;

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
    .locals 7

    .line 1
    iput-object p1, p0, LJ7/b$k;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LJ7/b$k;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LJ7/b$k;->d:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v0, p0, LJ7/b$k;->c:LJ7/b;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v6, p0

    .line 18
    invoke-virtual/range {v0 .. v6}, LJ7/b;->updateUnidaysStatus(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
