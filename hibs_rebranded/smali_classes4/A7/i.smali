.class public final synthetic LA7/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA7/n;

.field public final synthetic b:Lr7/G;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LA7/n;Lr7/G;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA7/i;->a:LA7/n;

    .line 5
    .line 6
    iput-object p2, p0, LA7/i;->b:Lr7/G;

    .line 7
    .line 8
    iput-object p3, p0, LA7/i;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LA7/i;->a:LA7/n;

    .line 2
    .line 3
    iget-object v1, p0, LA7/i;->b:Lr7/G;

    .line 4
    .line 5
    iget-object v2, p0, LA7/i;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LA7/n;->f(LA7/n;Lr7/G;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
