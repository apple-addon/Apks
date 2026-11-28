.class public final Lp0/t;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl"
    f = "PlatformSelectionBehaviors.android.kt"
    l = {
        0x171,
        0x17c
    }
    m = "classifyText-M8tDOmk"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/CharSequence;

.field public b:Ljava/lang/Object;

.field public c:LZj/c;

.field public d:J

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lp0/x;

.field public g:I


# direct methods
.method public constructor <init>(Lp0/x;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp0/t;->f:Lp0/x;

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
    .locals 6

    .line 1
    iput-object p1, p0, Lp0/t;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lp0/t;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lp0/t;->g:I

    .line 9
    .line 10
    iget-object v0, p0, Lp0/t;->f:Lp0/x;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, Lp0/x;->d(Lp0/x;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
