.class public final synthetic Le/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Le/i$e;

.field public final synthetic b:I

.field public final synthetic c:Li/a$a;


# direct methods
.method public synthetic constructor <init>(Le/i$e;ILi/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le/j;->a:Le/i$e;

    .line 5
    .line 6
    iput p2, p0, Le/j;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Le/j;->c:Li/a$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Le/j;->c:Li/a$a;

    .line 2
    .line 3
    iget-object v0, v0, Li/a$a;->a:Ljava/io/Serializable;

    .line 4
    .line 5
    iget-object v1, p0, Le/j;->a:Le/i$e;

    .line 6
    .line 7
    iget-object v2, v1, Lh/e;->a:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    iget p0, p0, Le/j;->b:I

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v2, v1, Lh/e;->e:Ljava/util/LinkedHashMap;

    .line 25
    .line 26
    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lh/e$a;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iget-object v3, v2, Lh/e$a;->a:Lh/b;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-nez v3, :cond_2

    .line 39
    .line 40
    iget-object v2, v1, Lh/e;->g:Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-virtual {v2, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v1, Lh/e;->f:Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    invoke-interface {v1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object v2, v2, Lh/e$a;->a:Lh/b;

    .line 52
    .line 53
    const-string v3, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>"

    .line 54
    .line 55
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, v1, Lh/e;->d:Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_3

    .line 65
    .line 66
    invoke-interface {v2, v0}, Lh/b;->c(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    return-void
.end method
