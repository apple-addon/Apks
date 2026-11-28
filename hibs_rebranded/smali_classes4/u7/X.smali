.class public final synthetic Lu7/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/y;


# instance fields
.field public final synthetic a:Lu7/x;


# direct methods
.method public synthetic constructor <init>(Lu7/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu7/X;->a:Lu7/x;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;)Lu7/B;
    .locals 1

    .line 1
    iget-object v0, p0, Lu7/X;->a:Lu7/x;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lu7/Y;->j(Lu7/x;Ljava/lang/Exception;)Lu7/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
