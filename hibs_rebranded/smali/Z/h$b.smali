.class public LZ/h$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh0/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ/h;->d(Landroid/content/Context;LZ/g;ILjava/util/concurrent/Executor;LZ/a;)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh0/e<",
        "LZ/h$e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LZ/a;


# direct methods
.method public constructor <init>(LZ/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ/h$b;->a:LZ/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LZ/h$e;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, LZ/h$e;

    .line 4
    .line 5
    const/4 v0, -0x3

    .line 6
    invoke-direct {p1, v0}, LZ/h$e;-><init>(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LZ/h$b;->a:LZ/a;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LZ/a;->b(LZ/h$e;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LZ/h$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ/h$b;->a(LZ/h$e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
