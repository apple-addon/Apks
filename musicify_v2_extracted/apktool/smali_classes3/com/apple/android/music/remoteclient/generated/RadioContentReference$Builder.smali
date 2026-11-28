.class public final Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

.field private libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

.field private libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

.field private storeContentReferenceBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 19
    .line 20
    :goto_0
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->c(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    :goto_1
    and-int/lit8 v2, v0, 0x2

    .line 27
    .line 28
    if-eqz v2, :cond_3

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 42
    .line 43
    :goto_2
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->d(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x2

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x4

    .line 49
    .line 50
    if-eqz v2, :cond_5

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 53
    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 64
    .line 65
    :goto_3
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->e(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x4

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v0, v0, 0x8

    .line 71
    .line 72
    if-eqz v0, :cond_7

    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 75
    .line 76
    if-nez v0, :cond_6

    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 86
    .line 87
    :goto_4
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->f(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x8

    .line 91
    .line 92
    :cond_7
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->a(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    or-int/2addr p0, v1

    .line 97
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->b(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;I)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getLibraryAlbumContentReferenceFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryAlbumContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getLibraryArtistContentReferenceFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryArtistContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getLibraryItemContentReferenceFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryItemContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getStoreContentReferenceFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReferenceOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getStoreContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryAlbumContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryArtistContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryItemContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getStoreContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;-><init>(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_0

    .line 9
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 11
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_1

    .line 13
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 15
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 16
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_2

    .line 17
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 19
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_3

    .line 21
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    :cond_3
    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearLibraryAlbumContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearLibraryArtistContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearLibraryItemContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearStoreContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryAlbumContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryAlbumContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryAlbumContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryAlbumContentReferenceOrBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getLibraryArtistContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryArtistContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryArtistContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryArtistContentReferenceOrBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReferenceOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReferenceOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getLibraryItemContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryItemContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryItemContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLibraryItemContentReferenceOrBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getStoreContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 19
    .line 20
    return-object p0
.end method

.method public getStoreContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getStoreContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getStoreContentReferenceOrBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReferenceOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReferenceOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public hasLibraryAlbumContentReference()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasLibraryArtistContentReference()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLibraryItemContentReference()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasStoreContentReference()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->hasLibraryAlbumContentReference()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getLibraryAlbumContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeLibraryAlbumContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->hasLibraryArtistContentReference()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getLibraryArtistContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeLibraryArtistContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->hasLibraryItemContentReference()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getLibraryItemContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeLibraryItemContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->hasStoreContentReference()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getStoreContentReference()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeStoreContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 19
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 21
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 22
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_5

    const/16 v3, 0x12

    if-eq v1, v3, :cond_4

    const/16 v3, 0x1a

    if-eq v1, v3, :cond_3

    const/16 v3, 0x22

    if-eq v1, v3, :cond_2

    .line 23
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    .line 24
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getStoreContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 25
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 26
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 27
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryItemContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 28
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 29
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 30
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryArtistContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 31
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 32
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 33
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryAlbumContentReferenceFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 34
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 35
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 36
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 38
    throw p1

    .line 39
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeLibraryAlbumContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryAlbumContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x1

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeLibraryArtistContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryArtistContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x2

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeLibraryItemContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getLibraryItemContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x4

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeStoreContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x8

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->getStoreContentReferenceBuilder()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x8

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setLibraryAlbumContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLibraryAlbumContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryAlbumContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLibraryArtistContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLibraryArtistContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryArtistContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLibraryItemContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLibraryItemContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->libraryItemContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setStoreContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setStoreContentReference(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReferenceBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->storeContentReference_:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;

    move-result-object p0

    return-object p0
.end method
