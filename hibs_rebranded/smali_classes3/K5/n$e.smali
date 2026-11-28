.class public LK5/n$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK5/n;->f(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LOa/f;

.field public final synthetic b:LK5/n;


# direct methods
.method public constructor <init>(LK5/n;LOa/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK5/n$e;->b:LK5/n;

    .line 2
    .line 3
    iput-object p2, p0, LK5/n$e;->a:LOa/f;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK5/n$e;->a:LOa/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LOa/f;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
