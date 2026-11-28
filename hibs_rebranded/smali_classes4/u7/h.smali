.class public final synthetic Lu7/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/b0;


# instance fields
.field public final synthetic a:Lu7/q;

.field public final synthetic b:Ljava/lang/Class;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lu7/q;Ljava/lang/Class;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu7/h;->a:Lu7/q;

    .line 5
    .line 6
    iput-object p2, p0, Lu7/h;->b:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, Lu7/h;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final then(Ljava/lang/Object;)Lu7/B;
    .locals 3

    .line 1
    iget-object v0, p0, Lu7/h;->a:Lu7/q;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/h;->b:Ljava/lang/Class;

    .line 4
    .line 5
    iget-object v2, p0, Lu7/h;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lu7/q;->g(Lu7/q;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)Lu7/B;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
