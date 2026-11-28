.class public LZ6/n$u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->u1(ILZ6/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/q;

.field public final synthetic b:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$u;->b:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$u;->a:LZ6/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n$u;->a:LZ6/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 0

    .line 1
    iget-object p1, p0, LZ6/n$u;->a:LZ6/q;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, LZ6/q;->onSuccess()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
