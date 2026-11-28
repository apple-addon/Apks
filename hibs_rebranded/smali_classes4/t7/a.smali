.class public final synthetic Lt7/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lu7/Y;

.field public final synthetic b:Lr7/y;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Lu7/C;


# direct methods
.method public synthetic constructor <init>(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt7/a;->a:Lu7/Y;

    .line 5
    .line 6
    iput-object p2, p0, Lt7/a;->b:Lr7/y;

    .line 7
    .line 8
    iput-object p3, p0, Lt7/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Lt7/a;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lt7/a;->e:Lu7/C;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lt7/a;->a:Lu7/Y;

    .line 2
    .line 3
    iget-object v1, p0, Lt7/a;->b:Lr7/y;

    .line 4
    .line 5
    iget-object v2, p0, Lt7/a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, Lt7/a;->d:Z

    .line 8
    .line 9
    iget-object v4, p0, Lt7/a;->e:Lu7/C;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lt7/b;->a(Lu7/Y;Lr7/y;Ljava/lang/String;ZLu7/C;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
