.class public final Lcom/sun/jersey/core/reflection/ReflectionHelper$TypeClassPair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/reflection/ReflectionHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TypeClassPair"
.end annotation


# instance fields
.field public final c:Ljava/lang/Class;

.field public final t:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Type;Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$TypeClassPair;->t:Ljava/lang/reflect/Type;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$TypeClassPair;->c:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method
