.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;
.super LA5/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final l:Z

.field public final m:I

.field public final n:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lz9/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic o:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Ljava/util/HashMap;ZI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->o:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 4
    .line 5
    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->l:Z

    .line 7
    .line 8
    iput p5, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->m:I

    .line 9
    .line 10
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->n:Ljava/util/HashMap;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->n:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final y(I)Landroidx/fragment/app/o;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->m:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->l:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->n:Ljava/util/HashMap;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lz9/f;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_0
    sget v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 22
    .line 23
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->o:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    sget v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 31
    .line 32
    invoke-static {p0, v2, p1, v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$a;->a(Landroidx/fragment/app/o;Lz9/f;IZI)Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_1
    sget v2, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 38
    .line 39
    sget-object v2, Lz9/f;->NONE:Lz9/f;

    .line 40
    .line 41
    invoke-static {p0, v2, p1, v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment$a;->a(Landroidx/fragment/app/o;Lz9/f;IZI)Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
