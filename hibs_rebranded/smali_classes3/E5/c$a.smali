.class public LE5/c$a;
.super Lo4/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/c;->s(Li4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE5/c;


# direct methods
.method public constructor <init>(LE5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE5/c$a;->a:LE5/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lo4/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Li4/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE5/c$a;->a:LE5/c;

    .line 2
    .line 3
    invoke-static {v0}, LE5/c;->u(LE5/c;)Lm4/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lm4/b;->F(Li4/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
