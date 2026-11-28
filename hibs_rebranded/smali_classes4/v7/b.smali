.class public final synthetic Lv7/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# instance fields
.field public final synthetic a:Lv7/d;

.field public final synthetic b:Ly7/b;

.field public final synthetic c:Lu7/Y;

.field public final synthetic d:Lv7/n;


# direct methods
.method public synthetic constructor <init>(Lv7/d;Ly7/b;Lu7/Y;Lv7/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/b;->a:Lv7/d;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/b;->b:Ly7/b;

    .line 7
    .line 8
    iput-object p3, p0, Lv7/b;->c:Lu7/Y;

    .line 9
    .line 10
    iput-object p4, p0, Lv7/b;->d:Lv7/n;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lv7/b;->a:Lv7/d;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/b;->b:Ly7/b;

    .line 4
    .line 5
    iget-object v2, p0, Lv7/b;->c:Lu7/Y;

    .line 6
    .line 7
    iget-object v3, p0, Lv7/b;->d:Lv7/n;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lv7/d;->c(Lv7/d;Ly7/b;Lu7/Y;Lv7/n;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
