.class public final Lj3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/c;


# static fields
.field public static final b:Lj3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lj3/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj3/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lj3/b;->b:Lj3/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b()Lj3/b;
    .locals 1

    .line 1
    sget-object v0, Lj3/b;->b:Lj3/b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    return-void
.end method
