.class public LB7/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LB7/a<",
        "Lorg/w3c/dom/Document;",
        ">;"
    }
.end annotation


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

.method public static synthetic d(Lr7/G;)Lorg/w3c/dom/Document;
    .locals 0

    .line 1
    invoke-static {p0}, LB7/d;->e(Lr7/G;)Lorg/w3c/dom/Document;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lr7/G;)Lorg/w3c/dom/Document;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljavax/xml/parsers/DocumentBuilderFactory;->newInstance()Ljavax/xml/parsers/DocumentBuilderFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljavax/xml/parsers/DocumentBuilderFactory;->newDocumentBuilder()Ljavax/xml/parsers/DocumentBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LC7/a;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LC7/a;-><init>(Lr7/G;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljavax/xml/parsers/DocumentBuilder;->parse(Ljava/io/InputStream;)Lorg/w3c/dom/Document;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "text/xml"

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lr7/L;Ljava/lang/Object;Ls7/a;)V
    .locals 0

    .line 1
    check-cast p2, Lorg/w3c/dom/Document;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LB7/d;->f(Lr7/L;Lorg/w3c/dom/Document;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lr7/I;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/I;",
            ")",
            "Lu7/B<",
            "Lorg/w3c/dom/Document;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LB7/b;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB7/b;->c(Lr7/I;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, LB7/c;

    .line 11
    .line 12
    invoke-direct {v0}, LB7/c;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->G1(Lu7/a0;)Lu7/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public f(Lr7/L;Lorg/w3c/dom/Document;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, Lw7/d;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lw7/d;-><init>(Lorg/w3c/dom/Document;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-virtual {v0, p2, p1, p3}, Lw7/d;->f(Lv7/m;Lr7/L;Ls7/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Lorg/w3c/dom/Document;

    .line 2
    .line 3
    return-object v0
.end method
