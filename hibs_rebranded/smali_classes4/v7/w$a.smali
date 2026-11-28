.class public Lv7/w$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/w;->C(Lr7/A;Lv7/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LD7/b;

.field public final synthetic b:Lv7/w$e;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lv7/w;


# direct methods
.method public constructor <init>(Lv7/w;LD7/b;Lv7/w$e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/w$a;->d:Lv7/w;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/w$a;->a:LD7/b;

    .line 4
    .line 5
    iput-object p3, p0, Lv7/w$a;->b:Lv7/w$e;

    .line 6
    .line 7
    iput-object p4, p0, Lv7/w$a;->c:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lv7/w$a;->d:Lv7/w;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lv7/w$a;->a:LD7/b;

    .line 5
    .line 6
    iget-object v1, p0, Lv7/w$a;->b:Lv7/w$e;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LD7/b;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lv7/w$a;->d:Lv7/w;

    .line 12
    .line 13
    iget-object v1, p0, Lv7/w$a;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0, v1}, Lv7/w;->m(Lv7/w;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    monitor-exit p1

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v0
.end method
