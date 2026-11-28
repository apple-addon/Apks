.class public final synthetic LA1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ly1/w;

.field public final synthetic b:Ljava/io/IOException;


# direct methods
.method public synthetic constructor <init>(Ly1/w;Ljava/io/IOException;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA1/e;->a:Ly1/w;

    .line 5
    .line 6
    iput-object p2, p0, LA1/e;->b:Ljava/io/IOException;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LA1/e;->a:Ly1/w;

    .line 2
    .line 3
    iget-object v1, p0, LA1/e;->b:Ljava/io/IOException;

    .line 4
    .line 5
    invoke-static {v0, v1}, LA1/f$a;->a(Ly1/w;Ljava/io/IOException;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
