.class public final Ljk/c$a$a;
.super Lwk/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ljk/c$a;-><init>(Llk/d$c;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljk/c$a;


# direct methods
.method public constructor <init>(Lwk/I;Ljk/c$a;)V
    .locals 0

    .line 1
    iput-object p2, p0, Ljk/c$a$a;->b:Ljk/c$a;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lwk/n;-><init>(Lwk/I;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljk/c$a$a;->b:Ljk/c$a;

    .line 2
    .line 3
    iget-object v0, v0, Ljk/c$a;->a:Llk/d$c;

    .line 4
    .line 5
    invoke-virtual {v0}, Llk/d$c;->close()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lwk/n;->close()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
