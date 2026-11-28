.class public LB7/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB7/b;->c(Lr7/I;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lu7/Y;

.field public final synthetic b:Lr7/G;

.field public final synthetic c:LB7/b;


# direct methods
.method public constructor <init>(LB7/b;Lu7/Y;Lr7/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB7/b$c;->c:LB7/b;

    .line 2
    .line 3
    iput-object p2, p0, LB7/b$c;->a:Lu7/Y;

    .line 4
    .line 5
    iput-object p3, p0, LB7/b$c;->b:Lr7/G;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LB7/b$c;->a:Lu7/Y;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    iget-object p1, p0, LB7/b$c;->a:Lu7/Y;

    .line 10
    .line 11
    iget-object v0, p0, LB7/b$c;->b:Lr7/G;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lu7/Y;->R(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p1

    .line 18
    iget-object v0, p0, LB7/b$c;->a:Lu7/Y;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method
