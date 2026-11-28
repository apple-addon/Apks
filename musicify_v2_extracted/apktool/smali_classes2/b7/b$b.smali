.class public final Lb7/b$b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb7/b;->a(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.AndroidAutoMediaProvider"
    f = "AndroidAutoMediaProvider.kt"
    l = {
        0x4e,
        0x51,
        0x54,
        0x57,
        0x5a
    }
    m = "provideChildrenForTabs"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lb7/b;

.field public c:I


# direct methods
.method public constructor <init>(Lb7/b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb7/b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lb7/b$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb7/b$b;->b:Lb7/b;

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
    iput-object p1, p0, Lb7/b$b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/b$b;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/b$b;->c:I

    .line 9
    .line 10
    sget-object p1, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    iget-object p1, p0, Lb7/b$b;->b:Lb7/b;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0, p0}, Lb7/b;->a(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
