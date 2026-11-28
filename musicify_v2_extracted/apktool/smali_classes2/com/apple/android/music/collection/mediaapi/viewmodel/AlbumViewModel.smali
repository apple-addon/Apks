.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/viewmodel/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0010\"\n\u0002\u0008\u0010\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008+\n\u0002\u0010#\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 \u00ff\u00012\u00020\u00012\u00020\u0002:\u0002\u0080\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008$\u0010\u0010J\u0017\u0010\'\u001a\u00020\u000e2\u0008\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\u000e\u00a2\u0006\u0004\u0008)\u0010\u0010J\u0013\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u000e0*\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-\u00a2\u0006\u0004\u0008.\u0010/J\u001f\u00103\u001a\u00020\u00112\u0008\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u001b\u00a2\u0006\u0004\u00083\u00104J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205\u00a2\u0006\u0004\u00087\u00108J\u0019\u0010:\u001a\u00020\u00112\u0008\u00109\u001a\u0004\u0018\u000100H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@H\u0016\u00a2\u0006\u0004\u0008:\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u001b\u0010G\u001a\u0004\u0018\u00010\u00192\u0008\u0010F\u001a\u0004\u0018\u000100H\u0016\u00a2\u0006\u0004\u0008G\u0010HJ!\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010I2\u0008\u0010F\u001a\u0004\u0018\u000100H\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\"\u0010L\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0004\u0008L\u0010MJ!\u0010N\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008N\u0010!J!\u0010O\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008O\u0010!J!\u0010P\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008P\u0010!J\u0019\u0010R\u001a\u00020\u00112\u0008\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008R\u0010SJ\u000f\u0010T\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008T\u0010\u0010J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008V\u0010\u0014J\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010ZH\u0016\u00a2\u0006\u0004\u0008[\u0010\\J\u000f\u0010]\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008]\u0010^J\r\u0010_\u001a\u00020\u0011\u00a2\u0006\u0004\u0008_\u0010^J\u000f\u0010`\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008`\u0010\u0010J\r\u0010a\u001a\u00020\u0011\u00a2\u0006\u0004\u0008a\u0010^J\u0011\u0010b\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008b\u0010cJ\u0019\u0010d\u001a\u00020\u000e2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\u0017\u0010h\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020fH\u0016\u00a2\u0006\u0004\u0008h\u0010iJ\u000f\u0010j\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008j\u0010\u0010J\u0011\u0010l\u001a\u0004\u0018\u00010kH\u0016\u00a2\u0006\u0004\u0008l\u0010mJ\u000f\u0010n\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008n\u0010\u0010J\u0019\u0010p\u001a\u0004\u0018\u00010\u00112\u0006\u0010o\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u0019\u0010t\u001a\u00020s2\u0008\u0010r\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008t\u0010uJ\u000f\u0010v\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008v\u0010\u0010J\u000f\u0010w\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008w\u0010^J\u0010\u0010x\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008x\u0010yJ\u000f\u0010z\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008z\u0010\u0010J\u000f\u0010{\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008{\u0010\u0010J\u0019\u0010}\u001a\u00020\u000e2\u0008\u0010|\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008}\u0010eR(\u0010~\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0004\u0008~\u0010\u007f\u001a\u0006\u0008\u0080\u0001\u0010\u0081\u0001\"\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\'\u0010\u0084\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0084\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u0084\u0001\u0010^\"\u0005\u0008\u0086\u0001\u0010\u0014R(\u0010F\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0004\u0008F\u0010\u007f\u001a\u0006\u0008\u0087\u0001\u0010\u0081\u0001\"\u0006\u0008\u0088\u0001\u0010\u0083\u0001R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001\"\u0006\u0008\u008d\u0001\u0010\u008e\u0001R*\u0010\u008f\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0005\u0008\u008f\u0001\u0010\u007f\u001a\u0006\u0008\u0090\u0001\u0010\u0081\u0001\"\u0006\u0008\u0091\u0001\u0010\u0083\u0001R*\u0010\u0092\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0092\u0001\u0010\u007f\u001a\u0006\u0008\u0093\u0001\u0010\u0081\u0001\"\u0006\u0008\u0094\u0001\u0010\u0083\u0001R0\u0010\u0095\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u001f\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001\u0012\u0005\u0008\u009b\u0001\u0010\u0010\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001\"\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\'\u0010\u009c\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u009c\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u009d\u0001\u0010^\"\u0005\u0008\u009e\u0001\u0010\u0014R&\u0010\u00a0\u0001\u001a\t\u0012\u0004\u0012\u0002000\u009f\u00018\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R\'\u0010\u00a4\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00a4\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u00a4\u0001\u0010^\"\u0005\u0008\u00a5\u0001\u0010\u0014R*\u0010\u00a6\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0005\u0008\u00a6\u0001\u0010\u007f\u001a\u0006\u0008\u00a7\u0001\u0010\u0081\u0001\"\u0006\u0008\u00a8\u0001\u0010\u0083\u0001R\'\u0010\u00a9\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00a9\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u00a9\u0001\u0010^\"\u0005\u0008\u00aa\u0001\u0010\u0014R\'\u0010\u00ab\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00ab\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u00ac\u0001\u0010^\"\u0005\u0008\u00ad\u0001\u0010\u0014R\u001c\u0010\u00af\u0001\u001a\u0005\u0018\u00010\u00ae\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R)\u0010\u00b1\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b1\u0001\u0010\u0096\u0001\u001a\u0006\u0008\u00b2\u0001\u0010\u0098\u0001\"\u0006\u0008\u00b3\u0001\u0010\u009a\u0001R\'\u0010\u00b4\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b4\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u00b4\u0001\u0010^\"\u0005\u0008\u00b5\u0001\u0010\u0014R\'\u0010\u00b6\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b6\u0001\u0010\u0085\u0001\u001a\u0005\u0008\u00b6\u0001\u0010^\"\u0005\u0008\u00b7\u0001\u0010\u0014R\u001d\u0010\u00b8\u0001\u001a\u0008\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R\u001d\u0010\u00ba\u0001\u001a\u0008\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0001\u0010\u00b9\u0001R\u001d\u0010\u00bb\u0001\u001a\u0008\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00bb\u0001\u0010\u00b9\u0001R\u001d\u0010\u00bc\u0001\u001a\u0008\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00bc\u0001\u0010\u00b9\u0001R$\u0010\u00be\u0001\u001a\u000f\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000\u00bd\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00be\u0001\u0010\u00bf\u0001R8\u0010\u00c2\u0001\u001a\u0005\u0018\u00010\u00c0\u00012\n\u0010\u00c1\u0001\u001a\u0005\u0018\u00010\u00c0\u00018\u0016@VX\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001\u001a\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001\"\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001R!\u0010\u00c9\u0001\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00c0\u00010\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001R$\u0010\u00cb\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u00c0\u00010*8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001\u001a\u0005\u0008\u00cd\u0001\u0010,R,\u0010\u00cf\u0001\u001a\u0005\u0018\u00010\u00ce\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001\u001a\u0006\u0008\u00d1\u0001\u0010\u00d2\u0001\"\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001R?\u0010\u00d6\u0001\u001a\u0018\u0012\u0004\u0012\u000200\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001b0\u009f\u0001\u0018\u00010\u00d5\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d6\u0001\u0010\u00bf\u0001\u001a\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001\"\u0006\u0008\u00d9\u0001\u0010\u00da\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\"\u0010\u00db\u0001R#\u0010\u00dc\u0001\u001a\t\u0012\u0004\u0012\u00020<0\u00c8\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00dc\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00dd\u0001\u0010\u00de\u0001R0\u0010\u00df\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u00c8\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00df\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e0\u0001\u0010\u00de\u0001\"\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001R#\u0010\u00e3\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u00c8\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00e3\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e4\u0001\u0010\u00de\u0001R#\u0010\u00e5\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u00c8\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00e5\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e6\u0001\u0010\u00de\u0001R\u001b\u0010\u00e7\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e7\u0001\u0010\u00e8\u0001R\u001c\u0010\u00ea\u0001\u001a\u0005\u0018\u00010\u00e9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ea\u0001\u0010\u00eb\u0001R\u001c\u0010\u00ec\u0001\u001a\u0005\u0018\u00010\u00e9\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ec\u0001\u0010\u00eb\u0001R\'\u0010\u00ee\u0001\u001a\u0012\u0012\r\u0012\u000b \u00ed\u0001*\u0004\u0018\u00010\u00110\u00110\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ee\u0001\u0010\u00ca\u0001R$\u0010\u00ef\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002000I0\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ef\u0001\u0010\u00ca\u0001R)\u0010\u00f0\u0001\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\u001a\u0005\u0008\u00f2\u0001\u0010c\"\u0005\u0008\u00f3\u0001\u0010eR7\u0010\u00f5\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u00c0\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002000I0\u00f4\u00010*8\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00f5\u0001\u0010\u00cc\u0001\u001a\u0005\u0008\u00f6\u0001\u0010,R*\u0010\u00f7\u0001\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u00f7\u0001\u0010\u007f\u001a\u0006\u0008\u00f8\u0001\u0010\u0081\u0001\"\u0006\u0008\u00f9\u0001\u0010\u0083\u0001R\u0019\u0010\u00fc\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001R\u0019\u0010\u00fe\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00fd\u0001\u0010\u00fb\u0001\u00a8\u0006\u0081\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "pageRenderEvent",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "",
        "refreshData",
        "()V",
        "",
        "forceCatalogQuery",
        "reloadData",
        "(Z)V",
        "Lm7/f;",
        "scheme",
        "updateColorScheme",
        "(Lm7/f;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "item",
        "",
        "uiIndex",
        "isPlaylistItemRemovedFromLibrary",
        "removeItemFromEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V",
        "addItemToEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "metricsPageRenderEvent",
        "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "refreshState",
        "Landroid/os/Bundle;",
        "arguments",
        "withArguments",
        "(Landroid/os/Bundle;)V",
        "loadAlbumData",
        "Landroidx/lifecycle/H;",
        "loadAlbumBySong",
        "()Landroidx/lifecycle/H;",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "",
        "storeId",
        "playbackState",
        "updatePlaybackItemState",
        "(Ljava/lang/String;I)Z",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$f;",
        "likeState",
        "updateLikeState",
        "(Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V",
        "collectionId",
        "isCurrentCollection",
        "(Ljava/lang/String;)Z",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
        "error",
        "postError",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V",
        "",
        "collectionPid",
        "(J)Z",
        "pos",
        "getItemAtPos",
        "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "id",
        "getItemById",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "getItemIndexesById",
        "(Ljava/lang/String;)Ljava/util/Set;",
        "onTrackAddedToLibrary",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateItemInViewModelWhenRemovedFromLibrary",
        "updateItemWithDownloadStateInViewModel",
        "updateItemAtPosition",
        "newItem",
        "updateItemInViewModel",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "invalidateOptionsMenu",
        "offlineBannerVisible",
        "setOfflineBannerVisible",
        "mediaEntity",
        "getSearchItemPos",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "",
        "getSearchResultItems",
        "()Ljava/util/List;",
        "isUserCreatedPlaylist",
        "()Z",
        "isExplicitAlbum",
        "reloadFromCloudServiceEvent",
        "hasValidAlbumData",
        "getPreviewPlaybackItem",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "updatePreviewPlaybackItem",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "",
        "progress",
        "updatePreviewPlayProgress",
        "(F)V",
        "updateCollectionPageExtraSection",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestedSongsImpressionData",
        "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "onCollectionAddedToMediaLibrary",
        "viewKey",
        "isDirectlyRelatedContent",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "collection",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "getActionButtonState",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "onCleared",
        "isAutomaticPlayAlbum",
        "loadDataFromRepo",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "submitResponse",
        "onPageDataSourceInitiated",
        "contentItem",
        "isDownloadingCollection",
        "upsellBannerTitle",
        "Ljava/lang/String;",
        "getUpsellBannerTitle",
        "()Ljava/lang/String;",
        "setUpsellBannerTitle",
        "(Ljava/lang/String;)V",
        "isAddMusicMode",
        "Z",
        "setAddMusicMode",
        "getId",
        "setId",
        "persistentId",
        "Ljava/lang/Long;",
        "getPersistentId",
        "()Ljava/lang/Long;",
        "setPersistentId",
        "(Ljava/lang/Long;)V",
        "cloudId",
        "getCloudId",
        "setCloudId",
        "url",
        "getUrl",
        "setUrl",
        "launchMode",
        "I",
        "getLaunchMode",
        "()I",
        "setLaunchMode",
        "(I)V",
        "getLaunchMode$annotations",
        "forceCacheReload",
        "getForceCacheReload",
        "setForceCacheReload",
        "",
        "selectedItemIds",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "isShowOfflineContentOnly",
        "setShowOfflineContentOnly",
        "highlightedTrackId",
        "getHighlightedTrackId",
        "setHighlightedTrackId",
        "isPlayableOnLoad",
        "setPlayableOnLoad",
        "shouldSyncPlaylistToCloud",
        "getShouldSyncPlaylistToCloud",
        "setShouldSyncPlaylistToCloud",
        "LF9/a;",
        "filterByEntity",
        "LF9/a;",
        "filteredOutItemCount",
        "getFilteredOutItemCount",
        "setFilteredOutItemCount",
        "isContainerSelected",
        "setContainerSelected",
        "isAutomaticPlay",
        "setAutomaticPlay",
        "views",
        "Ljava/util/List;",
        "viewsAddedToMusic",
        "viewsAMF",
        "viewsDirectlyRelatedContent",
        "",
        "extraMap",
        "Ljava/util/Map;",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "value",
        "data",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "getData",
        "()Lcom/apple/android/music/mediaapi/models/Album;",
        "setData",
        "(Lcom/apple/android/music/mediaapi/models/Album;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "albumLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "observableAlbum",
        "Landroidx/lifecycle/H;",
        "getObservableAlbum",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "pageResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPageResponse",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setPageResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "",
        "idsToIndex",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "errorLiveData",
        "getErrorLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "invalidateOptionsMenuLiveData",
        "getInvalidateOptionsMenuLiveData",
        "setInvalidateOptionsMenuLiveData",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "offlineBannerVisibleLiveData",
        "getOfflineBannerVisibleLiveData",
        "saveRecyclerViewStatusLiveData",
        "getSaveRecyclerViewStatusLiveData",
        "_artworkColorScheme",
        "Lm7/f;",
        "LNj/r0;",
        "populateLibraryArtwork",
        "LNj/r0;",
        "loadAlbumJob",
        "kotlin.jvm.PlatformType",
        "reloadTrigger",
        "selectedItemSateLiveData",
        "itemPreviewed",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getItemPreviewed",
        "setItemPreviewed",
        "Lkotlin/Pair;",
        "result",
        "getResult",
        "playbackStoreId",
        "getPlaybackStoreId",
        "setPlaybackStoreId",
        "getArtworkColorScheme",
        "()Lm7/f;",
        "artworkColorScheme",
        "getColorScheme",
        "colorScheme",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$a;

