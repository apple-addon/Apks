.class public final synthetic Lc7/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lc7/m;

.field public final synthetic b:Le7/a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/io/File;


# direct methods
.method public synthetic constructor <init>(Lc7/m;Le7/a;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc7/i;->a:Lc7/m;

    .line 5
    .line 6
    iput-object p2, p0, Lc7/i;->b:Le7/a;

    .line 7
    .line 8
    iput-object p3, p0, Lc7/i;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lc7/i;->d:Ljava/io/File;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lc7/i;->a:Lc7/m;

    .line 2
    .line 3
    iget-object v1, p0, Lc7/i;->b:Le7/a;

    .line 4
    .line 5
    iget-object v2, p0, Lc7/i;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lc7/i;->d:Ljava/io/File;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lc7/m;->k(Lc7/m;Le7/a;Ljava/lang/String;Ljava/io/File;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
