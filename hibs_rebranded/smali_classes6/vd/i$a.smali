.class public Lvd/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/mozilla/intl/chardet/nsICharsetDetectionObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvd/i;->f(Ljava/io/InputStream;Lorg/mozilla/intl/chardet/nsDetector;Z)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lvd/i;


# direct methods
.method public constructor <init>(Lvd/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvd/i$a;->a:Lvd/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Notify(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lvd/i$a;->a:Lvd/i;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lvd/i;->a(Lvd/i;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lvd/i$a;->a:Lvd/i;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {p1, v0}, Lvd/i;->b(Lvd/i;Z)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
