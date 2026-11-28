.class public Lu7/I$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/I$a;->c(Ljava/lang/Exception;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Exception;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lu7/I$a;


# direct methods
.method public constructor <init>(Lu7/I$a;Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/I$a$a;->c:Lu7/I$a;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/I$a$a;->a:Ljava/lang/Exception;

    .line 4
    .line 5
    iput-object p3, p0, Lu7/I$a$a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lu7/I$a$a;->c:Lu7/I$a;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/I$a$a;->a:Ljava/lang/Exception;

    .line 4
    .line 5
    iget-object v2, p0, Lu7/I$a$a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lu7/I$a;->c(Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
