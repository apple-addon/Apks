.class Lcom/sun/jersey/core/reflection/MethodList$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/reflection/MethodList$Filter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/reflection/MethodList;->hasNotMetaAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/reflection/MethodList;

.field final synthetic val$annotation:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList$8;->this$0:Lcom/sun/jersey/core/reflection/MethodList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/MethodList$8;->val$annotation:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public keep(Lcom/sun/jersey/core/reflection/AnnotatedMethod;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    .line 10
    aget-object v3, p1, v2

    .line 11
    .line 12
    invoke-interface {v3}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v4, p0, Lcom/sun/jersey/core/reflection/MethodList$8;->val$annotation:Ljava/lang/Class;

    .line 17
    .line 18
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    return v1

    .line 25
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x1

    .line 29
    return p1
.end method
