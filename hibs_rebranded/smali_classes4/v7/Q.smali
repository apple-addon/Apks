.class public final synthetic Lv7/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lv7/W;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lv7/W;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/Q;->a:Lv7/W;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/Q;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/Q;->a:Lv7/W;

    .line 2
    .line 3
    iget-object v1, p0, Lv7/Q;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lv7/W;->l(Lv7/W;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
