.class Lcom/sun/jersey/core/reflection/MethodList$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/reflection/MethodList$Filter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/reflection/MethodList;->isNotPublic()Lcom/sun/jersey/core/reflection/MethodList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/reflection/MethodList;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/reflection/MethodList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList$1;->this$0:Lcom/sun/jersey/core/reflection/MethodList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public keep(Lcom/sun/jersey/core/reflection/AnnotatedMethod;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    xor-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    return p1
.end method
