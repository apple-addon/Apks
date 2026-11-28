.class final Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/core/PathSegment;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriComponent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PathSegmentImpl"
.end annotation


# static fields
.field private static final EMPTY_PATH_SEGMENT:Ljavax/ws/rs/core/PathSegment;


# instance fields
.field private final matrixParameters:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final path:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->EMPTY_PATH_SEGMENT:Ljavax/ws/rs/core/PathSegment;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    invoke-direct {v0}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>()V

    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;-><init>(Ljava/lang/String;ZLjavax/ws/rs/core/MultivaluedMap;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLjavax/ws/rs/core/MultivaluedMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p2, :cond_0

    .line 3
    sget-object p2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH_SEGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p1, p2}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->path:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->matrixParameters:Ljavax/ws/rs/core/MultivaluedMap;

    return-void
.end method

.method public static synthetic access$000()Ljavax/ws/rs/core/PathSegment;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->EMPTY_PATH_SEGMENT:Ljavax/ws/rs/core/PathSegment;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public getMatrixParameters()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->matrixParameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