.field private static final TAG:Ljava/lang/String; = "AlbumViewModel"


# instance fields
.field private _artworkColorScheme:Lm7/f;

.field private final albumLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ">;"
        }
    .end annotation
.end field

.field private cloudId:Ljava/lang/String;

.field private data:Lcom/apple/android/music/mediaapi/models/Album;

.field private final errorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation
.end field

.field private final extraMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private filterByEntity:LF9/a;

.field private filteredOutItemCount:I

.field private forceCacheReload:Z

.field private highlightedTrackId:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private invalidateOptionsMenuLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isAddMusicMode:Z

.field private isAutomaticPlay:Z

.field private isContainerSelected:Z

.field private isPlayableOnLoad:Z

.field private isShowOfflineContentOnly:Z

.field private itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private launchMode:I

.field private loadAlbumJob:LNj/r0;

.field private metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

.field private final observableAlbum:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ">;"
        }
    .end annotation
.end field

.field private final offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private persistentId:Ljava/lang/Long;

.field private playbackStoreId:Ljava/lang/String;

.field private populateLibraryArtwork:LNj/r0;

.field private final reloadTrigger:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final result:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private final saveRecyclerViewStatusLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private shouldSyncPlaylistToCloud:Z

.field private upsellBannerTitle:Ljava/lang/String;

