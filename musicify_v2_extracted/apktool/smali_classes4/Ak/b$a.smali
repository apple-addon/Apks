.class public final LAk/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LAk/h<",
        "Ljk/F;",
        "Ljk/F;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LAk/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAk/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAk/b$a;->a:LAk/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljk/F;

    .line 2
    .line 3
    :try_start_0
    new-instance p0, Lwk/f;

    .line 4
    .line 5
    invoke-direct {p0}, Lwk/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljk/F;->h()Lwk/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p0}, Lwk/h;->T(Lwk/g;)J

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljk/F;->c()Ljk/w;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Ljk/F;->b()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    new-instance v3, Ljk/E;

    .line 24
    .line 25
    invoke-direct {v3, v0, v1, v2, p0}, Ljk/E;-><init>(Ljk/w;JLwk/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljk/F;->close()V

    .line 29
    .line 30
    .line 31
    return-object v3

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    invoke-virtual {p1}, Ljk/F;->close()V

    .line 34
    .line 35
    .line 36
    throw p0
.end method
