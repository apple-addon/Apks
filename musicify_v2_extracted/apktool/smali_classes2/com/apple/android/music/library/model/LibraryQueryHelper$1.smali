.class Lcom/apple/android/music/library/model/LibraryQueryHelper$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryNonEmptySectionsSingle(Ljava/util/List;Z)Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/lang/Integer;",
        "Lzk/a<",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field final synthetic val$isDownloadedMode:Z

.field final synthetic val$sectionsToCheck:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/model/LibraryQueryHelper;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->this$0:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->val$sectionsToCheck:Ljava/util/List;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->val$isDownloadedMode:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/Throwable;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->lambda$apply$0(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/Throwable;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static synthetic lambda$apply$0(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/Throwable;)Ljava/lang/Boolean;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->apply(Ljava/lang/Integer;)Lzk/a;

    move-result-object p0

    return-object p0
.end method

.method public apply(Ljava/lang/Integer;)Lzk/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lzk/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->val$sectionsToCheck:Ljava/util/List;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibraryQueryHelper$1;->val$isDownloadedMode:Z

    invoke-static {p1, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->d(Lcom/apple/android/music/library/model/LibrarySections;Z)LN6/h$a;

    move-result-object p0

    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v0

    if-nez v0, :cond_1

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    move-result-object p0

    .line 7
    instance-of p1, p0, LGh/a;

    if-eqz p1, :cond_0

    .line 8
    check-cast p0, LGh/a;

    invoke-interface {p0}, LGh/a;->c()LIh/v;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    new-instance p1, LMh/p;

    invoke-direct {p1, p0}, LMh/p;-><init>(Lzh/m;)V

    return-object p1

    .line 10
    :cond_1
    invoke-virtual {p0}, LN6/h$a;->a()LN6/g;

    move-result-object p0

    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v0, p0}, Lcom/apple/android/medialibrary/library/a;->p(LN6/g;)Lzh/m;

    move-result-object p0

    .line 11
    sget-object v0, LWh/a;->c:LOh/f;

    .line 12
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    move-result-object p0

    new-instance v0, Lcom/apple/android/music/library/model/b;

    invoke-direct {v0, p1}, Lcom/apple/android/music/library/model/b;-><init>(Lcom/apple/android/music/library/model/LibrarySections;)V

    .line 13
    new-instance p1, LMh/n;

    invoke-direct {p1, p0, v0}, LMh/n;-><init>(Lzh/m;LDh/g;)V

    .line 14
    instance-of p0, p1, LGh/a;

    if-eqz p0, :cond_2

    .line 15
    check-cast p1, LGh/a;

    invoke-interface {p1}, LGh/a;->c()LIh/v;

    move-result-object p0

    return-object p0

    .line 16
    :cond_2
    new-instance p0, LMh/p;

    invoke-direct {p0, p1}, LMh/p;-><init>(Lzh/m;)V

    return-object p0
.end method
