.class public LS3/a$a$e;
.super LS3/a$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS3/a$a;->i(Ljava/util/regex/Pattern;)LS3/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/regex/Pattern;

.field public final synthetic b:LS3/a$a;


# direct methods
.method public constructor <init>(LS3/a$a;Ljava/util/regex/Pattern;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS3/a$a$e;->b:LS3/a$a;

    .line 2
    .line 3
    iput-object p2, p0, LS3/a$a$e;->a:Ljava/util/regex/Pattern;

    .line 4
    .line 5
    invoke-direct {p0}, LS3/a$b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LS3/a$a$e;->a:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
