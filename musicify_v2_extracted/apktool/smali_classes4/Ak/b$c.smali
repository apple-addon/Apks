.class public final LAk/b$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LAk/h<",
        "Ljk/F;",
        "Ljk/F;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LAk/b$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAk/b$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAk/b$c;->a:LAk/b$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljk/F;

    .line 2
    .line 3
    return-object p1
.end method
