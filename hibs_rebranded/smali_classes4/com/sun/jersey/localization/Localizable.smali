.class public interface abstract Lcom/sun/jersey/localization/Localizable;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final NOT_LOCALIZABLE:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "\u0000"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/sun/jersey/localization/Localizable;->NOT_LOCALIZABLE:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract getArguments()[Ljava/lang/Object;
.end method

.method public abstract getKey()Ljava/lang/String;
.end method

.method public abstract getResourceBundleName()Ljava/lang/String;
.end method
