.class public abstract Lׅ/ls;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "[\\s\\:\\-_]+"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lׅ/ls;->В:Ljava/util/regex/Pattern;

    .line 9
    .line 10
    return-void
.end method
