.class public interface abstract Ld9/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ld9/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld9/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld9/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld9/m;->a:Ld9/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(ILd9/a;)V
.end method

.method public abstract onData(ILokio/BufferedSource;IZ)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract onHeaders(ILjava/util/List;Z)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;Z)Z"
        }
    .end annotation
.end method

.method public abstract onRequest(ILjava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ld9/f;",
            ">;)Z"
        }
    .end annotation
.end method
