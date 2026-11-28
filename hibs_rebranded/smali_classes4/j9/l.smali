.class public Lj9/l;
.super Ljava/lang/Exception;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x3c839c61c5f679bfL


# instance fields
.field public transient a:Lj9/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lj9/l;->a:Lj9/m;

    return-void
.end method

.method public constructor <init>(Lj9/m;)V
    .locals 1

    .line 5
    invoke-virtual {p1}, Lj9/m;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Lj9/l;->a:Lj9/m;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lj9/l;->a:Lj9/m;

    return-void
.end method


# virtual methods
.method public a()Lj9/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/l;->a:Lj9/m;

    .line 2
    .line 3
    return-object v0
.end method
