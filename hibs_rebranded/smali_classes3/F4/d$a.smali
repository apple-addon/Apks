.class public LF4/d$a;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF4/d;->f(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lokhttp3/OkHttpClient;

.field public final synthetic b:Lokhttp3/Request;

.field public final synthetic c:LF4/d;


# direct methods
.method public constructor <init>(LF4/d;Lokhttp3/OkHttpClient;Lokhttp3/Request;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF4/d$a;->c:LF4/d;

    .line 2
    .line 3
    iput-object p2, p0, LF4/d$a;->a:Lokhttp3/OkHttpClient;

    .line 4
    .line 5
    iput-object p3, p0, LF4/d$a;->b:Lokhttp3/Request;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LF4/d$a;->a:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    iget-object v1, p0, LF4/d$a;->b:Lokhttp3/Request;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LF4/d$a$a;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LF4/d$a$a;-><init>(LF4/d$a;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
