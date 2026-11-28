.class public LKb/f;
.super LKb/b;
.source "SourceFile"


# instance fields
.field public a:LJb/c;


# direct methods
.method public constructor <init>([BLjava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljavax/security/auth/kerberos/KerberosKey;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKb/b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJb/c;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LJb/c;-><init>([BLjava/util/Map;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LKb/f;->a:LJb/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b()LJb/c;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/f;->a:LJb/c;

    .line 2
    .line 3
    return-object v0
.end method
