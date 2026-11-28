.class Lcom/sun/jersey/core/reflection/MethodList$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/reflection/MethodList$Filter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/reflection/MethodList;->hasNotAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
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
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList$7;->this$0:Lcom/sun/jersey/core/reflection/MethodList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/MethodList$7;->val$annotation:Ljava/lang/Class;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/reflection/MethodList$7;->val$annotation:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method
