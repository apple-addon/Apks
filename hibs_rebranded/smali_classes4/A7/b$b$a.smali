.class public LA7/b$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/m$k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/b$b;->I(Lr7/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/b$b;


# direct methods
.method public constructor <init>(LA7/b$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$b$a;->a:LA7/b$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lr7/e;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LA7/b$b$a;->a:LA7/b$b;

    .line 4
    .line 5
    iget-object p1, p1, LA7/b$b;->c:LA7/b;

    .line 6
    .line 7
    iget-object p1, p1, LA7/b;->f:Ls7/e;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Ls7/e;->I(Lr7/A;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
