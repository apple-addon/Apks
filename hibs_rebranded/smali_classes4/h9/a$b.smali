.class public interface abstract Lh9/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh9/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# static fields
.field public static final a:Lh9/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lh9/a$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lh9/a$b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lh9/a$b;->a:Lh9/a$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract log(Ljava/lang/String;)V
.end method
