.class public final synthetic Lu7/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/a0;


# instance fields
.field public final synthetic a:Lu7/q$h;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lu7/q$h;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu7/r;->a:Lu7/q$h;

    .line 5
    .line 6
    iput-object p2, p0, Lu7/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final then(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lu7/r;->a:Lu7/q$h;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/r;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lu7/q$h;->a0(Lu7/q$h;Ljava/lang/String;Ljava/lang/Object;)Lu7/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
