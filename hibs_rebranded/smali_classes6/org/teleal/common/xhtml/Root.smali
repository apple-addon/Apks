.class public Lorg/teleal/common/xhtml/Root;
.super Lorg/teleal/common/xhtml/XHTMLElement;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljavax/xml/xpath/XPath;Lorg/w3c/dom/Element;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/teleal/common/xhtml/XHTMLElement;-><init>(Ljavax/xml/xpath/XPath;Lorg/w3c/dom/Element;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getBody()Lorg/teleal/common/xhtml/Body;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/common/xhtml/Root$2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0}, Lorg/teleal/common/xhtml/Root$2;-><init>(Lorg/teleal/common/xhtml/Root;Lorg/teleal/common/xml/DOMElement;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lorg/teleal/common/xhtml/XHTML$ELEMENT;->body:Lorg/teleal/common/xhtml/XHTML$ELEMENT;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lorg/teleal/common/xml/DOMElement$Builder;->firstChildOrNull(Ljava/lang/String;)Lorg/teleal/common/xml/DOMElement;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lorg/teleal/common/xhtml/Body;

    .line 17
    .line 18
    return-object v0
.end method

.method public getHead()Lorg/teleal/common/xhtml/Head;
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/common/xhtml/Root$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0}, Lorg/teleal/common/xhtml/Root$1;-><init>(Lorg/teleal/common/xhtml/Root;Lorg/teleal/common/xml/DOMElement;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lorg/teleal/common/xhtml/XHTML$ELEMENT;->head:Lorg/teleal/common/xhtml/XHTML$ELEMENT;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lorg/teleal/common/xml/DOMElement$Builder;->firstChildOrNull(Ljava/lang/String;)Lorg/teleal/common/xml/DOMElement;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lorg/teleal/common/xhtml/Head;

    .line 17
    .line 18
    return-object v0
.end method
