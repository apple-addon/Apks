.class public Lh6/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh6/j;->onEvent(Lk6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lh6/j;


# direct methods
.method public constructor <init>(Lh6/j;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lh6/j$a;->b:Lh6/j;

    .line 2
    .line 3
    iput-object p2, p0, Lh6/j$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/j$a;->b:Lh6/j;

    .line 2
    .line 3
    iget-object v1, p0, Lh6/j$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lh6/j;->w1(Lh6/j;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
