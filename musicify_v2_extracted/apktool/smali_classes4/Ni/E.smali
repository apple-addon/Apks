.class public final LNi/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNi/D;


# instance fields
.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x200

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    iput-object v0, p0, LNi/E;->b:Ljava/lang/Object;

    .line 3
    new-instance v1, Ljava/io/DataOutputStream;

    invoke-direct {v1, v0}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    iput-object v1, p0, LNi/E;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 2

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNi/E;->b:Ljava/lang/Object;

    .line 5
    new-instance p1, Ltj/c;

    const-string v0, "Java nullability annotation states"

    invoke-direct {p1, v0}, Ltj/c;-><init>(Ljava/lang/String;)V

    .line 6
    new-instance v0, LDi/r;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LDi/r;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    move-result-object p1

    iput-object p1, p0, LNi/E;->c:Ljava/lang/Object;

    return-void
.end method
