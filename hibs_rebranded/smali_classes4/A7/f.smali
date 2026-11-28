.class public final synthetic LA7/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# instance fields
.field public final synthetic a:LA7/n;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LA7/n;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA7/f;->a:LA7/n;

    .line 5
    .line 6
    iput-boolean p2, p0, LA7/f;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/f;->a:LA7/n;

    .line 2
    .line 3
    iget-boolean v1, p0, LA7/f;->b:Z

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LA7/n;->j(LA7/n;ZLjava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
