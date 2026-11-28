.class public LG2/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/n$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG2/n;->c(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LG2/n;


# direct methods
.method public constructor <init>(LG2/n;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG2/n$a;->b:LG2/n;

    .line 2
    .line 3
    iput-object p2, p0, LG2/n$a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LG2/m;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/m<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG2/m;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LG2/n$a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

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
