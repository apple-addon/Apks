.class public final Lb7/C;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.MediaItemGenerator"
    f = "MediaItemGenerator.kt"
    l = {
        0x7c
    }
    m = "convertMediaEntities"
.end annotation


# instance fields
.field public a:Lb7/H;

.field public b:Landroid/os/Bundle;

.field public c:Ljava/util/List;

.field public d:Ljava/util/ArrayList;

.field public e:Ljava/util/Iterator;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lb7/H;

.field public h:I


# direct methods
.method public constructor <init>(Lb7/H;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/C;->g:Lb7/H;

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
    iput-object p1, p0, Lb7/C;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/C;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/C;->h:I

    .line 9
    .line 10
    iget-object p1, p0, Lb7/C;->g:Lb7/H;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, v0, p0}, Lb7/H;->c(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
