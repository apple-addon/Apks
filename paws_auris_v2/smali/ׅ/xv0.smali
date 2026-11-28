.class public final Lׅ/xv0;
.super Ljava/lang/Exception;
.source "_"


# static fields
.field private static final serialVersionUID:J = 0x5b2cc1565237327cL


# instance fields
.field public final B:Lׅ/nx1;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/io/IOException;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    sget-object p1, Lׅ/nx1;->H:Lׅ/nx1;

    iput-object p1, p0, Lׅ/xv0;->B:Lׅ/nx1;

    return-void
.end method

.method public constructor <init>(Lׅ/nx1;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lׅ/xv0;->B:Lׅ/nx1;

    return-void
.end method


# virtual methods
.method public final В()Lׅ/nx1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/xv0;->B:Lׅ/nx1;

    .line 2
    .line 3
    return-object v0
.end method
