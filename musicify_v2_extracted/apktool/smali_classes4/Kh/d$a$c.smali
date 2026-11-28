.class public final LKh/d$a$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic b:LKh/d$a;


# direct methods
.method public constructor <init>(LKh/d$a;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/d$a$c;->b:LKh/d$a;

    .line 5
    .line 6
    iput-object p2, p0, LKh/d$a$c;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/d$a$c;->b:LKh/d$a;

    .line 2
    .line 3
    iget-object v0, v0, LKh/d$a;->a:Lzh/k;

    .line 4
    .line 5
    iget-object p0, p0, LKh/d$a$c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
