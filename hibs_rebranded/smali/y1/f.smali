.class public final synthetic Ly1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/json/JSONObject;

.field public final synthetic b:Ly1/q;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly1/f;->a:Lorg/json/JSONObject;

    .line 5
    .line 6
    iput-object p2, p0, Ly1/f;->b:Ly1/q;

    .line 7
    .line 8
    iput-object p3, p0, Ly1/f;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly1/f;->a:Lorg/json/JSONObject;

    .line 2
    .line 3
    iget-object v1, p0, Ly1/f;->b:Ly1/q;

    .line 4
    .line 5
    iget-object v2, p0, Ly1/f;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Ly1/n;->f(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
