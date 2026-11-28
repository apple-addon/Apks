.class public Lk9/e$t;
.super Ljavax/mail/FetchProfile$Item;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "t"
.end annotation


# static fields
.field public static final a:Lk9/e$t;

.field public static final b:Lk9/e$t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lk9/e$t;

    .line 2
    .line 3
    const-string v1, "HEADERS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lk9/e$t;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lk9/e$t;->a:Lk9/e$t;

    .line 9
    .line 10
    new-instance v0, Lk9/e$t;

    .line 11
    .line 12
    const-string v1, "SIZE"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lk9/e$t;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lk9/e$t;->b:Lk9/e$t;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljavax/mail/FetchProfile$Item;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
