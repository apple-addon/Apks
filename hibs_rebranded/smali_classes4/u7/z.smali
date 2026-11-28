.class public final synthetic Lu7/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lu7/B;

.field public final synthetic b:Lu7/Y;


# direct methods
.method public synthetic constructor <init>(Lu7/B;Lu7/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu7/z;->a:Lu7/B;

    .line 5
    .line 6
    iput-object p2, p0, Lu7/z;->b:Lu7/Y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu7/z;->a:Lu7/B;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/z;->b:Lu7/Y;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lu7/A;->b(Lu7/B;Lu7/Y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
