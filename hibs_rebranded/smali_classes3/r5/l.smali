.class public final synthetic Lr5/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/httpserver/WebService;

.field public final synthetic b:LA7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/httpserver/WebService;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr5/l;->a:Lcom/auraudio/music/httpserver/WebService;

    .line 5
    .line 6
    iput-object p2, p0, Lr5/l;->b:LA7/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr5/l;->a:Lcom/auraudio/music/httpserver/WebService;

    .line 2
    .line 3
    iget-object v1, p0, Lr5/l;->b:LA7/e;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/httpserver/WebService;->b(Lcom/auraudio/music/httpserver/WebService;LA7/e;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
