.class public Le7/b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/Date;

.field public final b:Ljava/util/Date;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/xml/namespace/QName;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/Long;

.field public final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljavax/xml/namespace/QName;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Le7/b;


# direct methods
.method public constructor <init>(Le7/b;Lcom/thegrizzlylabs/sardineandroid/DavResource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/b$a;->j:Le7/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getCreation()Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->a:Ljava/util/Date;

    .line 3
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getModified()Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->b:Ljava/util/Date;

    .line 4
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getContentType()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getContentLength()Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->h:Ljava/lang/Long;

    .line 6
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getEtag()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->d:Ljava/lang/String;

    .line 7
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getDisplayName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->e:Ljava/lang/String;

    .line 8
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getResourceTypes()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->f:Ljava/util/List;

    .line 9
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getContentLanguage()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->g:Ljava/lang/String;

    .line 10
    invoke-virtual {p2}, Lcom/thegrizzlylabs/sardineandroid/DavResource;->getCustomPropsNS()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->i:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)V
    .locals 2

    .line 11
    iput-object p1, p0, Le7/b$a;->j:Le7/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    invoke-static {p1, p2}, Le7/b;->a(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/thegrizzlylabs/sardineandroid/util/SardineUtil;->parseDate(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->a:Ljava/util/Date;

    .line 13
    invoke-static {p1, p2}, Le7/b;->b(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/thegrizzlylabs/sardineandroid/util/SardineUtil;->parseDate(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->b:Ljava/util/Date;

    .line 14
    invoke-static {p1, p2}, Le7/b;->c(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->c:Ljava/lang/String;

    .line 15
    invoke-static {p1, p2}, Le7/b;->d(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->h:Ljava/lang/Long;

    .line 16
    invoke-static {p1, p2}, Le7/b;->e(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->d:Ljava/lang/String;

    .line 17
    invoke-static {p1, p2}, Le7/b;->f(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->e:Ljava/lang/String;

    .line 18
    invoke-static {p1, p2}, Le7/b;->g(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->f:Ljava/util/List;

    .line 19
    invoke-static {p1, p2}, Le7/b;->h(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Le7/b$a;->g:Ljava/lang/String;

    .line 20
    invoke-static {p1, p2}, Le7/b;->i(Le7/b;Lcom/thegrizzlylabs/sardineandroid/model/Response;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Le7/b$a;->i:Ljava/util/Map;

    return-void
.end method
