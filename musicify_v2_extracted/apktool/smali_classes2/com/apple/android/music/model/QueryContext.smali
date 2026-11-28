.class public final Lcom/apple/android/music/model/QueryContext;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionItemView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/QueryContext$Citation;,
        Lcom/apple/android/music/model/QueryContext$QueryContextLink;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002)*B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0008\u0010&\u001a\u00020\'H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\u0008\"\u0004\u0008\r\u0010\nR$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001e\u0010\u0008\"\u0004\u0008\u001f\u0010\nR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008!\u0010\u0008\"\u0004\u0008\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008$\u0010\u0008\"\u0004\u0008%\u0010\n\u00a8\u0006+"
    }
    d2 = {
        "Lcom/apple/android/music/model/QueryContext;",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "<init>",
        "()V",
        "answer",
        "",
        "getAnswer",
        "()Ljava/lang/String;",
        "setAnswer",
        "(Ljava/lang/String;)V",
        "text",
        "getText",
        "setText",
        "citations",
        "",
        "Lcom/apple/android/music/model/QueryContext$Citation;",
        "getCitations",
        "()[Lcom/apple/android/music/model/QueryContext$Citation;",
        "setCitations",
        "([Lcom/apple/android/music/model/QueryContext$Citation;)V",
        "[Lcom/apple/android/music/model/QueryContext$Citation;",
        "links",
        "Lcom/apple/android/music/model/QueryContext$QueryContextLink;",
        "getLinks",
        "()[Lcom/apple/android/music/model/QueryContext$QueryContextLink;",
        "setLinks",
        "([Lcom/apple/android/music/model/QueryContext$QueryContextLink;)V",
        "[Lcom/apple/android/music/model/QueryContext$QueryContextLink;",
        "disclaimer",
        "getDisclaimer",
        "setDisclaimer",
        "dataSetId",
        "getDataSetId",
        "setDataSetId",
        "searchTerm",
        "getSearchTerm",
        "setSearchTerm",
        "getContentType",
        "",
        "getLabel",
        "Citation",
        "QueryContextLink",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private answer:Ljava/lang/String;

.field private citations:[Lcom/apple/android/music/model/QueryContext$Citation;

.field private dataSetId:Ljava/lang/String;

.field private disclaimer:Ljava/lang/String;

.field private links:[Lcom/apple/android/music/model/QueryContext$QueryContextLink;

.field private searchTerm:Ljava/lang/String;

.field private text:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getAnswer()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->answer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCitations()[Lcom/apple/android/music/model/QueryContext$Citation;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->citations:[Lcom/apple/android/music/model/QueryContext$Citation;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x37

    .line 2
    .line 3
    return p0
.end method

.method public final getDataSetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->dataSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDisclaimer()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->disclaimer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getLinks()[Lcom/apple/android/music/model/QueryContext$QueryContextLink;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->links:[Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/QueryContext;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAnswer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->answer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setCitations([Lcom/apple/android/music/model/QueryContext$Citation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->citations:[Lcom/apple/android/music/model/QueryContext$Citation;

    .line 2
    .line 3
    return-void
.end method

.method public final setDataSetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->dataSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDisclaimer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->disclaimer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLinks([Lcom/apple/android/music/model/QueryContext$QueryContextLink;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->links:[Lcom/apple/android/music/model/QueryContext$QueryContextLink;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/QueryContext;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
