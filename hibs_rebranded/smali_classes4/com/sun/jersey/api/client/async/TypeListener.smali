.class public abstract Lcom/sun/jersey/api/client/async/TypeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/async/ITypeListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/api/client/async/ITypeListener<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final genericType:Lcom/sun/jersey/api/client/GenericType;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final type:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/GenericType;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/GenericType;->getRawClass()Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/api/client/async/TypeListener;->type:Ljava/lang/Class;

    .line 6
    iput-object p1, p0, Lcom/sun/jersey/api/client/async/TypeListener;->genericType:Lcom/sun/jersey/api/client/GenericType;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/api/client/async/TypeListener;->type:Ljava/lang/Class;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/api/client/async/TypeListener;->genericType:Lcom/sun/jersey/api/client/GenericType;

    return-void
.end method


# virtual methods
.method public getGenericType()Lcom/sun/jersey/api/client/GenericType;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/async/TypeListener;->genericType:Lcom/sun/jersey/api/client/GenericType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/async/TypeListener;->type:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method
