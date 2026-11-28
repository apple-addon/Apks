.class public final Lwb/d;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction"
    f = "AnisetteProtocolAction.kt"
    l = {
        0x92
    }
    m = "startProvisioning"
.end annotation


# instance fields
.field public a:Lwb/b;

.field public b:I

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lwb/b;

.field public f:I


# direct methods
.method public constructor <init>(Lwb/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwb/d;->e:Lwb/b;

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
    iput-object p1, p0, Lwb/d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lwb/d;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lwb/d;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lwb/d;->e:Lwb/b;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lwb/b;->c(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
