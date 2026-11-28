.class public final LGf/e;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:LGf/g;


# direct methods
.method public constructor <init>(LGf/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LGf/e;->a:LGf/g;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, LGf/e;->a:LGf/g;

    .line 2
    .line 3
    iget-object p0, p0, LGf/r;->b:Lcom/google/android/material/textfield/a;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/a;->h(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
