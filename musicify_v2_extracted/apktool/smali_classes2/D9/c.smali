.class public final LD9/c;
.super Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;
.source "MusicApp"


# static fields
.field public static final synthetic k:I


# instance fields
.field public final j:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;",
            "Lcom/apple/android/music/model/BaseContentItem;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD9/c;->j:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LD9/e;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 2
    .line 3
    .line 4
    :try_start_1
    new-instance v0, LC2/a;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->e(LDh/e;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    :try_start_2
    invoke-virtual {p0}, LD9/q;->a()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_1
    invoke-virtual {p0}, LD9/q;->a()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final l()Landroid/view/View$OnClickListener;
    .locals 2

    .line 1
    new-instance v0, LD9/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LD9/b;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final o()Lcom/google/android/material/snackbar/Snackbar$a;
    .locals 1

    .line 1
    new-instance v0, LD9/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LD9/c$a;-><init>(LD9/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
