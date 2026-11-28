.class public LT5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT5/c;


# instance fields
.field public a:Lokhttp3/MultipartBody$Part;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/io/File;Lokhttp3/MediaType;Ljava/lang/String;LT5/b;)V
    .locals 2

    .line 1
    invoke-static {p2, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, LZ5/d;

    .line 10
    .line 11
    new-instance v1, LT5/a$a;

    .line 12
    .line 13
    invoke-direct {v1, p0, p4}, LT5/a$a;-><init>(LT5/a;LT5/b;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, p2, v1}, LZ5/d;-><init>(Lokhttp3/RequestBody;LR5/f;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p3, p1, v0}, Lokhttp3/MultipartBody$Part;->createFormData(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/MultipartBody$Part;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LT5/a;->a:Lokhttp3/MultipartBody$Part;

    .line 24
    .line 25
    return-void
.end method

.method public b()Lokhttp3/MultipartBody$Part;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/a;->a:Lokhttp3/MultipartBody$Part;

    .line 2
    .line 3
    return-object v0
.end method