.field private url:Ljava/lang/String;

.field private final views:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final viewsAMF:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final viewsAddedToMusic:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final viewsDirectlyRelatedContent:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 8

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    const-wide/16 p1, 0x0

    .line 20
    .line 21
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->persistentId:Ljava/lang/Long;

    .line 26
    .line 27
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemIds:Ljava/util/Set;

    .line 33
    .line 34
    const-string v3, "other-versions"

    .line 35
    .line 36
    const-string v4, "related-videos"

    .line 37
    .line 38
    const-string v0, "appears-on"

    .line 39
    .line 40
    const-string v1, "you-might-also-like"

    .line 41
    .line 42
    const-string v2, "more-by-artist"

    .line 43
    .line 44
    const-string v5, "video-extras"

    .line 45
    .line 46
    const-string v6, "audio-extras"

    .line 47
    .line 48
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->views:Ljava/util/List;

    .line 57
    .line 58
    const-string p1, "other-versions"

    .line 59
    .line 60
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsAddedToMusic:Ljava/util/List;

    .line 65
    .line 66
    const-string v4, "other-versions"

    .line 67
    .line 68
    const-string v5, "related-videos"

    .line 69
    .line 70
    const-string v0, "appears-on"

    .line 71
    .line 72
    const-string v1, "you-might-also-like"

    .line 73
    .line 74
    const-string v2, "more-by-artist"

    .line 75
    .line 76
    const-string v3, "friends-who-listened"

    .line 77
    .line 78
    const-string v6, "video-extras"

    .line 79
    .line 80
    const-string v7, "audio-extras"

    .line 81
    .line 82
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-static {p2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsAMF:Ljava/util/List;

    .line 91
    .line 92
    const-string p2, "friends-who-listened"

    .line 93
    .line 94
    const-string p3, "related-videos"

    .line 95
    .line 96
    filled-new-array {p1, p2, p3}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsDirectlyRelatedContent:Ljava/util/List;

    .line 105
    .line 106
    const-string v2, "offers"

    .line 107
    .line 108
    const-string v3, "editorialArtwork"

    .line 109
    .line 110
    const-string v0, "extendedAssetUrls"

    .line 111
    .line 112
    const-string v1, "popularity"

    .line 113
    .line 114
    const-string v4, "editorialVideo"

    .line 115
    .line 116
    const-string v5, "pushNotificationChannelId"

    .line 117
    .line 118
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    move-object v0, p1

    .line 127
    check-cast v0, Ljava/lang/Iterable;

    .line 128
    .line 129
    const/4 v3, 0x0

    .line 130
    const/4 v4, 0x0

    .line 131
    const-string v1, ","

    .line 132
    .line 133
    const/4 v2, 0x0

    .line 134
    const/16 v5, 0x3e

    .line 135
    .line 136
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    new-instance p2, Lkotlin/Pair;

    .line 141
    .line 142
    const-string p3, "extend"

    .line 143
    .line 144
    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    const-string p1, "record-labels"

    .line 148
    .line 149
    const-string p3, "works"

    .line 150
    .line 151
    filled-new-array {p1, p3}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    move-object v0, p1

    .line 160
    check-cast v0, Ljava/lang/Iterable;

    .line 161
    .line 162
    const/4 v3, 0x0

    .line 163
    const/4 v4, 0x0

    .line 164
    const-string v1, ","

    .line 165
    .line 166
    const/4 v2, 0x0

    .line 167
    const/16 v5, 0x3e

    .line 168
    .line 169
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    new-instance p3, Lkotlin/Pair;

    .line 174
    .line 175
    const-string p4, "include"

    .line 176
    .line 177
    invoke-direct {p3, p4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    new-instance p1, Lkotlin/Pair;

    .line 181
    .line 182
    const-string p4, "relate[works]"

    .line 183
    .line 184
    const-string v0, "tracks"

    .line 185
    .line 186
    invoke-direct {p1, p4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    filled-new-array {p2, p3, p1}, [Lkotlin/Pair;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-static {p1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 198
    .line 199
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 200
    .line 201
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 202
    .line 203
    .line 204
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->albumLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 205
    .line 206
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->observableAlbum:Landroidx/lifecycle/H;

    .line 207
    .line 208
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 209
    .line 210
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 211
    .line 212
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 213
    .line 214
    .line 215
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 216
    .line 217
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 218
    .line 219
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 220
    .line 221
    .line 222
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->invalidateOptionsMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 223
    .line 224
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 225
    .line 226
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 227
    .line 228
    .line 229
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 230
    .line 231
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 232
    .line 233
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 234
    .line 235
    .line 236
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->saveRecyclerViewStatusLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 237
    .line 238
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getUrl()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setId(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 254
    .line 255
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 256
    .line 257
    invoke-direct {p1, p2}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->reloadTrigger:Landroidx/lifecycle/MutableLiveData;

    .line 261
    .line 262
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 263
    .line 264
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    invoke-direct {p1, p2}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 272
    .line 273
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 274
    .line 275
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 276
    .line 277
    .line 278
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->result:Landroidx/lifecycle/H;

    .line 279
    .line 280
    return-void
.end method

.method public static final synthetic access$fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/BaseViewModel;->fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMetricsPageRenderEvent$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSelectedItemSateLiveData$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$loadDataFromRepo(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadDataFromRepo(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$onPageDataSourceInitiated(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->onPageDataSourceInitiated()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$submitResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->submitResponse()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumBySong$lambda$2(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final isAutomaticPlayAlbum()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getUrl()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "autoplay"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    const-string v0, "true"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    :goto_0
    return v1
.end method

.method private final isDownloadingCollection(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPersistentId()Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    cmp-long p0, v0, v2

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    :goto_0
    const/4 p0, 0x0

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    instance-of v1, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    move-object v0, p0

    .line 56
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 57
    .line 58
    :cond_1
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->n(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_2

    .line 69
    .line 70
    const/4 p1, 0x2

    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method private static final loadAlbumBySong$lambda$2(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 3

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    array-length v0, p1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    if-nez v0, :cond_4

    .line 17
    .line 18
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const-string v2, "albums"

    .line 34
    .line 35
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    aget-object p1, p1, v1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object p1, v0

    .line 53
    :goto_1
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move-object v1, v0

    .line 61
    :goto_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setId(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setUrl(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method

.method private final loadDataFromRepo(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->d:I

    .line 30
    .line 31
    const-string v3, "views"

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v5, :cond_2

    .line 38
    .line 39
    if-ne v2, v4, :cond_1

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 55
    .line 56
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 68
    .line 69
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsAddedToMusic:Ljava/util/List;

    .line 70
    .line 71
    move-object v6, v2

    .line 72
    check-cast v6, Ljava/lang/Iterable;

    .line 73
    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const-string v7, ","

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/16 v11, 0x3e

    .line 80
    .line 81
    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 90
    .line 91
    iput v5, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->d:I

    .line 92
    .line 93
    invoke-static {v0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_5

    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsAMF:Ljava/util/List;

    .line 112
    .line 113
    move-object v6, v2

    .line 114
    check-cast v6, Ljava/lang/Iterable;

    .line 115
    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v10, 0x0

    .line 118
    const-string v7, ","

    .line 119
    .line 120
    const/4 v8, 0x0

    .line 121
    const/16 v11, 0x3e

    .line 122
    .line 123
    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 132
    .line 133
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->views:Ljava/util/List;

    .line 134
    .line 135
    move-object v6, v2

    .line 136
    check-cast v6, Ljava/lang/Iterable;

    .line 137
    .line 138
    const/4 v9, 0x0

    .line 139
    const/4 v10, 0x0

    .line 140
    const-string v7, ","

    .line 141
    .line 142
    const/4 v8, 0x0

    .line 143
    const/16 v11, 0x3e

    .line 144
    .line 145
    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    :goto_2
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 153
    .line 154
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPersistentId()Ljava/lang/Long;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    if-eqz v2, :cond_7

    .line 169
    .line 170
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 171
    .line 172
    .line 173
    move-result-wide v2

    .line 174
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 175
    .line 176
    .line 177
    :cond_7
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 178
    .line 179
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 187
    .line 188
    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 196
    .line 197
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    new-instance v2, LN6/f$a;

    .line 202
    .line 203
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 204
    .line 205
    .line 206
    new-instance v3, LN6/j;

    .line 207
    .line 208
    const/16 v6, 0x1f4

    .line 209
    .line 210
    invoke-direct {v3, v6}, LN6/j;-><init>(I)V

    .line 211
    .line 212
    .line 213
    iput-object v3, v2, LN6/h$a;->b:LN6/j;

    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    const/4 v6, 0x0

    .line 220
    const/16 v7, 0x8

    .line 221
    .line 222
    if-ne v3, v5, :cond_a

    .line 223
    .line 224
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 225
    .line 226
    if-nez v3, :cond_a

    .line 227
    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    if-eqz v3, :cond_8

    .line 233
    .line 234
    sget-object v3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 235
    .line 236
    iput-object v3, v2, LN6/h$a;->c:LN6/g$a;

    .line 237
    .line 238
    :cond_8
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->filterByEntity:LF9/a;

    .line 239
    .line 240
    if-eqz v3, :cond_9

    .line 241
    .line 242
    invoke-static {v3}, LF9/o;->c(LF9/a;)LM6/d;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    if-eqz v3, :cond_9

    .line 247
    .line 248
    new-instance v8, LM6/c;

    .line 249
    .line 250
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    const-string v9, "singletonList(...)"

    .line 255
    .line 256
    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-direct {v8, v3}, LM6/c;-><init>(Ljava/util/List;)V

    .line 260
    .line 261
    .line 262
    iput-object v8, v2, LN6/f$a;->q:LM6/c;

    .line 263
    .line 264
    :cond_9
    new-instance v3, LN6/f;

    .line 265
    .line 266
    invoke-direct {v3, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    new-instance v3, Ljava/lang/Integer;

    .line 274
    .line 275
    invoke-direct {v3, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 276
    .line 277
    .line 278
    new-instance v8, Ljava/lang/Integer;

    .line 279
    .line 280
    invoke-direct {v8, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 281
    .line 282
    .line 283
    filled-new-array {v3, v8}, [Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    invoke-static {v3}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    new-instance v3, Ljava/lang/Integer;

    .line 296
    .line 297
    invoke-direct {v3, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 298
    .line 299
    .line 300
    new-instance v8, Ljava/lang/Integer;

    .line 301
    .line 302
    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 303
    .line 304
    .line 305
    filled-new-array {v3, v8}, [Ljava/lang/Integer;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-static {v3}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    invoke-virtual {v2, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 318
    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_a
    iput-boolean v6, v2, LN6/h$a;->f:Z

    .line 322
    .line 323
    new-instance v3, LN6/f;

    .line 324
    .line 325
    invoke-direct {v3, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    new-instance v3, Ljava/lang/Integer;

    .line 333
    .line 334
    invoke-direct {v3, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 335
    .line 336
    .line 337
    new-instance v8, Ljava/lang/Integer;

    .line 338
    .line 339
    invoke-direct {v8, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 340
    .line 341
    .line 342
    filled-new-array {v3, v8}, [Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-static {v3}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    new-instance v3, Ljava/lang/Integer;

    .line 355
    .line 356
    invoke-direct {v3, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 357
    .line 358
    .line 359
    new-instance v8, Ljava/lang/Integer;

    .line 360
    .line 361
    invoke-direct {v8, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 362
    .line 363
    .line 364
    new-instance v9, Ljava/lang/Integer;

    .line 365
    .line 366
    invoke-direct {v9, v7}, Ljava/lang/Integer;-><init>(I)V

    .line 367
    .line 368
    .line 369
    filled-new-array {v3, v8, v9}, [Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-static {v3}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-virtual {v2, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 382
    .line 383
    .line 384
    :goto_3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 385
    .line 386
    if-eqz v2, :cond_b

    .line 387
    .line 388
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 389
    .line 390
    .line 391
    move-result-wide v7

    .line 392
    invoke-virtual {v2, v7, v8}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataRequestStartTime(J)V

    .line 393
    .line 394
    .line 395
    :cond_b
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 396
    .line 397
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    invoke-virtual {v3, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    invoke-interface {v2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$d;

    .line 417
    .line 418
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$d;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;)V

    .line 419
    .line 420
    .line 421
    const/4 p0, 0x0

    .line 422
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 423
    .line 424
    iput v4, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$c;->d:I

    .line 425
    .line 426
    invoke-interface {p1, v2, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object p0

    .line 430
    if-ne p0, v1, :cond_c

    .line 431
    .line 432
    :goto_4
    return-object v1

    .line 433
    :cond_c
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 434
    .line 435
    return-object p0
.end method

.method private final onPageDataSourceInitiated()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPersistentId(Ljava/lang/Long;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->playbackStoreId:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isDownloadingCollection(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->playbackStoreId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackState()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private final submitResponse()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    instance-of v1, v1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->populateLibraryArtwork:LNj/r0;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 41
    .line 42
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$f;

    .line 43
    .line 44
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;

    .line 48
    .line 49
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    const/4 v4, 0x2

    .line 53
    invoke-static {v0, v3, v1, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->populateLibraryArtwork:LNj/r0;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 66
    .line 67
    .line 68
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->result:Landroidx/lifecycle/H;

    .line 71
    .line 72
    new-instance v2, Lkotlin/Pair;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Ljava/util/Set;

    .line 85
    .line 86
    if-nez p0, :cond_3

    .line 87
    .line 88
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 89
    .line 90
    :cond_3
    invoke-direct {v2, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f140227

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 14
    .line 15
    invoke-direct {p0, p1, v1, v2, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-eqz v0, :cond_18

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_e

    .line 35
    .line 36
    :cond_1
    if-nez p1, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 48
    .line 49
    invoke-direct {p0, p1, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_3
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    instance-of v4, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    const/4 v0, 0x0

    .line 65
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_5

    .line 70
    .line 71
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    const/4 v5, 0x2

    .line 76
    if-ne v4, v5, :cond_5

    .line 77
    .line 78
    move v4, v3

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    move v4, v2

    .line 81
    :goto_2
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 84
    .line 85
    .line 86
    :cond_6
    if-eqz v0, :cond_7

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    goto :goto_3

    .line 93
    :cond_7
    move v5, v2

    .line 94
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-eqz v6, :cond_8

    .line 99
    .line 100
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    if-eqz v6, :cond_8

    .line 105
    .line 106
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    goto :goto_4

    .line 111
    :cond_8
    move v6, v2

    .line 112
    :goto_4
    if-eqz v0, :cond_9

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    goto :goto_5

    .line 119
    :cond_9
    move v0, v2

    .line 120
    :goto_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    if-eqz v7, :cond_a

    .line 125
    .line 126
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 127
    .line 128
    .line 129
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-eqz p1, :cond_b

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    const/4 v7, 0x4

    .line 140
    if-ne p1, v7, :cond_b

    .line 141
    .line 142
    move p1, v3

    .line 143
    goto :goto_6

    .line 144
    :cond_b
    move p1, v2

    .line 145
    :goto_6
    if-lez v0, :cond_c

    .line 146
    .line 147
    if-lez v5, :cond_c

    .line 148
    .line 149
    if-ne v0, v5, :cond_c

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    if-ne v7, v3, :cond_c

    .line 156
    .line 157
    if-lt v0, v6, :cond_d

    .line 158
    .line 159
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-eqz v7, :cond_e

    .line 164
    .line 165
    :cond_d
    move v7, v3

    .line 166
    goto :goto_7

    .line 167
    :cond_e
    move v7, v2

    .line 168
    :goto_7
    if-lez v5, :cond_f

    .line 169
    .line 170
    if-ne v5, v6, :cond_f

    .line 171
    .line 172
    if-ne v0, v6, :cond_f

    .line 173
    .line 174
    move v5, v3

    .line 175
    goto :goto_8

    .line 176
    :cond_f
    move v5, v2

    .line 177
    :goto_8
    if-lez v0, :cond_10

    .line 178
    .line 179
    if-lez v6, :cond_10

    .line 180
    .line 181
    if-ge v0, v6, :cond_10

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-ne v8, v3, :cond_10

    .line 188
    .line 189
    move v8, v3

    .line 190
    goto :goto_9

    .line 191
    :cond_10
    move v8, v2

    .line 192
    :goto_9
    if-lez v0, :cond_11

    .line 193
    .line 194
    if-lez v6, :cond_11

    .line 195
    .line 196
    if-ne v0, v6, :cond_11

    .line 197
    .line 198
    move v0, v3

    .line 199
    goto :goto_a

    .line 200
    :cond_11
    move v0, v2

    .line 201
    :goto_a
    if-nez v5, :cond_17

    .line 202
    .line 203
    if-eqz v7, :cond_12

    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    if-ne p0, v3, :cond_12

    .line 210
    .line 211
    goto :goto_c

    .line 212
    :cond_12
    const p0, 0x7f140229

    .line 213
    .line 214
    .line 215
    if-eqz v4, :cond_13

    .line 216
    .line 217
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 218
    .line 219
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 220
    .line 221
    invoke-direct {p1, v0, p0, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 222
    .line 223
    .line 224
    goto :goto_d

    .line 225
    :cond_13
    if-nez v8, :cond_16

    .line 226
    .line 227
    if-eqz v0, :cond_14

    .line 228
    .line 229
    goto :goto_b

    .line 230
    :cond_14
    if-eqz p1, :cond_15

    .line 231
    .line 232
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 233
    .line 234
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->LOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 235
    .line 236
    invoke-direct {p1, p0, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 237
    .line 238
    .line 239
    goto :goto_d

    .line 240
    :cond_15
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 241
    .line 242
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 243
    .line 244
    invoke-direct {p1, p0, v1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 245
    .line 246
    .line 247
    goto :goto_d

    .line 248
    :cond_16
    :goto_b
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 249
    .line 250
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOAD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 251
    .line 252
    invoke-direct {p1, v0, p0, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 253
    .line 254
    .line 255
    goto :goto_d

    .line 256
    :cond_17
    :goto_c
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 257
    .line 258
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 259
    .line 260
    const v0, 0x7f14022a

    .line 261
    .line 262
    .line 263
    invoke-direct {p1, p0, v0, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 264
    .line 265
    .line 266
    :goto_d
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    return-object p1

    .line 270
    :cond_18
    :goto_e
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 271
    .line 272
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 273
    .line 274
    invoke-direct {p0, p1, v1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 275
    .line 276
    .line 277
    return-object p0
.end method

.method public getArtworkColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->_artworkColorScheme:Lm7/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getColorScheme()Lm7/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->_artworkColorScheme:Lm7/f;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lm7/c;->g:Lm7/c$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p0, Lja/c;->X:Lai/t;

    .line 13
    .line 14
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LQj/x0;

    .line 19
    .line 20
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public getData()Lcom/apple/android/music/mediaapi/models/Album;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->data:Lcom/apple/android/music/mediaapi/models/Album;

    return-object p0
.end method

.method public bridge synthetic getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    move-result-object p0

    return-object p0
.end method

.method public final getErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFilteredOutItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getForceCacheReload()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return p0
.end method

.method public getHighlightedTrackId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInvalidateOptionsMenuLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->invalidateOptionsMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string v0, "tracks"

    .line 14
    .line 15
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    aget-object p0, p0, p1

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/util/Set;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    const-string v1, "tracks"

    .line 44
    .line 45
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 50
    .line 51
    if-eqz p0, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    check-cast p1, Ljava/lang/Iterable;

    .line 60
    .line 61
    invoke-static {p1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/lang/Number;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    aget-object p0, p0, p1

    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_0
    return-object v0
.end method

.method public getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/util/Set;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object v0
.end method

.method public final getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLaunchMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->launchMode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getObservableAlbum()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->observableAlbum:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfflineBannerVisibleLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->playbackStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->result:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSaveRecyclerViewStatusLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->saveRecyclerViewStatusLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 0

    .line 1
    const-string p0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, -0x1

    .line 7
    return p0
.end method

.method public getSearchResultItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSelectedItemIds()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShouldSyncPlaylistToCloud()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getUpsellBannerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->upsellBannerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasValidAlbumData()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    :goto_1
    move p0, v0

    .line 26
    :goto_2
    xor-int/2addr p0, v0

    .line 27
    return p0
.end method

.method public invalidateOptionsMenu()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->invalidateOptionsMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAutomaticPlay()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return p0
.end method

.method public isContainerSelected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return p0
.end method

.method public isCurrentCollection(J)Z
    .locals 4

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_2

    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long p1, v0, p1

    if-nez p1, :cond_2

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    move-result-object p0

    if-eqz p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public isCurrentCollection(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v2

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v1

    :goto_1
    if-eqz p1, :cond_3

    .line 2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    move v3, v2

    goto :goto_3

    :cond_3
    :goto_2
    move v3, v1

    :goto_3
    if-nez v0, :cond_4

    if-nez v3, :cond_4

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    move-result-object p0

    if-eqz p0, :cond_4

    return v1

    :cond_4
    return v2
.end method

.method public isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "viewKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsDirectlyRelatedContent:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->viewsAMF:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    return-object v1
.end method

.method public final isExplicitAlbum()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne p0, v1, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    return v0
.end method

.method public isPlayableOnLoad()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public isUserCreatedPlaylist()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final loadAlbumBySong()Landroidx/lifecycle/H;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Song;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 23
    .line 24
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, LW/n;

    .line 46
    .line 47
    const/4 v2, 0x6

    .line 48
    invoke-direct {v1, p0, v2}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, v1}, Landroidx/lifecycle/Transformations;->a(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public final loadAlbumData()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v2, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$b;

    .line 18
    .line 19
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    invoke-static {v0, v2, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumJob:LNj/r0;

    .line 28
    .line 29
    return-void
.end method

.method public metricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->populateLibraryArtwork:LNj/r0;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-interface {p0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public onCollectionAddedToMediaLibrary()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseViewModel;->updateLibraryAttributesForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p3

    .line 6
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;

    .line 7
    .line 8
    iget v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->d:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;

    .line 21
    .line 22
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->d:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    iget-object p1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object v0, p0

    .line 63
    :goto_1
    instance-of v2, v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 64
    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    move-object p0, v0

    .line 68
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 69
    .line 70
    :cond_4
    invoke-static {p0}, LF9/o;->n(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iput-object p1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    iput v1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel$e;->d:I

    .line 77
    .line 78
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, p3, :cond_5

    .line 83
    .line 84
    return-object p3

    .line 85
    :cond_5
    :goto_2
    check-cast p0, Ljava/lang/Long;

    .line 86
    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    if-eqz p1, :cond_6

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 98
    .line 99
    .line 100
    move-result-wide p2

    .line 101
    invoke-virtual {p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 102
    .line 103
    .line 104
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method

.method public postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public refreshData()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->result:Landroidx/lifecycle/H;

    .line 4
    .line 5
    new-instance v2, Lkotlin/Pair;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/util/Set;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 22
    .line 23
    :cond_0
    invoke-direct {v2, v3, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public refreshState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public reloadData(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->saveRecyclerViewStatusLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumData()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V
    .locals 0

    .line 1
    const-string p2, "item"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setAutomaticPlay(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContainerSelected(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return-void
.end method

.method public setData(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->data:Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->albumLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setFilteredOutItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setForceCacheReload(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHighlightedTrackId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setInvalidateOptionsMenuLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->invalidateOptionsMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public setLaunchMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->launchMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineBannerVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-void
.end method

.method public setPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayableOnLoad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaybackStoreId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->playbackStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShouldSyncPlaylistToCloud(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setUpsellBannerTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->upsellBannerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public updateCollectionPageExtraSection()V
    .locals 0

    .line 1
    return-void
.end method

.method public final updateColorScheme(Lm7/f;)V
    .locals 1

    .line 1
    const-string v0, "scheme"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->_artworkColorScheme:Lm7/f;

    .line 7
    .line 8
    return-void
.end method

.method public updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public updateItemInViewModelWhenRemovedFromLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final updateLikeState(Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V
    .locals 2

    .line 1
    const-string v0, "likeState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p0, v0

    .line 19
    :goto_0
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move-object v0, p0

    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 25
    .line 26
    :cond_1
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLikedState(I)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final updatePlaybackItemState(Ljava/lang/String;I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 5
    .line 6
    if-eqz v1, :cond_6

    .line 7
    .line 8
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_6

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->idsToIndex:Ljava/util/Map;

    .line 16
    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/Set;

    .line 25
    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    check-cast p1, Ljava/lang/Iterable;

    .line 29
    .line 30
    invoke-static {p1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/Number;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    const-string v1, "tracks"

    .line 53
    .line 54
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 59
    .line 60
    if-eqz p0, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    aget-object p0, p0, p1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const/4 p0, 0x0

    .line 72
    :goto_0
    if-eqz p0, :cond_6

    .line 73
    .line 74
    if-eq p2, v2, :cond_2

    .line 75
    .line 76
    if-nez p2, :cond_1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    move p1, v0

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    :goto_1
    move p1, v2

    .line 82
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move p2, v0

    .line 102
    :goto_3
    if-nez p2, :cond_6

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-eqz p0, :cond_4

    .line 109
    .line 110
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaying(Ljava/lang/Boolean;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    return v2

    .line 118
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 119
    .line 120
    const-string p1, "-1"

    .line 121
    .line 122
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p0

    .line 126
    :cond_6
    return v0
.end method

.method public updatePreviewPlayProgress(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float v2, p1, v1

    .line 8
    .line 9
    if-gez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, p1

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/16 v2, 0x64

    .line 22
    .line 23
    int-to-float v2, v2

    .line 24
    div-float/2addr v1, v2

    .line 25
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    const/high16 v0, 0x42c80000    # 100.0f

    .line 33
    .line 34
    cmpl-float p1, p1, v0

    .line 35
    .line 36
    if-ltz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAddMusicMode:Z

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method

.method public updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final withArguments(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "adamId"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setId(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const-string v3, "medialibrary_pid"

    .line 20
    .line 21
    invoke-virtual {p1, v3, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v3, v0

    .line 31
    :goto_1
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPersistentId(Ljava/lang/Long;)V

    .line 32
    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const-string v3, "url"

    .line 37
    .line 38
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v3, v0

    .line 44
    :goto_2
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setUrl(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    const-string v3, "cloudUId"

    .line 50
    .line 51
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-object v3, v0

    .line 57
    :goto_3
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setCloudId(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    const-string v4, "launchMode"

    .line 64
    .line 65
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    move v4, v3

    .line 71
    :goto_4
    invoke-virtual {p0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setLaunchMode(I)V

    .line 72
    .line 73
    .line 74
    if-eqz p1, :cond_5

    .line 75
    .line 76
    const-string v4, "repo_cache_reload"

    .line 77
    .line 78
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    goto :goto_5

    .line 83
    :cond_5
    move v4, v3

    .line 84
    :goto_5
    invoke-virtual {p0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setForceCacheReload(Z)V

    .line 85
    .line 86
    .line 87
    if-eqz p1, :cond_6

    .line 88
    .line 89
    const-string v4, "intent_key_library_downloaded_music"

    .line 90
    .line 91
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto :goto_6

    .line 96
    :cond_6
    move v4, v3

    .line 97
    :goto_6
    invoke-virtual {p0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setShowOfflineContentOnly(Z)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPersistentId()Ljava/lang/Long;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v4, :cond_7

    .line 105
    .line 106
    goto :goto_7

    .line 107
    :cond_7
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide v4

    .line 111
    cmp-long v1, v4, v1

    .line 112
    .line 113
    if-nez v1, :cond_8

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getUrl()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setId(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    :goto_7
    if-eqz p1, :cond_9

    .line 131
    .line 132
    const-string v1, "playableOnLoad"

    .line 133
    .line 134
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    :cond_9
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPlayableOnLoad(Z)V

    .line 139
    .line 140
    .line 141
    if-eqz p1, :cond_a

    .line 142
    .line 143
    const-string v1, "highlightItemId"

    .line 144
    .line 145
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    goto :goto_8

    .line 150
    :cond_a
    move-object v1, v0

    .line 151
    :goto_8
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setHighlightedTrackId(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    if-eqz p1, :cond_b

    .line 155
    .line 156
    const-string v0, "intent_key_filter_by_entity"

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    move-object v0, p1

    .line 163
    check-cast v0, LF9/a;

    .line 164
    .line 165
    :cond_b
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->filterByEntity:LF9/a;

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_c

    .line 172
    .line 173
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 174
    .line 175
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 176
    .line 177
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->offlineBannerVisibleLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 182
    .line 183
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :goto_9
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlayAlbum()Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setAutomaticPlay(Z)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlay()Z

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    return-void
.end method
