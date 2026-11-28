.class public final synthetic LA7/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA7/n;

.field public final synthetic b:Ljava/io/InputStream;


# direct methods
.method public synthetic constructor <init>(LA7/n;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA7/m;->a:LA7/n;

    .line 5
    .line 6
    iput-object p2, p0, LA7/m;->b:Ljava/io/InputStream;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/m;->a:LA7/n;

    .line 2
    .line 3
    iget-object v1, p0, LA7/m;->b:Ljava/io/InputStream;

    .line 4
    .line 5
    invoke-static {v0, v1}, LA7/n;->e(LA7/n;Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
