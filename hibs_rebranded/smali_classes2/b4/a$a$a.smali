.class public Lb4/a$a$a;
.super Ljava/lang/Throwable;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lb4/a$a;


# direct methods
.method public constructor <init>(Lb4/a$a;Lb4/a$a$a;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lb4/a$a$a;->a:Lb4/a$a;

    .line 3
    invoke-static {p1}, Lb4/a$a;->a(Lb4/a$a;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public synthetic constructor <init>(Lb4/a$a;Lb4/a$a$a;Lb4/a$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lb4/a$a$a;-><init>(Lb4/a$a;Lb4/a$a$a;)V

    return-void
.end method


# virtual methods
.method public fillInStackTrace()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/a$a$a;->a:Lb4/a$a;

    .line 2
    .line 3
    invoke-static {v0}, Lb4/a$a;->b(Lb4/a$a;)[Ljava/lang/StackTraceElement;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
