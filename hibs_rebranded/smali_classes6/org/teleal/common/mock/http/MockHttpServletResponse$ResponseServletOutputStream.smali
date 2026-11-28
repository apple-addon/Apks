.class Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;
.super Lorg/teleal/common/mock/http/DelegatingServletOutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/common/mock/http/MockHttpServletResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ResponseServletOutputStream"
.end annotation


# instance fields
.field final synthetic this$0:Lorg/teleal/common/mock/http/MockHttpServletResponse;


# direct methods
.method public constructor <init>(Lorg/teleal/common/mock/http/MockHttpServletResponse;Ljava/io/OutputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;->this$0:Lorg/teleal/common/mock/http/MockHttpServletResponse;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lorg/teleal/common/mock/http/DelegatingServletOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public flush()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lorg/teleal/common/mock/http/DelegatingServletOutputStream;->flush()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;->this$0:Lorg/teleal/common/mock/http/MockHttpServletResponse;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public write(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lorg/teleal/common/mock/http/DelegatingServletOutputStream;->write(I)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lorg/teleal/common/mock/http/DelegatingServletOutputStream;->flush()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;->this$0:Lorg/teleal/common/mock/http/MockHttpServletResponse;

    .line 8
    .line 9
    invoke-static {p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->access$000(Lorg/teleal/common/mock/http/MockHttpServletResponse;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
