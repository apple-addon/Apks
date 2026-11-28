.class public final Landroidx/activity/result/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/result/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Le/b$j$f;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Le/b$j$b;->a:Le/b$j$b;

    .line 5
    .line 6
    iput-object v0, p0, Landroidx/activity/result/e$a;->a:Le/b$j$f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/activity/result/e;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Landroidx/activity/result/e;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/activity/result/e;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/activity/result/e$a;->a:Le/b$j$f;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/activity/result/e;->b(Le/b$j$f;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final b(Le/b$j$f;)Landroidx/activity/result/e$a;
    .locals 1
    .param p1    # Le/b$j$f;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "mediaType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/activity/result/e$a;->a:Le/b$j$f;

    .line 7
    .line 8
    return-object p0
.end method
