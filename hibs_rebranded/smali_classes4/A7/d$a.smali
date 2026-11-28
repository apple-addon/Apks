.class public LA7/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/d;


# direct methods
.method public constructor <init>(LA7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/d$a;->a:LA7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/d$a;->a:LA7/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA7/d;->onCompleted(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
