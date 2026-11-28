.class public Le9/f$a;
.super Lokio/ForwardingSource;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Le9/f;


# direct methods
.method public constructor <init>(Le9/f;Lokio/Source;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le9/f$a;->a:Le9/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lokio/ForwardingSource;-><init>(Lokio/Source;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le9/f$a;->a:Le9/f;

    .line 2
    .line 3
    invoke-static {v0}, Le9/f;->g(Le9/f;)Le9/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Le9/f$a;->a:Le9/f;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Le9/s;->s(Le9/j;)V

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Lokio/ForwardingSource;->close()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
