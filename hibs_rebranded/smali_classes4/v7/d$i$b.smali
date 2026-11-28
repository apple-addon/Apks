.class public Lv7/d$i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d$i;->a(Ljava/lang/Exception;Lv7/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/n;

.field public final synthetic b:Lv7/d$i;


# direct methods
.method public constructor <init>(Lv7/d$i;Lv7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$i$b;->b:Lv7/d$i;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/d$i$b;->a:Lv7/n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lv7/d$i$b;->b:Lv7/d$i;

    .line 2
    .line 3
    iget-object v0, v0, Lv7/d$i;->b:Ljava/io/OutputStream;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :goto_0
    move-object v4, p1

    .line 9
    goto :goto_1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    if-eqz v4, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lv7/d$i$b;->b:Lv7/d$i;

    .line 15
    .line 16
    iget-object p1, p1, Lv7/d$i;->c:Ljava/io/File;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lv7/d$i$b;->b:Lv7/d$i;

    .line 22
    .line 23
    iget-object v0, p1, Lv7/d$i;->f:Lv7/d;

    .line 24
    .line 25
    iget-object v1, p1, Lv7/d$i;->d:Lv7/d$k;

    .line 26
    .line 27
    iget-object v2, p1, Lv7/d$i;->e:Lu7/Y;

    .line 28
    .line 29
    iget-object v3, p0, Lv7/d$i$b;->a:Lv7/n;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    invoke-static/range {v0 .. v5}, Lv7/d;->n(Lv7/d;Ly7/b;Lu7/Y;Lv7/n;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    iget-object p1, p0, Lv7/d$i$b;->b:Lv7/d$i;

    .line 37
    .line 38
    iget-object v0, p1, Lv7/d$i;->f:Lv7/d;

    .line 39
    .line 40
    iget-object v1, p1, Lv7/d$i;->d:Lv7/d$k;

    .line 41
    .line 42
    iget-object v2, p1, Lv7/d$i;->e:Lu7/Y;

    .line 43
    .line 44
    iget-object v3, p0, Lv7/d$i$b;->a:Lv7/n;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    iget-object v5, p1, Lv7/d$i;->c:Ljava/io/File;

    .line 48
    .line 49
    invoke-static/range {v0 .. v5}, Lv7/d;->n(Lv7/d;Ly7/b;Lu7/Y;Lv7/n;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :goto_2
    return-void
.end method
