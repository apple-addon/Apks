.class public final Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;
.super Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPrimaryViewModel;->createBaseCollectionItemView(Ljava/lang/String;Ljava/lang/String;F)Lcom/apple/android/music/model/CollectionItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;->f:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel$e;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
