.class public final Lyg/a$u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyg/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "u"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "Lyg/F$e$d$d;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lyg/a$u;

.field public static final b:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lyg/a$u;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lyg/a$u;->a:Lyg/a$u;

    .line 7
    .line 8
    const-string v0, "content"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lyg/a$u;->b:LIg/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final encode(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lyg/F$e$d$d;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    sget-object p0, Lyg/a$u;->b:LIg/c;

    .line 6
    .line 7
    invoke-virtual {p1}, Lyg/F$e$d$d;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p2, p0, p1}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 12
    .line 13
    .line 14
    return-void
.end method
