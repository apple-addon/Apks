.class public LE5/c$b;
.super Lo4/b;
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
    iput-object p1, p0, LE5/c$b;->a:LE5/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lo4/b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Li4/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE5/c$b;->a:LE5/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LE5/c;->z(Li4/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
