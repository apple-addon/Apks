package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ÿ\u00012\u00020\u00012\u00020\u0002:\u0002\u0080\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0010J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0*¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u001b¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010:\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\b:\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bD\u0010EJ\u001b\u0010G\u001a\u0004\u0018\u00010\u00192\b\u0010F\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010I2\b\u0010F\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\bJ\u0010KJ\"\u0010L\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bL\u0010MJ!\u0010N\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bN\u0010!J!\u0010O\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bO\u0010!J!\u0010P\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010C\u001a\u00020\u001bH\u0016¢\u0006\u0004\bP\u0010!J\u0019\u0010R\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u000eH\u0016¢\u0006\u0004\bT\u0010\u0010J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010\u0014J\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u0019H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010ZH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u0011¢\u0006\u0004\b_\u0010^J\u000f\u0010`\u001a\u00020\u000eH\u0016¢\u0006\u0004\b`\u0010\u0010J\r\u0010a\u001a\u00020\u0011¢\u0006\u0004\ba\u0010^J\u0011\u0010b\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010h\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u000eH\u0016¢\u0006\u0004\bj\u0010\u0010J\u0011\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u000eH\u0016¢\u0006\u0004\bn\u0010\u0010J\u0019\u0010p\u001a\u0004\u0018\u00010\u00112\u0006\u0010o\u001a\u000200H\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u00020s2\b\u0010r\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u000eH\u0014¢\u0006\u0004\bv\u0010\u0010J\u000f\u0010w\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010^J\u0010\u0010x\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u000eH\u0002¢\u0006\u0004\bz\u0010\u0010J\u000f\u0010{\u001a\u00020\u000eH\u0002¢\u0006\u0004\b{\u0010\u0010J\u0019\u0010}\u001a\u00020\u000e2\b\u0010|\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b}\u0010eR(\u0010~\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R'\u0010\u0084\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0084\u0001\u0010^\"\u0005\b\u0086\u0001\u0010\u0014R(\u0010F\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0004\bF\u0010\u007f\u001a\u0006\b\u0087\u0001\u0010\u0081\u0001\"\u0006\b\u0088\u0001\u0010\u0083\u0001R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u008f\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u008f\u0001\u0010\u007f\u001a\u0006\b\u0090\u0001\u0010\u0081\u0001\"\u0006\b\u0091\u0001\u0010\u0083\u0001R*\u0010\u0092\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u0092\u0001\u0010\u007f\u001a\u0006\b\u0093\u0001\u0010\u0081\u0001\"\u0006\b\u0094\u0001\u0010\u0083\u0001R0\u0010\u0095\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u0012\u0005\b\u009b\u0001\u0010\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010\u009c\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u009c\u0001\u0010\u0085\u0001\u001a\u0005\b\u009d\u0001\u0010^\"\u0005\b\u009e\u0001\u0010\u0014R&\u0010 \u0001\u001a\t\u0012\u0004\u0012\u0002000\u009f\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R'\u0010¤\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¤\u0001\u0010\u0085\u0001\u001a\u0005\b¤\u0001\u0010^\"\u0005\b¥\u0001\u0010\u0014R*\u0010¦\u0001\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b¦\u0001\u0010\u007f\u001a\u0006\b§\u0001\u0010\u0081\u0001\"\u0006\b¨\u0001\u0010\u0083\u0001R'\u0010©\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b©\u0001\u0010\u0085\u0001\u001a\u0005\b©\u0001\u0010^\"\u0005\bª\u0001\u0010\u0014R'\u0010«\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b«\u0001\u0010\u0085\u0001\u001a\u0005\b¬\u0001\u0010^\"\u0005\b\u00ad\u0001\u0010\u0014R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R)\u0010±\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010\u0096\u0001\u001a\u0006\b²\u0001\u0010\u0098\u0001\"\u0006\b³\u0001\u0010\u009a\u0001R'\u0010´\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0085\u0001\u001a\u0005\b´\u0001\u0010^\"\u0005\bµ\u0001\u0010\u0014R'\u0010¶\u0001\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u0085\u0001\u001a\u0005\b¶\u0001\u0010^\"\u0005\b·\u0001\u0010\u0014R\u001d\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001d\u0010º\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010¹\u0001R\u001d\u0010»\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¹\u0001R\u001d\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u0002000Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¹\u0001R$\u0010¾\u0001\u001a\u000f\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R8\u0010Â\u0001\u001a\u0005\u0018\u00010À\u00012\n\u0010Á\u0001\u001a\u0005\u0018\u00010À\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R!\u0010É\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010À\u00010È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R$\u0010Ë\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010À\u00010*8\u0006¢\u0006\u000f\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0005\bÍ\u0001\u0010,R,\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R?\u0010Ö\u0001\u001a\u0018\u0012\u0004\u0012\u000200\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001b0\u009f\u0001\u0018\u00010Õ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÖ\u0001\u0010¿\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\"\u0010Û\u0001R#\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020<0È\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010Ê\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R0\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010Ê\u0001\u001a\u0006\bà\u0001\u0010Þ\u0001\"\u0006\bá\u0001\u0010â\u0001R#\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006¢\u0006\u0010\n\u0006\bã\u0001\u0010Ê\u0001\u001a\u0006\bä\u0001\u0010Þ\u0001R#\u0010å\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110È\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010Ê\u0001\u001a\u0006\bæ\u0001\u0010Þ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001c\u0010ê\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010ë\u0001R'\u0010î\u0001\u001a\u0012\u0012\r\u0012\u000b í\u0001*\u0004\u0018\u00010\u00110\u00110È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Ê\u0001R$\u0010ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002000I0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010Ê\u0001R)\u0010ð\u0001\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0005\bò\u0001\u0010c\"\u0005\bó\u0001\u0010eR7\u0010õ\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0007\u0012\u0005\u0018\u00010À\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002000I0ô\u00010*8\u0006¢\u0006\u000f\n\u0006\bõ\u0001\u0010Ì\u0001\u001a\u0005\bö\u0001\u0010,R*\u0010÷\u0001\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b÷\u0001\u0010\u007f\u001a\u0006\bø\u0001\u0010\u0081\u0001\"\u0006\bù\u0001\u0010\u0083\u0001R\u0019\u0010ü\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010û\u0001R\u0019\u0010þ\u0001\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010û\u0001¨\u0006\u0081\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "refreshData", "()V", "", "forceCatalogQuery", "reloadData", "(Z)V", "Lm7/f;", "scheme", "updateColorScheme", "(Lm7/f;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "item", "", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "refreshState", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "loadAlbumData", "Landroidx/lifecycle/H;", "loadAlbumBySong", "()Landroidx/lifecycle/H;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "", "storeId", "playbackState", "updatePlaybackItemState", "(Ljava/lang/String;I)Z", "Lcom/apple/android/medialibrary/library/MediaLibrary$f;", "likeState", "updateLikeState", "(Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V", "collectionId", "isCurrentCollection", "(Ljava/lang/String;)Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "", "collectionPid", "(J)Z", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemInViewModelWhenRemovedFromLibrary", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "newItem", "updateItemInViewModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "invalidateOptionsMenu", "offlineBannerVisible", "setOfflineBannerVisible", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getSearchResultItems", "()Ljava/util/List;", "isUserCreatedPlaylist", "()Z", "isExplicitAlbum", "reloadFromCloudServiceEvent", "hasValidAlbumData", "getPreviewPlaybackItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "updatePreviewPlaybackItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "onCollectionAddedToMediaLibrary", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "onCleared", "isAutomaticPlayAlbum", "loadDataFromRepo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitResponse", "onPageDataSourceInitiated", "contentItem", "isDownloadingCollection", "upsellBannerTitle", "Ljava/lang/String;", "getUpsellBannerTitle", "()Ljava/lang/String;", "setUpsellBannerTitle", "(Ljava/lang/String;)V", "isAddMusicMode", "Z", "setAddMusicMode", "getId", "setId", "persistentId", "Ljava/lang/Long;", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "url", "getUrl", "setUrl", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "forceCacheReload", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "LF9/a;", "filterByEntity", "LF9/a;", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "isContainerSelected", "setContainerSelected", "isAutomaticPlay", "setAutomaticPlay", "views", "Ljava/util/List;", "viewsAddedToMusic", "viewsAMF", "viewsDirectlyRelatedContent", "", "extraMap", "Ljava/util/Map;", "Lcom/apple/android/music/mediaapi/models/Album;", "value", "data", "Lcom/apple/android/music/mediaapi/models/Album;", "getData", "()Lcom/apple/android/music/mediaapi/models/Album;", "setData", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "Landroidx/lifecycle/MutableLiveData;", "albumLiveData", "Landroidx/lifecycle/MutableLiveData;", "observableAlbum", "Landroidx/lifecycle/H;", "getObservableAlbum", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "", "idsToIndex", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "errorLiveData", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "invalidateOptionsMenuLiveData", "getInvalidateOptionsMenuLiveData", "setInvalidateOptionsMenuLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "offlineBannerVisibleLiveData", "getOfflineBannerVisibleLiveData", "saveRecyclerViewStatusLiveData", "getSaveRecyclerViewStatusLiveData", "_artworkColorScheme", "Lm7/f;", "LNj/r0;", "populateLibraryArtwork", "LNj/r0;", "loadAlbumJob", "kotlin.jvm.PlatformType", "reloadTrigger", "selectedItemSateLiveData", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "setItemPreviewed", "Lkotlin/Pair;", "result", "getResult", "playbackStoreId", "getPlaybackStoreId", "setPlaybackStoreId", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "getColorScheme", "colorScheme", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumViewModel extends com.apple.android.music.common.BaseViewModel implements com.apple.android.music.collection.mediaapi.viewmodel.g {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.a Companion = null;
    private static final java.lang.String TAG = "AlbumViewModel";
    private p258m7.f _artworkColorScheme;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.Album> albumLiveData;
    private java.lang.String cloudId;
    private com.apple.android.music.mediaapi.models.Album data;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> errorLiveData;
    private final java.util.Map<java.lang.String, java.lang.String> extraMap;
    private F9.a filterByEntity;
    private int filteredOutItemCount;
    private boolean forceCacheReload;
    private java.lang.String highlightedTrackId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f39375id;
    private java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> idsToIndex;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> invalidateOptionsMenuLiveData;
    private boolean isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private boolean isPlayableOnLoad;
    private boolean isShowOfflineContentOnly;
    private com.apple.android.music.mediaapi.models.MediaEntity itemPreviewed;
    private int launchMode;
    private Nj.InterfaceC1721r0 loadAlbumJob;
    private com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent;
    private final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Album> observableAlbum;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> offlineBannerVisibleLiveData;
    private com.apple.android.music.mediaapi.repository.MediaApiResponse pageResponse;
    private java.lang.Long persistentId;
    private java.lang.String playbackStoreId;
    private Nj.InterfaceC1721r0 populateLibraryArtwork;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> reloadTrigger;
    private final androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.mediaapi.models.Album, java.util.Set<java.lang.String>>> result;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> saveRecyclerViewStatusLiveData;
    private final java.util.Set<java.lang.String> selectedItemIds;
    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> selectedItemSateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private java.lang.String upsellBannerTitle;
    private java.lang.String url;
    private final java.util.List<java.lang.String> views;
    private final java.util.List<java.lang.String> viewsAMF;
    private final java.util.List<java.lang.String> viewsAddedToMusic;
    private final java.util.List<java.lang.String> viewsDirectlyRelatedContent;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$loadAlbumData$1", f = "AlbumViewModel.kt", l = {228}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39377b;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.b> r2) {
                r0 = this;
                r0.f39377b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b r1 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r0.f39377b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39376a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f39376a = r2
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = r3.f39377b
                java.lang.Object r3 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$loadDataFromRepo(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {263, 318}, m = "loadDataFromRepo")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39381d;

        public c(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.c> r2) {
                r0 = this;
                r0.f39380c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39379b = r2
                int r2 = r1.f39381d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39381d = r2
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r1.f39380c
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$loadDataFromRepo(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39382a;

        public d(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f39382a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                r9 = this;
                r11 = 1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                java.util.Objects.toString(r10)
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r9 = r9.f39382a
                if (r10 == 0) goto L10
                r9.setPageResponse(r10)
            L10:
                r0 = 0
                if (r10 == 0) goto L18
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r10.getData()
                goto L19
            L18:
                r1 = r0
            L19:
                if (r1 == 0) goto L175
                int r2 = r1.length
                if (r2 != 0) goto L20
                goto L175
            L20:
                com.apple.android.music.figarometrics.events.PageRenderEvent r2 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getMetricsPageRenderEvent$p(r9)
                r3 = 0
                if (r2 == 0) goto L38
                if (r10 == 0) goto L34
                java.lang.Boolean r10 = r10.getFromCache()
                if (r10 == 0) goto L34
                boolean r10 = r10.booleanValue()
                goto L35
            L34:
                r10 = r3
            L35:
                r2.setPrimaryDataResponseCached(r10)
            L38:
                r10 = r1[r3]
                boolean r2 = r10 instanceof com.apple.android.music.mediaapi.models.Album
                if (r2 == 0) goto L41
                com.apple.android.music.mediaapi.models.Album r10 = (com.apple.android.music.mediaapi.models.Album) r10
                goto L42
            L41:
                r10 = r0
            L42:
                r9.setData(r10)
                r10 = r1[r3]
                java.util.Map r10 = r10.getRelationships()
                if (r10 == 0) goto L5c
                java.lang.String r1 = "tracks"
                java.lang.Object r10 = r10.get(r1)
                com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
                if (r10 == 0) goto L5c
                java.util.Map r10 = r10.getIdsToIndex()
                goto L5d
            L5c:
                r10 = r0
            L5d:
                r9.setIdsToIndex(r10)
                java.lang.String r10 = r9.getUrl()
                if (r10 != 0) goto L75
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 == 0) goto L71
                java.lang.String r10 = r10.getUrl()
                goto L72
            L71:
                r10 = r0
            L72:
                r9.setUrl(r10)
            L75:
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 == 0) goto L10a
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
                if (r10 == 0) goto L10a
                boolean r10 = r10.getInMyLibrary()
                if (r10 != r11) goto L10a
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 == 0) goto L108
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getTrackEntities()
                if (r10 == 0) goto L108
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                int r2 = r10.length
                r4 = r3
            L9a:
                if (r4 >= r2) goto L10c
                r5 = r10[r4]
                java.lang.String r6 = "<this>"
                kotlin.jvm.internal.l.g(r5, r6)
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
                if (r6 == 0) goto Lae
                java.util.Map r6 = r6.getOffers()
                goto Laf
            Lae:
                r6 = r0
            Laf:
                if (r6 != 0) goto Lc0
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
                if (r6 == 0) goto Lbc
                com.apple.android.music.mediaapi.models.internals.PlayParams r6 = r6.getPlayParams()
                goto Lbd
            Lbc:
                r6 = r0
            Lbd:
                if (r6 != 0) goto Lc0
                goto L100
            Lc0:
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r5.getLibraryAttributes()
                boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r7 == 0) goto Lcb
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r6
                goto Lcc
            Lcb:
                r6 = r0
            Lcc:
                if (r6 == 0) goto Ld3
                boolean r6 = r6.isAvailable()
                goto Ld4
            Ld3:
                r6 = r3
            Ld4:
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r5.getAttributes()
                if (r7 == 0) goto Le7
                java.util.Map r7 = r7.getOffers()
                if (r7 == 0) goto Le7
                java.lang.String r8 = "subscription"
                boolean r7 = r7.containsKey(r8)
                goto Le8
            Le7:
                r7 = r3
            Le8:
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r5.getAttributes()
                if (r8 == 0) goto Lf3
                com.apple.android.music.mediaapi.models.internals.PlayParams r8 = r8.getPlayParams()
                goto Lf4
            Lf3:
                r8 = r0
            Lf4:
                if (r8 == 0) goto Lf8
                r8 = r11
                goto Lf9
            Lf8:
                r8 = r3
            Lf9:
                if (r7 != 0) goto Lfd
                if (r8 == 0) goto L100
            Lfd:
                if (r6 != 0) goto L100
                goto L101
            L100:
                r5 = r0
            L101:
                if (r5 == 0) goto L106
                r1.add(r5)
            L106:
                int r4 = r4 + r11
                goto L9a
            L108:
                r1 = r0
                goto L10c
            L10a:
                bi.x r1 = p042bi.x.f36258a
            L10c:
                if (r1 == 0) goto L133
                r10 = r1
                java.util.Collection r10 = (java.util.Collection) r10
                boolean r10 = r10.isEmpty()
                r10 = r10 ^ r11
                if (r10 != r11) goto L133
                com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
                if (r10 == 0) goto L133
                com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
                boolean r10 = r10.isReady()
                if (r10 != r11) goto L133
                u3.a r10 = androidx.lifecycle.c0.a(r9)
                com.apple.android.music.collection.mediaapi.viewmodel.e r11 = new com.apple.android.music.collection.mediaapi.viewmodel.e
                r11.<init>(r1, r9, r0)
                r1 = 3
                Nj.C1699g.c(r10, r0, r0, r11, r1)
            L133:
                com.apple.android.music.figarometrics.events.PageRenderEvent r10 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getMetricsPageRenderEvent$p(r9)
                if (r10 == 0) goto L140
                long r0 = java.lang.System.currentTimeMillis()
                r10.setPrimaryDataParseEndTime(r0)
            L140:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$onPageDataSourceInitiated(r9)
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 == 0) goto L159
                com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
                if (r10 == 0) goto L159
                java.lang.Boolean r10 = r10.getHasExtendedUrls()
                if (r10 == 0) goto L159
                boolean r3 = r10.booleanValue()
            L159:
                if (r3 == 0) goto L171
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 == 0) goto L171
                com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r10 = W9.b.f24827a
                u3.a r10 = androidx.lifecycle.c0.a(r9)
                com.apple.android.music.mediaapi.models.Album r11 = r9.getData()
                kotlin.jvm.internal.l.d(r11)
                W9.b.b(r10, r11)
            L171:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$submitResponse(r9)
                goto L1ab
            L175:
                com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
                if (r10 != 0) goto L192
                androidx.lifecycle.MutableLiveData r10 = r9.getErrorLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.i r11 = new com.apple.android.music.collection.mediaapi.viewmodel.i
                com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY
                r11.<init>(r0)
                r10.postValue(r11)
                com.apple.android.music.mediaapi.models.Album r10 = new com.apple.android.music.mediaapi.models.Album
                r10.<init>()
                r9.setData(r10)
                goto L1a8
            L192:
                java.lang.String r10 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                java.lang.Throwable r11 = new java.lang.Throwable
                r11.<init>()
                java.lang.Throwable r11 = r11.fillInStackTrace()
                java.lang.String r0 = "MediaApi response is null or empty. Displaying previously cached album data instead."
                int r10 = android.util.Log.w(r10, r0, r11)
                Nj.K.c(r10)
            L1a8:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$submitResponse(r9)
            L1ab:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {509}, m = "onTrackAddedToLibrary")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f39383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39386d;

        public e(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.e> r2) {
                r0 = this;
                r0.f39385c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f39384b = r3
                int r3 = r2.f39386d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f39386d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r2.f39385c
                java.lang.Object r2 = r1.onTrackAddedToLibrary(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$submitResponse$2", f = "AlbumViewModel.kt", l = {406}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel f39388b;

        public g(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.g> r2) {
                r0 = this;
                r0.f39388b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g r1 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r0.f39388b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39387a
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r4.f39388b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L78
                goto L2d
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.Album r5 = r2.getData()     // Catch: java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L78
                r4.f39387a = r3     // Catch: java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L78
                java.lang.Object r4 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$fetchLibraryArtworksIfNeeded(r2, r5, r4)     // Catch: java.lang.Exception -> L2a java.util.concurrent.CancellationException -> L78
                if (r4 != r0) goto L2d
                return r0
            L2a:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
            L2d:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                java.util.concurrent.atomic.AtomicBoolean r4 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$isCatalogSubmitted(r2)
                r4.get()
                java.util.concurrent.atomic.AtomicBoolean r4 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$isCatalogSubmitted(r2)
                boolean r4 = r4.get()
                if (r4 != 0) goto L68
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                com.apple.android.music.utils.i r4 = com.apple.android.music.utils.C4153i.f51285a
                androidx.lifecycle.H r5 = r2.getResult()
                kotlin.Pair r0 = new kotlin.Pair
                com.apple.android.music.mediaapi.models.Album r1 = r2.getData()
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getSelectedItemSateLiveData$p(r2)
                java.lang.Object r2 = r2.getValue()
                java.util.Set r2 = (java.util.Set) r2
                if (r2 != 0) goto L5e
                bi.z r2 = p042bi.z.f36260a
            L5e:
                r0.<init>(r1, r2)
                r4.getClass()
                com.apple.android.music.utils.C4153i.B(r5, r0)
                goto L75
            L68:
                java.lang.String r4 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.access$getTAG$cp()
                java.lang.String r5 = "submitResponse()() Ignoring library album response. Catalog album already submitted.}"
                int r4 = android.util.Log.d(r4, r5)
                Nj.K.c(r4)
            L75:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L78:
                r4 = move-exception
                throw r4
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.Companion = r0
            return
    }

    public AlbumViewModel(com.apple.android.music.viewmodel.a r9, com.apple.android.music.viewmodel.a r10, com.apple.android.music.library2.LibraryViewModel r11, com.apple.android.music.viewmodel.c r12, com.apple.android.music.figarometrics.events.PageRenderEvent r13) {
            r8 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r12, r0)
            r8.<init>(r9, r10, r11, r12)
            r9 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r8.persistentId = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.selectedItemIds = r9
            java.lang.String r3 = "other-versions"
            java.lang.String r4 = "related-videos"
            java.lang.String r0 = "appears-on"
            java.lang.String r1 = "you-might-also-like"
            java.lang.String r2 = "more-by-artist"
            java.lang.String r5 = "video-extras"
            java.lang.String r6 = "audio-extras"
            java.lang.String[] r9 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            java.util.List r9 = p042bi.o.t(r9)
            r8.views = r9
            java.lang.String r9 = "other-versions"
            java.util.List r10 = Bd.c.l(r9)
            r8.viewsAddedToMusic = r10
            java.lang.String r4 = "other-versions"
            java.lang.String r5 = "related-videos"
            java.lang.String r0 = "appears-on"
            java.lang.String r1 = "you-might-also-like"
            java.lang.String r2 = "more-by-artist"
            java.lang.String r3 = "friends-who-listened"
            java.lang.String r6 = "video-extras"
            java.lang.String r7 = "audio-extras"
            java.lang.String[] r10 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.util.List r10 = p042bi.o.t(r10)
            r8.viewsAMF = r10
            java.lang.String r10 = "friends-who-listened"
            java.lang.String r11 = "related-videos"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10, r11}
            java.util.List r9 = p042bi.o.t(r9)
            r8.viewsDirectlyRelatedContent = r9
            java.lang.String r2 = "offers"
            java.lang.String r3 = "editorialArtwork"
            java.lang.String r0 = "extendedAssetUrls"
            java.lang.String r1 = "popularity"
            java.lang.String r4 = "editorialVideo"
            java.lang.String r5 = "pushNotificationChannelId"
            java.lang.String[] r9 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            java.util.List r9 = p042bi.o.t(r9)
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = ","
            r2 = 0
            r5 = 62
            java.lang.String r9 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "extend"
            r10.<init>(r11, r9)
            java.lang.String r9 = "record-labels"
            java.lang.String r11 = "works"
            java.lang.String[] r9 = new java.lang.String[]{r9, r11}
            java.util.List r9 = p042bi.o.t(r9)
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = ","
            r2 = 0
            r5 = 62
            java.lang.String r9 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "include"
            r11.<init>(r12, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r12 = "relate[works]"
            java.lang.String r0 = "tracks"
            r9.<init>(r12, r0)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r10, r11, r9}
            java.util.LinkedHashMap r9 = p042bi.H.t(r9)
            r8.extraMap = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.albumLiveData = r9
            r8.observableAlbum = r9
            r8.metricsPageRenderEvent = r13
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.errorLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.invalidateOptionsMenuLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.offlineBannerVisibleLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.saveRecyclerViewStatusLiveData = r9
            java.lang.String r9 = r8.getUrl()
            java.lang.String r10 = r8.getId()
            java.lang.String r9 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.d(r9, r10)
            r8.setId(r9)
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.<init>(r10)
            r8.reloadTrigger = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            java.util.Set r10 = r8.getSelectedItemIds()
            r9.<init>(r10)
            r8.selectedItemSateLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.result = r9
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchLibraryArtworksIfNeeded(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.fetchLibraryArtworksIfNeeded(r1, r2)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.figarometrics.events.PageRenderEvent access$getMetricsPageRenderEvent$p(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0) {
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getSelectedItemSateLiveData$p(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r0.selectedItemSateLiveData
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$isCatalogSubmitted(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCatalogSubmitted()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadDataFromRepo(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.loadDataFromRepo(r1)
            return r0
    }

    public static final /* synthetic */ void access$onPageDataSourceInitiated(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0) {
            r0.onPageDataSourceInitiated()
            return
    }

    public static final /* synthetic */ void access$submitResponse(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0) {
            r0.submitResponse()
            return
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            kotlin.Unit r0 = loadAlbumBySong$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final boolean isAutomaticPlayAlbum() {
            r2 = this;
            java.lang.String r0 = r2.getUrl()
            r1 = 0
            if (r0 == 0) goto L28
            int r0 = r0.length()
            if (r0 != 0) goto Le
            goto L28
        Le:
            java.lang.String r2 = r2.getUrl()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r0 = "autoplay"
            java.lang.String r2 = r2.getQueryParameter(r0)
            if (r2 == 0) goto L28
            java.lang.String r0 = "true"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L28
            r2 = 1
            return r2
        L28:
            return r1
    }

    private final void isDownloadingCollection(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            if (r5 == 0) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            if (r0 == 0) goto L49
            boolean r0 = r0.getInMyLibrary()
            r1 = 1
            if (r0 != r1) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            if (r0 == 0) goto L49
            boolean r0 = r0.isDownloaded()
            if (r0 != 0) goto L49
            java.lang.Long r4 = r4.getPersistentId()
            if (r4 != 0) goto L22
            goto L2c
        L22:
            long r0 = r4.longValue()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L49
        L2c:
            r4 = 0
            r0 = 0
            com.apple.android.music.model.CollectionItemView r4 = r5.toCollectionItemView(r0, r4)
            boolean r1 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto L39
            r0 = r4
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
        L39:
            boolean r4 = com.apple.android.music.download.controller.a.n(r0)
            if (r4 == 0) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r5.getLibraryAttributes()
            if (r4 == 0) goto L49
            r5 = 2
            r4.setActionButtonState(r5)
        L49:
            return
    }

    private static final kotlin.Unit loadAlbumBySong$lambda$2(com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3, com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
            if (r4 == 0) goto L48
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto L48
            int r0 = r4.length
            r1 = 0
            if (r0 != 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L48
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r0 = 0
            if (r4 == 0) goto L33
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L33
            java.lang.String r2 = "albums"
            java.lang.Object r4 = r4.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L33
            r4 = r4[r1]
            goto L34
        L33:
            r4 = r0
        L34:
            if (r4 == 0) goto L3b
            java.lang.String r1 = r4.getId()
            goto L3c
        L3b:
            r1 = r0
        L3c:
            r3.setId(r1)
            if (r4 == 0) goto L45
            java.lang.String r0 = r4.getUrl()
        L45:
            r3.setUrl(r0)
        L48:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final java.lang.Object loadDataFromRepo(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r12 = this;
            boolean r0 = r13 instanceof com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.c
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.c) r0
            int r1 = r0.f39381d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39381d = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$c r0 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$c
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f39379b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39381d
            java.lang.String r3 = "views"
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            p020ai.r.b(r13)
            goto L1b0
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r12 = r0.f39378a
            p020ai.r.b(r13)
            goto L64
        L3b:
            p020ai.r.b(r13)
            boolean r13 = r12.isAddMusicMode
            if (r13 == 0) goto L58
            java.util.Map<java.lang.String, java.lang.String> r13 = r12.extraMap
            java.util.List<java.lang.String> r2 = r12.viewsAddedToMusic
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            r10 = 0
            java.lang.String r7 = ","
            r8 = 0
            r11 = 62
            java.lang.String r2 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            r13.put(r3, r2)
            goto L97
        L58:
            r0.f39378a = r12
            r0.f39381d = r5
            java.lang.Object r13 = p202ja.T0.g(r0)
            if (r13 != r1) goto L64
            goto L1af
        L64:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L82
            java.util.Map<java.lang.String, java.lang.String> r13 = r12.extraMap
            java.util.List<java.lang.String> r2 = r12.viewsAMF
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            r10 = 0
            java.lang.String r7 = ","
            r8 = 0
            r11 = 62
            java.lang.String r2 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            r13.put(r3, r2)
            goto L97
        L82:
            java.util.Map<java.lang.String, java.lang.String> r13 = r12.extraMap
            java.util.List<java.lang.String> r2 = r12.views
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            r10 = 0
            java.lang.String r7 = ","
            r8 = 0
            r11 = 62
            java.lang.String r2 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            r13.put(r3, r2)
        L97:
            com.apple.android.music.mediaapi.models.Album r13 = new com.apple.android.music.mediaapi.models.Album
            r13.<init>()
            java.lang.String r2 = r12.getId()
            r13.setId(r2)
            java.lang.Long r2 = r12.getPersistentId()
            if (r2 == 0) goto Lb0
            long r2 = r2.longValue()
            r13.setPersistentId(r2)
        Lb0:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r2 = r2.getType()
            r13.setType(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r13 = r2.forEntity(r13)
            java.util.Map<java.lang.String, java.lang.String> r2 = r12.extraMap
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r13 = r13.withUrlQueryParams(r2)
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            N6.j r3 = new N6.j
            r6 = 500(0x1f4, float:7.0E-43)
            r3.<init>(r6)
            r2.f13177b = r3
            int r3 = r12.getLaunchMode()
            r6 = 0
            r7 = 8
            if (r3 != r5) goto L140
            boolean r3 = r12.isAddMusicMode
            if (r3 != 0) goto L140
            boolean r3 = r12.isShowOfflineContentOnly()
            if (r3 == 0) goto Led
            N6.g$a r3 = N6.g.a.Downloaded
            r2.f13178c = r3
        Led:
            F9.a r3 = r12.filterByEntity
            if (r3 == 0) goto L107
            M6.d r3 = F9.o.c(r3)
            if (r3 == 0) goto L107
            M6.c r8 = new M6.c
            java.util.List r3 = java.util.Collections.singletonList(r3)
            java.lang.String r9 = "singletonList(...)"
            kotlin.jvm.internal.l.f(r3, r9)
            r8.<init>(r3)
            r2.f13159q = r8
        L107:
            N6.f r3 = new N6.f
            r3.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r13.withMediaLibraryQueryParams(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r4)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r5)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r8}
            java.util.LinkedHashSet r3 = p042bi.L.q(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withSources(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r5)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r8}
            java.util.Set r3 = p042bi.n.q0(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withMergeStrategy(r3)
            r2.withQueryResults(r5)
            goto L17f
        L140:
            r2.f13181f = r6
            N6.f r3 = new N6.f
            r3.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r13.withMediaLibraryQueryParams(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r5)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r4)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r8}
            java.util.LinkedHashSet r3 = p042bi.L.q(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withSources(r3)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r5)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r4)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r7)
            java.lang.Integer[] r3 = new java.lang.Integer[]{r3, r8, r9}
            java.util.Set r3 = p042bi.n.q0(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withMergeStrategy(r3)
            r2.withQueryResults(r5)
        L17f:
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r12.metricsPageRenderEvent
            if (r2 == 0) goto L18a
            long r7 = java.lang.System.currentTimeMillis()
            r2.setPrimaryDataRequestStartTime(r7)
        L18a:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r2 = r2.getInstance()
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.isCatalogSubmitted()
            r3.set(r6)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r13 = r13.build()
            Qj.g r13 = r2.queryEntityWithFlow(r13)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$d r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$d
            r2.<init>(r12)
            r12 = 0
            r0.f39378a = r12
            r0.f39381d = r4
            java.lang.Object r12 = r13.collect(r2, r0)
            if (r12 != r1) goto L1b0
        L1af:
            return r1
        L1b0:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    private final void onPageDataSourceInitiated() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Album r0 = r2.getData()
            if (r0 == 0) goto Lb
            java.lang.Long r0 = r0.getPersistentId()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r2.setPersistentId(r0)
            java.lang.String r0 = r2.getCurrentPlaybackId()
            r2.playbackStoreId = r0
            com.apple.android.music.mediaapi.models.Album r0 = r2.getData()
            r2.isDownloadingCollection(r0)
            java.lang.String r0 = r2.playbackStoreId
            int r1 = r2.getCurrentPlaybackState()
            r2.updatePlaybackItemState(r0, r1)
            return
    }

    private final void submitResponse() {
            r5 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r5.pageResponse
            if (r0 == 0) goto L9
            boolean r0 = r0.isCommandCompleted()
            goto La
        L9:
            r0 = 0
        La:
            com.apple.android.music.mediaapi.models.Album r1 = r5.getData()
            java.util.Objects.toString(r1)
            com.apple.android.music.mediaapi.models.Album r1 = r5.getData()
            boolean r1 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r1 == 0) goto L3b
            if (r0 != 0) goto L3b
            Nj.r0 r0 = r5.populateLibraryArtwork
            r1 = 0
            if (r0 == 0) goto L23
            r0.a(r1)
        L23:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$f r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$f
            r3.<init>(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$g
            r2.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r1, r2, r4)
            r5.populateLibraryArtwork = r0
            return
        L3b:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.isCatalogSubmitted()
            r1 = 1
            r0.set(r1)
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.mediaapi.models.Album, java.util.Set<java.lang.String>>> r1 = r5.result
            kotlin.Pair r2 = new kotlin.Pair
            com.apple.android.music.mediaapi.models.Album r3 = r5.getData()
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r5 = r5.selectedItemSateLiveData
            java.lang.Object r5 = r5.getValue()
            java.util.Set r5 = (java.util.Set) r5
            if (r5 != 0) goto L59
            bi.z r5 = p042bi.z.f36260a
        L59:
            r2.<init>(r3, r5)
            r0.getClass()
            com.apple.android.music.utils.C4153i.B(r1, r2)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void addItemToEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.collection.mediaapi.viewmodel.C3348b getActionButtonState(com.apple.android.music.mediaapi.models.MediaEntity r10) {
            r9 = this;
            boolean r0 = r9.isShowOfflineContentOnly()
            r1 = 2132017703(0x7f140227, float:1.9673692E38)
            r2 = 0
            if (r0 == 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.b r9 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r10 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r9.<init>(r10, r1, r2, r2)
            return r9
        L12:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r3 = 1
            if (r0 == 0) goto L10d
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L23
            goto L10d
        L23:
            if (r10 != 0) goto L34
            com.apple.android.music.mediaapi.models.Album r10 = r9.getData()
            if (r10 == 0) goto L2c
            goto L34
        L2c:
            com.apple.android.music.collection.mediaapi.viewmodel.b r9 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r10 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r9.<init>(r10, r1, r2, r3)
            return r9
        L34:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r10.getLibraryAttributes()
            boolean r4 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L40
        L3f:
            r0 = 0
        L40:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            if (r4 == 0) goto L4f
            int r4 = r4.getActionButtonState()
            r5 = 2
            if (r4 != r5) goto L4f
            r4 = r3
            goto L50
        L4f:
            r4 = r2
        L50:
            if (r0 == 0) goto L55
            r0.isDownloaded()
        L55:
            if (r0 == 0) goto L5c
            int r5 = r0.getDownloadedItemCount()
            goto L5d
        L5c:
            r5 = r2
        L5d:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r10.getAttributes()
            if (r6 == 0) goto L6e
            java.lang.Integer r6 = r6.getTrackCount()
            if (r6 == 0) goto L6e
            int r6 = r6.intValue()
            goto L6f
        L6e:
            r6 = r2
        L6f:
            if (r0 == 0) goto L76
            int r0 = r0.getLibraryItemCount()
            goto L77
        L76:
            r0 = r2
        L77:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r10.getLibraryAttributes()
            if (r7 == 0) goto L80
            r7.getInMyLibrary()
        L80:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            if (r10 == 0) goto L8f
            int r10 = r10.getActionButtonState()
            r7 = 4
            if (r10 != r7) goto L8f
            r10 = r3
            goto L90
        L8f:
            r10 = r2
        L90:
            if (r0 <= 0) goto L9e
            if (r5 <= 0) goto L9e
            if (r0 != r5) goto L9e
            int r7 = r9.getLaunchMode()
            if (r7 != r3) goto L9e
            if (r0 < r6) goto La4
        L9e:
            boolean r7 = r9.isShowOfflineContentOnly()
            if (r7 == 0) goto La6
        La4:
            r7 = r3
            goto La7
        La6:
            r7 = r2
        La7:
            if (r5 <= 0) goto Laf
            if (r5 != r6) goto Laf
            if (r0 != r6) goto Laf
            r5 = r3
            goto Lb0
        Laf:
            r5 = r2
        Lb0:
            if (r0 <= 0) goto Lbe
            if (r6 <= 0) goto Lbe
            if (r0 >= r6) goto Lbe
            int r8 = r9.getLaunchMode()
            if (r8 != r3) goto Lbe
            r8 = r3
            goto Lbf
        Lbe:
            r8 = r2
        Lbf:
            if (r0 <= 0) goto Lc7
            if (r6 <= 0) goto Lc7
            if (r0 != r6) goto Lc7
            r0 = r3
            goto Lc8
        Lc7:
            r0 = r2
        Lc8:
            if (r5 != 0) goto Lff
            if (r7 == 0) goto Ld3
            int r9 = r9.getLaunchMode()
            if (r9 != r3) goto Ld3
            goto Lff
        Ld3:
            r9 = 2132017705(0x7f140229, float:1.9673696E38)
            if (r4 == 0) goto Le0
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING
            r10.<init>(r0, r9, r3, r3)
            goto L109
        Le0:
            if (r8 != 0) goto Lf7
            if (r0 == 0) goto Le5
            goto Lf7
        Le5:
            if (r10 == 0) goto Lef
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r9 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING
            r10.<init>(r9, r1, r2, r3)
            goto L109
        Lef:
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r9 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r10.<init>(r9, r1, r3, r3)
            goto L109
        Lf7:
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD
            r10.<init>(r0, r9, r3, r3)
            goto L109
        Lff:
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r9 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED
            r0 = 2132017706(0x7f14022a, float:1.9673698E38)
            r10.<init>(r9, r0, r3, r3)
        L109:
            r10.toString()
            return r10
        L10d:
            com.apple.android.music.collection.mediaapi.viewmodel.b r9 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r10 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r9.<init>(r10, r1, r3, r3)
            return r9
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getArtworkColorScheme() {
            r0 = this;
            m7.f r0 = r0._artworkColorScheme
            return r0
    }

    public java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getColorScheme() {
            r1 = this;
            m7.f r0 = r1._artworkColorScheme
            boolean r1 = r1.isAddMusicMode
            if (r1 != 0) goto L20
            m7.c$a r1 = p258m7.c.f65114g
            r1.getClass()
            ai.t r1 = p202ja.C5107c.f60728X
            java.lang.Object r1 = r1.getValue()
            Qj.x0 r1 = (Qj.x0) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L20
            return r0
        L20:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.Album getData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r0 = r0.data
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity getData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> getErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r0 = r0.errorLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getFilteredOutItemCount() {
            r0 = this;
            int r0 = r0.filteredOutItemCount
            return r0
    }

    public boolean getForceCacheReload() {
            r0 = this;
            boolean r0 = r0.forceCacheReload
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.String getHighlightedTrackId() {
            r0 = this;
            java.lang.String r0 = r0.highlightedTrackId
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f39375id
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r0.idsToIndex
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getInvalidateOptionsMenuLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.invalidateOptionsMenuLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemAtPos(int r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.Album r1 = r1.getData()
            if (r1 == 0) goto L1f
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L1f
            java.lang.String r0 = "tracks"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1f
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L1f
            r1 = r1[r2]
            return r1
        L1f:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemById(java.lang.String r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L49
            com.apple.android.music.mediaapi.models.Album r1 = r2.getData()
            if (r1 == 0) goto L49
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r2.idsToIndex
            if (r1 == 0) goto L49
            java.lang.Object r3 = r1.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            if (r3 == 0) goto L49
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L49
            com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
            if (r2 == 0) goto L49
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L49
            java.lang.String r1 = "tracks"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L49
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L49
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r3 = p042bi.v.a0(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r2 = r2[r3]
            return r2
        L49:
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.Set<java.lang.Integer> getItemIndexesById(java.lang.String r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L14
            com.apple.android.music.mediaapi.models.Album r1 = r2.getData()
            if (r1 == 0) goto L14
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r2 = r2.idsToIndex
            if (r2 == 0) goto L14
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            return r2
        L14:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getItemPreviewed() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getLaunchMode() {
            r0 = this;
            int r0 = r0.launchMode
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Album> getObservableAlbum() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Album> r0 = r0.observableAlbum
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getOfflineBannerVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.offlineBannerVisibleLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getPageResponse() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.pageResponse
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Long getPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.persistentId
            return r0
    }

    public final java.lang.String getPlaybackStoreId() {
            r0 = this;
            java.lang.String r0 = r0.playbackStoreId
            return r0
    }

    public final J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getPreviewPlaybackItem() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    public final androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.mediaapi.models.Album, java.util.Set<java.lang.String>>> getResult() {
            r0 = this;
            androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.mediaapi.models.Album, java.util.Set<java.lang.String>>> r0 = r0.result
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getSaveRecyclerViewStatusLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.saveRecyclerViewStatusLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.Set<java.lang.String> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.selectedItemIds
            return r0
    }

    public boolean getShouldSyncPlaylistToCloud() {
            r0 = this;
            boolean r0 = r0.shouldSyncPlaylistToCloud
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestedSongsImpressionData() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String getUpsellBannerTitle() {
            r0 = this;
            java.lang.String r0 = r0.upsellBannerTitle
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final boolean hasValidAlbumData() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Album r1 = r1.getData()
            if (r1 == 0) goto Lb
            java.lang.String r1 = r1.getId()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0 = 1
            if (r1 == 0) goto L18
            int r1 = r1.length()
            if (r1 != 0) goto L16
            goto L18
        L16:
            r1 = 0
            goto L19
        L18:
            r1 = r0
        L19:
            r1 = r1 ^ r0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void invalidateOptionsMenu() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.invalidateOptionsMenuLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
    }

    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    public boolean isAutomaticPlay() {
            r0 = this;
            boolean r0 = r0.isAutomaticPlay
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isContainerSelected() {
            r0 = this;
            boolean r0 = r0.isContainerSelected
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(long r5) {
            r4 = this;
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto L7
            goto L11
        L7:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
        L11:
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto L18
            goto L28
        L18:
            long r0 = r0.longValue()
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L28
            com.apple.android.music.mediaapi.models.Album r4 = r4.getData()
            if (r4 == 0) goto L28
            r4 = 1
            return r4
        L28:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = r4.getId()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            int r0 = r0.length()
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            if (r5 == 0) goto L1d
            int r3 = r5.length()
            if (r3 != 0) goto L1b
            goto L1d
        L1b:
            r3 = r2
            goto L1e
        L1d:
            r3 = r1
        L1e:
            if (r0 != 0) goto L33
            if (r3 != 0) goto L33
            java.lang.String r0 = r4.getId()
            boolean r5 = kotlin.jvm.internal.l.c(r0, r5)
            if (r5 == 0) goto L33
            com.apple.android.music.mediaapi.models.Album r4 = r4.getData()
            if (r4 == 0) goto L33
            return r1
        L33:
            return r2
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Boolean isDirectlyRelatedContent(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "viewKey"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.isAddMusicMode
            r1 = 0
            if (r0 == 0) goto Lb
            return r1
        Lb:
            java.util.List<java.lang.String> r0 = r2.viewsDirectlyRelatedContent
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L16
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L16:
            java.util.List<java.lang.String> r2 = r2.viewsAMF
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L21
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
        L21:
            return r1
    }

    public final boolean isExplicitAlbum() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
            r0 = 0
            if (r2 == 0) goto Lf
            boolean r2 = r2.isExplicit()
            r1 = 1
            if (r2 != r1) goto Lf
            return r1
        Lf:
            return r0
    }

    public boolean isPlayableOnLoad() {
            r0 = this;
            boolean r0 = r0.isPlayableOnLoad
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isUserCreatedPlaylist() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final androidx.lifecycle.H<kotlin.Unit> loadAlbumBySong() {
            r3 = this;
            com.apple.android.music.mediaapi.models.Song r0 = new com.apple.android.music.mediaapi.models.Song
            r0.<init>()
            java.lang.String r1 = r3.getHighlightedTrackId()
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r1.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r1.forEntity(r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r0.build()
            androidx.lifecycle.H r0 = r1.queryEntity(r0)
            W.n r1 = new W.n
            r2 = 6
            r1.<init>(r3, r2)
            androidx.lifecycle.MediatorLiveData r3 = androidx.lifecycle.Transformations.a(r0, r1)
            return r3
    }

    public final void loadAlbumData() {
            r5 = this;
            Nj.r0 r0 = r5.loadAlbumJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$b
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.loadAlbumJob = r0
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent() {
            r0 = this;
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            return r0
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Nj.r0 r0 = r2.loadAlbumJob
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            Nj.r0 r2 = r2.populateLibraryArtwork
            if (r2 == 0) goto L12
            r2.a(r1)
        L12:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void onCollectionAddedToMediaLibrary() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Album r0 = r1.getData()
            java.util.Objects.toString(r0)
            com.apple.android.music.mediaapi.models.Album r0 = r1.getData()
            r1.updateLibraryAttributesForItem(r0)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            boolean r5 = r6 instanceof com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.e
            if (r5 == 0) goto L13
            r5 = r6
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$e r5 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.e) r5
            int r0 = r5.f39386d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.f39386d = r0
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$e r5 = new com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel$e
            r5.<init>(r3, r6)
        L18:
            java.lang.Object r3 = r5.f39384b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.f39386d
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r5.f39383a
            p020ai.r.b(r3)
            goto L54
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            p020ai.r.b(r3)
            r3 = 0
            if (r4 == 0) goto L3d
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r4.toCollectionItemView(r3, r0)
            goto L3e
        L3d:
            r0 = r3
        L3e:
            boolean r2 = r0 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L45
            r3 = r0
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
        L45:
            zh.m r3 = F9.o.n(r3)
            r5.f39383a = r4
            r5.f39386d = r1
            java.lang.Object r3 = com.apple.android.music.utils.P0.a(r3, r5)
            if (r3 != r6) goto L54
            return r6
        L54:
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L67
            if (r4 == 0) goto L67
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L67
            long r5 = r3.longValue()
            r4.setPersistentId(r5)
        L67:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void postError(com.apple.android.music.collection.mediaapi.viewmodel.i r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r1 = r1.errorLiveData
            r1.postValue(r2)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshData() {
            r4 = this;
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.mediaapi.models.Album, java.util.Set<java.lang.String>>> r1 = r4.result
            kotlin.Pair r2 = new kotlin.Pair
            com.apple.android.music.mediaapi.models.Album r3 = r4.getData()
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r4 = r4.selectedItemSateLiveData
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            if (r4 != 0) goto L16
            bi.z r4 = p042bi.z.f36260a
        L16:
            r2.<init>(r3, r4)
            r0.getClass()
            com.apple.android.music.utils.C4153i.B(r1, r2)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r1.selectedItemSateLiveData
            java.util.Set r1 = r1.getSelectedItemIds()
            r0.postValue(r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void reloadData(boolean r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r1.saveRecyclerViewStatusLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.postValue(r0)
            r1.loadAlbumData()
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r1 = this;
            r0 = 0
            r1.reloadData(r0)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void removeItemFromEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, boolean r3) {
            r0 = this;
            java.lang.String r2 = "item"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.refreshData()
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public void setAutomaticPlay(boolean r1) {
            r0 = this;
            r0.isAutomaticPlay = r1
            return
    }

    public void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setContainerSelected(boolean r1) {
            r0 = this;
            r0.isContainerSelected = r1
            return
    }

    public void setData(com.apple.android.music.mediaapi.models.Album r1) {
            r0 = this;
            r0.data = r1
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.Album> r0 = r0.albumLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setFilteredOutItemCount(int r1) {
            r0 = this;
            r0.filteredOutItemCount = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setForceCacheReload(boolean r1) {
            r0 = this;
            r0.forceCacheReload = r1
            return
    }

    public void setHighlightedTrackId(java.lang.String r1) {
            r0 = this;
            r0.highlightedTrackId = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f39375id = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setInvalidateOptionsMenuLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.invalidateOptionsMenuLiveData = r2
            return
    }

    public final void setItemPreviewed(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setLaunchMode(int r1) {
            r0 = this;
            r0.launchMode = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setOfflineBannerVisible(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.offlineBannerVisibleLiveData
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r1)
            return
    }

    public final void setPageResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            r0.pageResponse = r1
            return
    }

    public void setPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public void setPlayableOnLoad(boolean r1) {
            r0 = this;
            r0.isPlayableOnLoad = r1
            return
    }

    public final void setPlaybackStoreId(java.lang.String r1) {
            r0 = this;
            r0.playbackStoreId = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShouldSyncPlaylistToCloud(boolean r1) {
            r0 = this;
            r0.shouldSyncPlaylistToCloud = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }

    public final void setUpsellBannerTitle(java.lang.String r1) {
            r0 = this;
            r0.upsellBannerTitle = r1
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateCollectionPageExtraSection() {
            r0 = this;
            return
    }

    public final void updateColorScheme(p258m7.f r2) {
            r1 = this;
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r2, r0)
            r1._artworkColorScheme = r2
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemAtPosition(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean updateItemInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.refreshData()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemInViewModelWhenRemovedFromLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemWithDownloadStateInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.refreshData()
            return
    }

    public final void updateLikeState(com.apple.android.medialibrary.library.MediaLibrary.f r3) {
            r2 = this;
            java.lang.String r0 = "likeState"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
            r0 = 0
            if (r2 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            goto L12
        L11:
            r2 = r0
        L12:
            boolean r1 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r1 == 0) goto L19
            r0 = r2
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
        L19:
            if (r0 == 0) goto L22
            int r2 = r3.e()
            r0.setLikedState(r2)
        L22:
            return
    }

    public final boolean updatePlaybackItemState(java.lang.String r4, int r5) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L7d
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r3.idsToIndex
            if (r1 == 0) goto L7d
            boolean r1 = r1.containsKey(r4)
            r2 = 1
            if (r1 != r2) goto L7d
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r3.idsToIndex
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r4 = r1.get(r4)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L75
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.Object r4 = p042bi.v.a0(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            com.apple.android.music.mediaapi.models.Album r3 = r3.getData()
            if (r3 == 0) goto L46
            java.util.Map r3 = r3.getRelationships()
            if (r3 == 0) goto L46
            java.lang.String r1 = "tracks"
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L46
            r3 = r3[r4]
            goto L47
        L46:
            r3 = 0
        L47:
            if (r3 == 0) goto L7d
            if (r5 == r2) goto L50
            if (r5 != 0) goto L4e
            goto L50
        L4e:
            r4 = r0
            goto L51
        L50:
            r4 = r2
        L51:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r3.getAttributes()
            if (r5 == 0) goto L64
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r5 = r5.isPlaying()
            boolean r5 = r1.equals(r5)
            goto L65
        L64:
            r5 = r0
        L65:
            if (r5 != 0) goto L7d
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L74
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.setPlaying(r4)
        L74:
            return r2
        L75:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "-1"
            r3.<init>(r4)
            throw r3
        L7d:
            return r0
    }

    public void updatePreviewPlayProgress(float r4) {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.itemPreviewed
            if (r0 == 0) goto L4d
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto Lb
            goto Lc
        Lb:
            r1 = r4
        Lc:
            if (r0 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L1f
            r2 = 100
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setPreviewProgress(r1)
        L1f:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.itemPreviewed
            if (r4 == 0) goto L34
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.setPreviewPlaying(r0)
        L34:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.itemPreviewed
            if (r4 == 0) goto L46
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L46
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r4.setPreviewProgress(r0)
        L46:
            boolean r4 = r3.isAddMusicMode
            if (r4 == 0) goto L4d
            r3.refreshData()
        L4d:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updatePreviewPlaybackItem(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    public final void withArguments(android.os.Bundle r7) {
            r6 = this;
            r0 = 0
            if (r7 == 0) goto La
            java.lang.String r1 = "adamId"
            java.lang.String r1 = r7.getString(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            r6.setId(r1)
            r1 = 0
            if (r7 == 0) goto L1d
            java.lang.String r3 = "medialibrary_pid"
            long r3 = r7.getLong(r3, r1)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L1e
        L1d:
            r3 = r0
        L1e:
            r6.setPersistentId(r3)
            if (r7 == 0) goto L2a
            java.lang.String r3 = "url"
            java.lang.String r3 = r7.getString(r3)
            goto L2b
        L2a:
            r3 = r0
        L2b:
            r6.setUrl(r3)
            if (r7 == 0) goto L37
            java.lang.String r3 = "cloudUId"
            java.lang.String r3 = r7.getString(r3)
            goto L38
        L37:
            r3 = r0
        L38:
            r6.setCloudId(r3)
            r3 = 0
            if (r7 == 0) goto L45
            java.lang.String r4 = "launchMode"
            int r4 = r7.getInt(r4)
            goto L46
        L45:
            r4 = r3
        L46:
            r6.setLaunchMode(r4)
            if (r7 == 0) goto L52
            java.lang.String r4 = "repo_cache_reload"
            boolean r4 = r7.getBoolean(r4)
            goto L53
        L52:
            r4 = r3
        L53:
            r6.setForceCacheReload(r4)
            if (r7 == 0) goto L5f
            java.lang.String r4 = "intent_key_library_downloaded_music"
            boolean r4 = r7.getBoolean(r4)
            goto L60
        L5f:
            r4 = r3
        L60:
            r6.setShowOfflineContentOnly(r4)
            java.lang.Long r4 = r6.getPersistentId()
            if (r4 != 0) goto L6a
            goto L81
        L6a:
            long r4 = r4.longValue()
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r1 = r6.getUrl()
            java.lang.String r2 = r6.getId()
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.d(r1, r2)
            r6.setId(r1)
        L81:
            if (r7 == 0) goto L89
            java.lang.String r1 = "playableOnLoad"
            boolean r3 = r7.getBoolean(r1)
        L89:
            r6.setPlayableOnLoad(r3)
            if (r7 == 0) goto L95
            java.lang.String r1 = "highlightItemId"
            java.lang.String r1 = r7.getString(r1)
            goto L96
        L95:
            r1 = r0
        L96:
            r6.setHighlightedTrackId(r1)
            if (r7 == 0) goto La4
            java.lang.String r0 = "intent_key_filter_by_entity"
            android.os.Parcelable r7 = r7.getParcelable(r0)
            r0 = r7
            F9.a r0 = (F9.a) r0
        La4:
            r6.filterByEntity = r0
            boolean r7 = r6.isShowOfflineContentOnly()
            if (r7 == 0) goto Lb4
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.offlineBannerVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.postValue(r0)
            goto Lbb
        Lb4:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.offlineBannerVisibleLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.postValue(r0)
        Lbb:
            boolean r7 = r6.isAutomaticPlayAlbum()
            r6.setAutomaticPlay(r7)
            r6.isAutomaticPlay()
            r6.getLaunchMode()
            r6.getHighlightedTrackId()
            return
    }
}
