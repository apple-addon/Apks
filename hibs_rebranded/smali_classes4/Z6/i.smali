.class public final synthetic LZ6/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LZ6/n;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LZ6/q;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LZ6/n;IILZ6/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ6/i;->a:LZ6/n;

    .line 5
    .line 6
    iput p2, p0, LZ6/i;->b:I

    .line 7
    .line 8
    iput p3, p0, LZ6/i;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LZ6/i;->d:LZ6/q;

    .line 11
    .line 12
    iput p5, p0, LZ6/i;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LZ6/i;->a:LZ6/n;

    .line 2
    .line 3
    iget v1, p0, LZ6/i;->b:I

    .line 4
    .line 5
    iget v2, p0, LZ6/i;->c:I

    .line 6
    .line 7
    iget-object v3, p0, LZ6/i;->d:LZ6/q;

    .line 8
    .line 9
    iget v4, p0, LZ6/i;->e:I

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, LZ6/n;->f(LZ6/n;IILZ6/q;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
