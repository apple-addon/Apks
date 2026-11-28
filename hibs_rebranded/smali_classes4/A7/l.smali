.class public final synthetic LA7/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# instance fields
.field public final synthetic a:LA7/n;

.field public final synthetic b:Lv7/n;


# direct methods
.method public synthetic constructor <init>(LA7/n;Lv7/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA7/l;->a:LA7/n;

    .line 5
    .line 6
    iput-object p2, p0, LA7/l;->b:Lv7/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/l;->a:LA7/n;

    .line 2
    .line 3
    iget-object v1, p0, LA7/l;->b:Lv7/n;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LA7/n;->h(LA7/n;Lv7/n;Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
