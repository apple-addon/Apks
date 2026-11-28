.class public Lod/b$b;
.super Ljavax/el/VariableMapper;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lod/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "msg"


# instance fields
.field public final a:Ljavax/el/ValueExpression;

.field public final synthetic b:Lod/b;


# direct methods
.method public constructor <init>(Lod/b;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lod/b$b;->b:Lod/b;

    invoke-direct {p0}, Ljavax/el/VariableMapper;-><init>()V

    .line 2
    invoke-static {}, Lod/a;->b()Ljavax/el/ExpressionFactory;

    move-result-object v0

    invoke-static {p1}, Lod/b;->a(Lod/b;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1}, Lod/b;->a(Lod/b;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljavax/el/ExpressionFactory;->createValueExpression(Ljava/lang/Object;Ljava/lang/Class;)Ljavax/el/ValueExpression;

    move-result-object p1

    iput-object p1, p0, Lod/b$b;->a:Ljavax/el/ValueExpression;

    return-void
.end method

.method public synthetic constructor <init>(Lod/b;Lod/b$a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lod/b$b;-><init>(Lod/b;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljavax/el/ValueExpression;
    .locals 1

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lod/b$b;->a:Ljavax/el/ValueExpression;

    .line 12
    .line 13
    :goto_0
    return-object p1
.end method

.method public b(Ljava/lang/String;Ljavax/el/ValueExpression;)Ljavax/el/ValueExpression;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
