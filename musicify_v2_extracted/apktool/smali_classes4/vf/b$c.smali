.class public final Lvf/b$c;
.super Lw5/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvf/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lcom/google/android/material/progressindicator/LinearProgressIndicator;


# direct methods
.method public constructor <init>(Lcom/google/android/material/progressindicator/LinearProgressIndicator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvf/b$c;->b:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 2
    .line 3
    invoke-direct {p0}, Lw5/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lvf/b$c;->b:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lvf/b;->setIndeterminate(Z)V

    .line 5
    .line 6
    .line 7
    iget p1, p0, Lvf/b;->b:I

    .line 8
    .line 9
    iget-boolean v0, p0, Lvf/b;->c:Z

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->a(IZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
