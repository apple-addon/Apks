.class public final synthetic Ly1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/w;


# instance fields
.field public final synthetic a:Ly1/n;

.field public final synthetic b:Ly1/q;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Ly1/n;Ly1/q;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly1/m;->a:Ly1/n;

    .line 5
    .line 6
    iput-object p2, p0, Ly1/m;->b:Ly1/q;

    .line 7
    .line 8
    iput-object p3, p0, Ly1/m;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly1/m;->a:Ly1/n;

    .line 2
    .line 3
    iget-object v1, p0, Ly1/m;->b:Ly1/q;

    .line 4
    .line 5
    iget-object v2, p0, Ly1/m;->c:Landroid/content/Context;

    .line 6
    .line 7
    check-cast p1, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p1}, Ly1/n;->m(Ly1/n;Ly1/q;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
