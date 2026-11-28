.class public final Lja/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.AppStatePreferencesManager"
    f = "AppStatePreferencesManager.kt"
    l = {
        0x5b3,
        0x5b4,
        0x5b5,
        0x5b6,
        0x5b7,
        0x5b8,
        0x5b9,
        0x5ba,
        0x5c5
    }
    m = "clearAllPreferencesInternal"
.end annotation


# instance fields
.field public a:Lja/c;

.field public b:Lja/E0;

.field public c:I

.field public d:J

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public j:Z

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lja/c;

.field public x:I


# direct methods
.method public constructor <init>(Lja/c;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lja/e;->l:Lja/c;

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
    iput-object p1, p0, Lja/e;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lja/e;->x:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lja/e;->x:I

    .line 9
    .line 10
    iget-object p1, p0, Lja/e;->l:Lja/c;

    .line 11
    .line 12
    invoke-static {p1, p0}, Lja/c;->a(Lja/c;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
