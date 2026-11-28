.class public final synthetic Lc7/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lc7/m;

.field public final synthetic b:Le7/a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/Map;

.field public final synthetic e:Lb7/a$a;


# direct methods
.method public synthetic constructor <init>(Lc7/m;Le7/a;Ljava/lang/String;Ljava/util/Map;Lb7/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc7/c;->a:Lc7/m;

    .line 5
    .line 6
    iput-object p2, p0, Lc7/c;->b:Le7/a;

    .line 7
    .line 8
    iput-object p3, p0, Lc7/c;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lc7/c;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, Lc7/c;->e:Lb7/a$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lc7/c;->a:Lc7/m;

    .line 2
    .line 3
    iget-object v1, p0, Lc7/c;->b:Le7/a;

    .line 4
    .line 5
    iget-object v2, p0, Lc7/c;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lc7/c;->d:Ljava/util/Map;

    .line 8
    .line 9
    iget-object v4, p0, Lc7/c;->e:Lb7/a$a;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lc7/m;->r(Lc7/m;Le7/a;Ljava/lang/String;Ljava/util/Map;Lb7/a$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
