package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ç\u00012\u00020\u0001:\u0002è\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\b¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\"¢\u0006\u0004\b&\u0010$J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\"¢\u0006\u0004\b(\u0010$J\u0010\u0010\u0018\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0018\u0010)J#\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b+\u0010,J3\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u00020-H\u0080@¢\u0006\u0004\b2\u0010)J\u0010\u00105\u001a\u00020-H\u0080@¢\u0006\u0004\b4\u0010)J,\u00109\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0080@¢\u0006\u0004\b7\u00108J\u0010\u0010<\u001a\u00020:H\u0080@¢\u0006\u0004\b;\u0010)J\u001a\u0010B\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020=H\u0080@¢\u0006\u0004\b@\u0010AJ\u0010\u0010D\u001a\u00020:H\u0080@¢\u0006\u0004\bC\u0010)J\u001b\u0010G\u001a\u00020\n2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001b0E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\n¢\u0006\u0004\bI\u0010\u0017J\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010E¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\n2\u0010\b\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\bM\u0010HJ\u0015\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ/\u0010P\u001a\u00020\n2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\b2\b\b\u0002\u0010U\u001a\u00020\b¢\u0006\u0004\bP\u0010VJ\u001b\u0010Y\u001a\u00020\n2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bY\u0010HJ\u0017\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010Z¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\n2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\n2\b\u0010c\u001a\u0004\u0018\u00010b¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020W¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u00020\n2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020W0\u001a¢\u0006\u0004\bj\u0010HJ\r\u0010k\u001a\u00020\n¢\u0006\u0004\bk\u0010\u0017J3\u0010o\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\b\b\u0002\u0010l\u001a\u00020\b2\u0012\b\u0002\u0010n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010m¢\u0006\u0004\bo\u0010pJ\u001d\u0010s\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020\b¢\u0006\u0004\bu\u0010\u001fJ\u0015\u0010w\u001a\u00020\n2\u0006\u0010v\u001a\u00020\b¢\u0006\u0004\bw\u0010\fJ\u000f\u0010x\u001a\u00020\nH\u0014¢\u0006\u0004\bx\u0010\u0017J\u001d\u0010}\u001a\u00020\n2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J<\u0010\u0085\u0001\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J7\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\b2\u0007\u0010\u0087\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J \u0010\u008b\u0001\u001a\u00020\n2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0EH\u0002¢\u0006\u0005\b\u008b\u0001\u0010HJ \u0010\u008d\u0001\u001a\u00020\n2\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020W0\u001aH\u0002¢\u0006\u0005\b\u008d\u0001\u0010HJ2\u0010\u0091\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J2\u0010\u0093\u0001\u001a\u00028\u0001\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R0\u0010\u009a\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0005\b\u009b\u0001\u0010\u001f\"\u0005\b\u009c\u0001\u0010\fR\u0017\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0096\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0096\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0096\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¦\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R.\u0010¬\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\b0\u0090\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R'\u0010°\u0001\u001a\u0012\u0012\r\u0012\u000b ¯\u0001*\u0004\u0018\u00010\u00130\u00130®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R$\u0010²\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010±\u0001R$\u0010µ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001R \u0010¶\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010±\u0001R\u001e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020\n0®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010±\u0001R1\u0010»\u0001\u001a\u00020\b2\u0007\u0010¸\u0001\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b»\u0001\u0010\u001f\"\u0005\b¼\u0001\u0010\fR3\u0010Ã\u0001\u001a\u00020q2\u0007\u0010¸\u0001\u001a\u00020q8F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R)\u0010Æ\u0001\u001a\u0014\u0012\u0004\u0012\u00020W0Ä\u0001j\t\u0012\u0004\u0012\u00020W`Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010É\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R(\u0010Ì\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ë\u00018\u0006¢\u0006\u000f\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0005\b5\u0010Î\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ê\u0001R \u0010v\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u000e\n\u0005\bv\u0010Í\u0001\u001a\u0005\bv\u0010Î\u0001R \u0010Ð\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ê\u0001R%\u0010Ñ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Í\u0001\u001a\u0006\bÒ\u0001\u0010Î\u0001R \u0010Ó\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ê\u0001R%\u0010Ô\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Í\u0001\u001a\u0006\bÕ\u0001\u0010Î\u0001R\u001e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\b0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010Ê\u0001R#\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\b0Ë\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010Í\u0001\u001a\u0006\bØ\u0001\u0010Î\u0001R\u001b\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130Ù\u00018F¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R!\u0010Þ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0E0Ù\u00018F¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u001a0Ù\u00018F¢\u0006\b\u001a\u0006\bß\u0001\u0010Û\u0001R\u001c\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030³\u00010Ù\u00018F¢\u0006\b\u001a\u0006\bá\u0001\u0010Û\u0001R\u001d\u0010ä\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0Ù\u00018F¢\u0006\b\u001a\u0006\bã\u0001\u0010Û\u0001R\u001b\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\n0Ù\u00018F¢\u0006\b\u001a\u0006\bå\u0001\u0010Û\u0001¨\u0006é\u0001"}, d2 = {"Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedState", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "isRefreshing", "", "updatePullToRefreshState", "(Z)V", "Lcom/apple/android/music/viewmodel/b;", "activityAttributesReaderWriter", "Lcom/apple/android/music/viewmodel/c;", "activityChangesNotifier", "init", "(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/library/model/LibraryState;", "getCurrentLibraryState", "()Lcom/apple/android/music/library/model/LibraryState;", "forceNextLibraryRecentsRequery", "()V", "isLibraryEmpty", "isTablet", "", "Lcom/apple/android/music/library/model/LibrarySections;", "getUserSelectedSectionHeaders", "(ZZ)Ljava/util/List;", "hasDownloadedContent", "()Z", "isAddMusicToPlaylistMode", "isDownloadedMusicMode", "LQj/g;", "getMediaLibraryCreationFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getMediaLibraryInitializedFlow", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "getMediaLibraryUpdateFlow", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "librarySections", "initializeEmptyLibraryPage", "(Ljava/util/List;Z)V", "Lcom/apple/android/medialibrary/results/l;", "svPinQueryResults", "svQueryResults", "loadEntirePageContents", "(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V", "getLibraryRecents$app_fuseRelease", "getLibraryRecents", "getLibraryPins$app_fuseRelease", "getLibraryPins", "currentSectionHeaders", "getSectionHeaderList$app_fuseRelease", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSectionHeaderList", "Lcom/apple/android/medialibrary/results/SVMediaError;", "reinitializeMediaLibraryInstance$app_fuseRelease", "reinitializeMediaLibraryInstance", "Lcom/apple/android/music/mediaapi/models/Album;", "item", "Lcom/apple/android/music/model/CollectionItemView;", "queryRepresentativeAlbumContent$app_fuseRelease", "(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRepresentativeAlbumContent", "recreateMediaLibraryInstance$app_fuseRelease", "recreateMediaLibraryInstance", "", "displayHeaders", "notifyHeadersChanged", "(Ljava/util/List;)V", "refreshHeaders", "getCurrentSectionHeaders", "()Ljava/util/List;", "list", "commitChangesToLibrarySections", "Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;", "interpreterState", "notifyModeChanged", "(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V", "isEditCategoryMode", "isAddMusicMode", "isDownloadMode", "isLibraryPinEditMode", "(ZZZZ)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pins", "notifyPinItemsChanged", "Lcom/apple/android/music/library2/a;", "bannerProgress", "notifyProgressBannerChanged", "(Lcom/apple/android/music/library2/a;)V", "Lcom/apple/android/music/library3/G;", "libraryLoaderData", "notifyLibraryLoaderDataChanged", "(Lcom/apple/android/music/library3/G;)V", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "notifyLibraryLoadingErrorChanged", "(Lcom/apple/android/music/library3/H;)V", "mediaEntity", "removePinItemFromCache", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newLibItemPositions", "cacheNewItemPositions", "updatePinItemNewPositions", "inEditMode", "Lkotlin/Function0;", "onSuccess", "unpinItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V", "", "newPinAction", "updatePinItemAction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "isCommitingEditPinChanges", "isSubscriberEnabled", "setSubscriberEnabled", "onCleared", "Landroid/content/Context;", "context", "", "parentPid", "createNewPlaylist", "(Landroid/content/Context;J)V", "section", "showDownloadedSection", "(Lcom/apple/android/music/library/model/LibrarySections;)Z", "Lzh/m;", "createInstance", "()Lzh/m;", "updatePage", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V", "isLibraryPinsEmpty", "generateHeadersToDisplay", "(Ljava/util/List;ZZ)Ljava/util/List;", "sectionsList", "commitPersistedSections", "recents", "notifyRecentItemsChanged", "F", "S", "Landroid/util/Pair;", "component1", "(Landroid/util/Pair;)Ljava/lang/Object;", "component2", "Landroidx/lifecycle/SavedStateHandle;", "forceRequeryRecentDownloads", "Z", "previousLibraryStateObserved", "Lcom/apple/android/music/library/model/LibraryState;", "value", "ignoreAllLibraryImportUpdates", "getIgnoreAllLibraryImportUpdates", "setIgnoreAllLibraryImportUpdates", "isDownloadsEmpty", "userStatusUpdatedDirtyFlag", "activityLevelAttributesReaderWriterInterface", "Lcom/apple/android/music/viewmodel/b;", "notifyActivityOfChanges", "Lcom/apple/android/music/viewmodel/c;", "svQueryResultVersionNumber", "I", "recentsQueryResult", "Lcom/apple/android/medialibrary/results/l;", "pinsQueryResult", "recentsQueryResultToRelease", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCommitingEditChanges", "Ljava/util/concurrent/atomic/AtomicBoolean;", "userSelectedSections", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "libraryStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "headersLiveData", "Lcom/apple/android/music/library2/I;", "titlesLiveData", "recentItemsLiveData", "bannerProgressLiveData", "showLibraryBottomSheetEditMenuLiveData", "<set-?>", "isServiceDownloading$delegate", "Lz0/t0;", "isServiceDownloading", "setServiceDownloading", "remainingDownloadsCount$delegate", "Lz0/r0;", "getRemainingDownloadsCount", "()I", "setRemainingDownloadsCount", "(I)V", "remainingDownloadsCount", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "originalPinnedItemList", "Ljava/util/ArrayList;", "LQj/j0;", "_libraryPins", "LQj/j0;", "LQj/x0;", "libraryPins", "LQj/x0;", "()LQj/x0;", "_isSubscriberEnabled", "_libraryLoaderState", "libraryLoaderState", "getLibraryLoaderState", "_libraryLoadingErrorState", "libraryLoadingErrorState", "getLibraryLoadingErrorState", "_libraryRefreshingSate", "libraryRefreshingState", "getLibraryRefreshingState", "Landroidx/lifecycle/H;", "getLibraryStateLiveResult", "()Landroidx/lifecycle/H;", "libraryStateLiveResult", "getHeadersLiveResult", "headersLiveResult", "getRecentItemsLiveResult", "recentItemsLiveResult", "getTitlesLiveResult", "titlesLiveResult", "getBannerProgressLiveResult", "bannerProgressLiveResult", "getShowLibraryBottomSheetEditMenuLiveResult", "showLibraryBottomSheetEditMenuLiveResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.library2.LibraryViewModel.a Companion = null;
    private static final java.lang.String LOG_DOUBLE_LINE_SEPARATOR = "======================================";
    public static final int RECENTLY_ADDED_LIST_SIZE = 66;
    private static final java.lang.String SAVED_LIBRARY_STATE = "LibraryViewModel.SAVED_LIBRARY_STATE";
    private static final java.lang.String TAG = "LibraryViewModel";
    private final Qj.j0<java.lang.Boolean> _isSubscriberEnabled;
    private final Qj.j0<com.apple.android.music.library3.G> _libraryLoaderState;
    private final Qj.j0<com.apple.android.music.library3.H> _libraryLoadingErrorState;
    private final Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> _libraryPins;
    private final Qj.j0<java.lang.Boolean> _libraryRefreshingSate;
    private com.apple.android.music.viewmodel.b activityLevelAttributesReaderWriterInterface;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.C3643a> bannerProgressLiveData;
    private boolean forceRequeryRecentDownloads;
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> headersLiveData;
    private boolean ignoreAllLibraryImportUpdates;
    private final java.util.concurrent.atomic.AtomicBoolean isCommitingEditChanges;
    private boolean isDownloadsEmpty;
    private boolean isLibraryEmpty;
    private final p506z0.InterfaceC7000t0 isServiceDownloading$delegate;
    private final Qj.x0<java.lang.Boolean> isSubscriberEnabled;
    private final Qj.x0<com.apple.android.music.library3.G> libraryLoaderState;
    private final Qj.x0<com.apple.android.music.library3.H> libraryLoadingErrorState;
    private final Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> libraryPins;
    private final Qj.x0<java.lang.Boolean> libraryRefreshingState;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> libraryStateLiveData;
    private com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    private final java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> originalPinnedItemList;
    private com.apple.android.medialibrary.results.l pinsQueryResult;
    private com.apple.android.music.library.model.LibraryState previousLibraryStateObserved;
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> recentItemsLiveData;
    private com.apple.android.medialibrary.results.l recentsQueryResult;
    private com.apple.android.medialibrary.results.l recentsQueryResultToRelease;
    private final p506z0.InterfaceC6996r0 remainingDownloadsCount$delegate;
    private final androidx.lifecycle.SavedStateHandle savedState;
    private final androidx.lifecycle.MutableLiveData<kotlin.Unit> showLibraryBottomSheetEditMenuLiveData;
    private int svQueryResultVersionNumber;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.I> titlesLiveData;
    private java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> userSelectedSections;
    private boolean userStatusUpdatedDirtyFlag;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final java.lang.Object a(java.util.List r12, p150gi.c r13) {
                r11 = this;
                boolean r0 = r13 instanceof com.apple.android.music.library2.W
                if (r0 == 0) goto L13
                r0 = r13
                com.apple.android.music.library2.W r0 = (com.apple.android.music.library2.W) r0
                int r1 = r0.f44233f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f44233f = r1
                goto L18
            L13:
                com.apple.android.music.library2.W r0 = new com.apple.android.music.library2.W
                r0.<init>(r11, r13)
            L18:
                java.lang.Object r11 = r0.f44231d
                fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f44233f
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L37
                if (r1 != r2) goto L2f
                int r12 = r0.f44228a
                com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = r0.f44230c
                java.util.Iterator r4 = r0.f44229b
                p020ai.r.b(r11)
                goto Lc6
            L2f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L37:
                p020ai.r.b(r11)
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.library.MediaLibrary r11 = com.apple.android.medialibrary.library.a.d0()
                if (r11 == 0) goto Lde
                com.apple.android.medialibrary.library.a r11 = (com.apple.android.medialibrary.library.a) r11
                boolean r11 = r11.r()
                if (r11 != r2) goto Lde
                java.lang.Iterable r12 = (java.lang.Iterable) r12
                java.util.Iterator r11 = r12.iterator()
                r4 = r11
                r11 = r3
            L53:
                boolean r12 = r4.hasNext()
                if (r12 == 0) goto Ldb
                java.lang.Object r12 = r4.next()
                int r1 = r11 + 1
                r5 = 0
                if (r11 < 0) goto Ld7
                com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r12.getLibraryAttributes()
                boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
                if (r6 == 0) goto L6f
                com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r11
                goto L70
            L6f:
                r11 = r5
            L70:
                if (r11 == 0) goto Ld4
                boolean r11 = r11.isSmart()
                if (r11 != r2) goto Ld4
                com.apple.android.medialibrary.library.MediaLibrary$e r11 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r6 = M6.d.b.ID_TYPE_PID
                java.lang.Long r7 = r12.getPersistentId()
                if (r7 == 0) goto L87
                long r7 = r7.longValue()
                goto L89
            L87:
                r7 = 0
            L89:
                M6.d r9 = new M6.d
                r9.<init>(r11, r6, r7)
                N6.f$a r11 = new N6.f$a
                r11.<init>()
                r11.f13181f = r3
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r12.getLibraryAttributes()
                boolean r6 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
                if (r6 == 0) goto La0
                com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r12
                goto La1
            La0:
                r12 = r5
            La1:
                if (r12 == 0) goto Ld4
                com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
                if (r5 == 0) goto Ld0
                N6.f r6 = new N6.f
                r6.<init>(r11)
                com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
                zh.m r11 = r5.e(r9, r6)
                r0.f44229b = r4
                r0.f44230c = r12
                r0.f44228a = r1
                r0.f44233f = r2
                java.lang.Object r11 = com.apple.android.music.utils.P0.a(r11, r0)
                if (r11 != r13) goto Lc3
                return r13
            Lc3:
                r10 = r1
                r1 = r12
                r12 = r10
            Lc6:
                com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
                int r11 = r11.getItemCount()
                r10 = r1
                r1 = r12
                r12 = r10
                goto Ld1
            Ld0:
                r11 = r3
            Ld1:
                r12.setItemCount(r11)
            Ld4:
                r11 = r1
                goto L53
            Ld7:
                p042bi.o.z()
                throw r5
            Ldb:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            Lde:
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f44170a = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.library2.LibraryViewModel.b.f44170a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {598}, m = "getLibraryPins$app_fuseRelease")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44173c;

        public c(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.c> r2) {
                r0 = this;
                r0.f44172b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f44171a = r2
                int r2 = r1.f44173c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f44173c = r2
                com.apple.android.music.library2.LibraryViewModel r2 = r1.f44172b
                java.lang.Object r1 = r2.getLibraryPins$app_fuseRelease(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {591}, m = "getLibraryRecents$app_fuseRelease")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44176c;

        public d(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.d> r2) {
                r0 = this;
                r0.f44175b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f44174a = r2
                int r2 = r1.f44176c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f44176c = r2
                com.apple.android.music.library2.LibraryViewModel r2 = r1.f44175b
                java.lang.Object r1 = r2.getLibraryRecents$app_fuseRelease(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryCreationFlow$1", f = "LibraryViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44177a;

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library2.LibraryViewModel$e r1 = new com.apple.android.music.library2.LibraryViewModel$e
                r0 = 2
                r1.<init>(r0, r3)
                r1.f44177a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$e r0 = (com.apple.android.music.library2.LibraryViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f44177a
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                boolean r1 = r1.booleanValue()
                r1 = r1 ^ 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$getMediaLibraryInitializedFlow$1", f = "LibraryViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44178a;

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library2.LibraryViewModel$f r1 = new com.apple.android.music.library2.LibraryViewModel$f
                r0 = 2
                r1.<init>(r0, r3)
                r1.f44178a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$f r0 = (com.apple.android.music.library2.LibraryViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f44178a
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                if (r1 == r2) goto Lf
                r1 = 1
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {608}, m = "getSectionHeaderList$app_fuseRelease")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44181c;

        public g(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.g> r2) {
                r0 = this;
                r0.f44180b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f44179a = r3
                int r3 = r2.f44181c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f44181c = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.library2.LibraryViewModel r1 = r2.f44180b
                java.lang.Object r2 = r1.getSectionHeaderList$app_fuseRelease(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {462, 464}, m = "isLibraryEmpty")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.library2.LibraryViewModel f44182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.library2.LibraryViewModel f44183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f44186e;

        public h(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.h> r2) {
                r0 = this;
                r0.f44185d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f44184c = r2
                int r2 = r1.f44186e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f44186e = r2
                com.apple.android.music.library2.LibraryViewModel r2 = r1.f44185d
                java.lang.Object r1 = r2.isLibraryEmpty(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$notifyPinItemsChanged$2", f = "LibraryViewModel.kt", l = {930}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f44188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44189c;

        public j(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, com.apple.android.music.library2.LibraryViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.j> r3) {
                r0 = this;
                r0.f44188b = r1
                r0.f44189c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library2.LibraryViewModel$j r2 = new com.apple.android.music.library2.LibraryViewModel$j
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.f44188b
                com.apple.android.music.library2.LibraryViewModel r1 = r1.f44189c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$j r0 = (com.apple.android.music.library2.LibraryViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f44187a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r4.f44188b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: A6.b -> L25
                goto L28
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.android.music.library2.LibraryViewModel$a r5 = com.apple.android.music.library2.LibraryViewModel.Companion     // Catch: A6.b -> L25
                r4.f44187a = r3     // Catch: A6.b -> L25
                java.lang.Object r5 = r5.a(r2, r4)     // Catch: A6.b -> L25
                if (r5 != r0) goto L28
                return r0
            L25:
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
            L28:
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                r5 = r2
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
                r0 = 0
            L39:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L5c
                java.lang.Object r1 = r5.next()
                int r3 = r0 + 1
                if (r0 < 0) goto L57
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                r1.getTitle()
                r1.getPersistentId()
                r1.getId()
                r0 = r3
                goto L39
            L57:
                p042bi.o.z()
                r4 = 0
                throw r4
            L5c:
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                com.apple.android.music.library2.LibraryViewModel r4 = r4.f44189c
                Qj.j0 r4 = com.apple.android.music.library2.LibraryViewModel.access$get_libraryPins$p(r4)
                r4.setValue(r2)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {635}, m = "queryRepresentativeAlbumContent$app_fuseRelease")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44192c;

        public k(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.k> r2) {
                r0 = this;
                r0.f44191b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f44190a = r2
                int r2 = r1.f44192c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f44192c = r2
                com.apple.android.music.library2.LibraryViewModel r2 = r1.f44191b
                r0 = 0
                java.lang.Object r1 = r2.queryRepresentativeAlbumContent$app_fuseRelease(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44193a;

        public l(com.apple.android.music.library2.LibraryViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f44193a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
                java.lang.String r0 = "svMediaError"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
                p202ja.J.h()
                java.util.Objects.toString(r2)
                com.apple.android.music.library2.LibraryViewModel r1 = r1.f44193a
                zh.m r1 = com.apple.android.music.library2.LibraryViewModel.access$createInstance(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel", f = "LibraryViewModel.kt", l = {618}, m = "reinitializeMediaLibraryInstance$app_fuseRelease")
    public static final class m extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f44194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f44196c;

        public m(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.m> r2) {
                r0 = this;
                r0.f44195b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f44194a = r2
                int r2 = r1.f44196c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f44196c = r2
                com.apple.android.music.library2.LibraryViewModel r2 = r1.f44195b
                java.lang.Object r1 = r2.reinitializeMediaLibraryInstance$app_fuseRelease(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$unpinItem$2", f = "LibraryViewModel.kt", l = {1081}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.model.CollectionItemView f44197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f44198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f44200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f44201e;

        public o(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.o> r4) {
                r0 = this;
                r0.f44199c = r1
                r0.f44200d = r2
                r0.f44201e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.library2.LibraryViewModel$o r3 = new com.apple.android.music.library2.LibraryViewModel$o
                boolean r0 = r2.f44200d
                oi.a<kotlin.Unit> r1 = r2.f44201e
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f44199c
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$o r0 = (com.apple.android.music.library2.LibraryViewModel.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f44198b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.apple.android.music.model.CollectionItemView r0 = r5.f44197a
                p020ai.r.b(r6)
                goto L62
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r5.f44199c
                r1 = 0
                r3 = 0
                com.apple.android.music.model.CollectionItemView r6 = r6.toCollectionItemView(r1, r3)
                M6.d r1 = M6.d.a(r6)
                if (r1 == 0) goto L3f
                r1.f(r3)
                r3 = 3
                r1.g(r3)
                boolean r3 = r5.f44200d
                if (r3 == 0) goto L3f
                com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r1.f12307a
                com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r3 = r3.get()
                r3.setPinEditMode(r2)
            L3f:
                if (r6 == 0) goto Lb7
                com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
                if (r3 == 0) goto Lb4
                java.util.List r1 = Bd.c.l(r1)
                java.util.List r4 = Bd.c.l(r6)
                com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
                zh.m r1 = r3.s(r1, r4)
                r5.f44197a = r6
                r5.f44198b = r2
                java.lang.Object r1 = com.apple.android.music.utils.P0.a(r1, r5)
                if (r1 != r0) goto L60
                return r0
            L60:
                r0 = r6
                r6 = r1
            L62:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r6, r1)
                com.apple.android.medialibrary.results.c r6 = (com.apple.android.medialibrary.results.c) r6
                com.apple.android.medialibrary.results.SVMediaError r6 = r6.f37816a
                com.apple.android.medialibrary.results.SVMediaError$a r6 = r6.code()
                com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r6 != r1) goto L8a
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                r0.getTitle()
                r0.getId()
                java.lang.System.currentTimeMillis()
                oi.a<kotlin.Unit> r5 = r5.f44201e
                if (r5 == 0) goto Lb7
                java.lang.Object r5 = r5.invoke()
                kotlin.Unit r5 = (kotlin.Unit) r5
                goto Lb7
            L8a:
                java.lang.String r5 = com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                java.lang.String r6 = r0.getTitle()
                java.lang.String r0 = r0.getId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unpinned item failed!! Title: "
                r1.<init>(r2)
                r1.append(r6)
                java.lang.String r6 = " Id: "
                r1.append(r6)
                r1.append(r0)
                java.lang.String r6 = r1.toString()
                int r5 = android.util.Log.e(r5, r6)
                Nj.K.c(r5)
                goto Lb7
            Lb4:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            Lb7:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemAction$2", f = "LibraryViewModel.kt", l = {1125}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.model.CollectionItemView f44202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f44203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f44205d;

        public q(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.q> r3) {
                r0 = this;
                r0.f44204c = r1
                r0.f44205d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library2.LibraryViewModel$q r2 = new com.apple.android.music.library2.LibraryViewModel$q
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f44204c
                int r1 = r1.f44205d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$q r0 = (com.apple.android.music.library2.LibraryViewModel.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f44203b
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r8.f44204c
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1a
                if (r1 != r4) goto L12
                com.apple.android.music.model.CollectionItemView r8 = r8.f44202a
                p020ai.r.b(r9)
                goto L55
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                p020ai.r.b(r9)
                r9 = 0
                com.apple.android.music.model.CollectionItemView r9 = r2.toCollectionItemView(r9, r3)
                M6.d r1 = M6.d.a(r9)
                if (r1 == 0) goto L31
                int r5 = r8.f44205d
                r1.f(r5)
                r5 = 4
                r1.g(r5)
            L31:
                if (r9 == 0) goto Lb6
                com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
                if (r5 == 0) goto Lb3
                java.util.List r1 = Bd.c.l(r1)
                java.util.List r6 = Bd.c.l(r9)
                com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
                zh.m r1 = r5.s(r1, r6)
                r8.f44202a = r9
                r8.f44203b = r4
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r1, r8)
                if (r8 != r0) goto L52
                return r0
            L52:
                r7 = r9
                r9 = r8
                r8 = r7
            L55:
                java.lang.String r0 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r9, r0)
                com.apple.android.medialibrary.results.c r9 = (com.apple.android.medialibrary.results.c) r9
                com.apple.android.medialibrary.results.SVMediaError r9 = r9.f37816a
                com.apple.android.medialibrary.results.SVMediaError$a r9 = r9.code()
                com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r9 != r0) goto L89
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                r8.getTitle()
                r8.getId()
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r2.getLibraryAttributes()
                if (r8 == 0) goto L7e
                int r8 = r8.getPinAction()
                java.lang.Integer r9 = new java.lang.Integer
                r9.<init>(r8)
            L7e:
                P9.e r8 = new P9.e
                com.apple.android.music.viewmodel.g r9 = com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY
                r8.<init>(r9, r3)
                P9.f.a(r8)
                goto Lb6
            L89:
                java.lang.String r9 = com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                java.lang.String r0 = r8.getTitle()
                java.lang.String r8 = r8.getId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Updated pin status item failed!! Title: "
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = " Id: "
                r1.append(r0)
                r1.append(r8)
                java.lang.String r8 = r1.toString()
                int r8 = android.util.Log.e(r9, r8)
                Nj.K.c(r8)
                goto Lb6
            Lb3:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            Lb6:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemNewPositions$2", f = "LibraryViewModel.kt", l = {1025}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44207b;

        public s(com.apple.android.music.library2.LibraryViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.LibraryViewModel.s> r2) {
                r0 = this;
                r0.f44207b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryViewModel$s r1 = new com.apple.android.music.library2.LibraryViewModel$s
                com.apple.android.music.library2.LibraryViewModel r0 = r0.f44207b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryViewModel$s r0 = (com.apple.android.music.library2.LibraryViewModel.s) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f44206a
                com.apple.android.music.library2.LibraryViewModel r2 = r7.f44207b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L10
                goto L79
            L10:
                r7 = move-exception
                goto L9b
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                java.util.concurrent.atomic.AtomicBoolean r8 = com.apple.android.music.library2.LibraryViewModel.access$isCommitingEditChanges$p(r2)
                r8.set(r3)
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                Qj.j0 r8 = com.apple.android.music.library2.LibraryViewModel.access$get_libraryPins$p(r2)     // Catch: java.lang.Throwable -> L10
                java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L10
                java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L10
                java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L10
                r1 = r4
            L3d:
                boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L10
                if (r5 == 0) goto L60
                java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L10
                int r6 = r1 + 1
                if (r1 < 0) goto L5b
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                r5.getTitle()     // Catch: java.lang.Throwable -> L10
                r5.getPersistentId()     // Catch: java.lang.Throwable -> L10
                r5.getId()     // Catch: java.lang.Throwable -> L10
                r1 = r6
                goto L3d
            L5b:
                p042bi.o.z()     // Catch: java.lang.Throwable -> L10
                r7 = 0
                throw r7     // Catch: java.lang.Throwable -> L10
            L60:
                F9.q r8 = F9.q.f4134a     // Catch: java.lang.Throwable -> L10
                java.util.ArrayList r1 = com.apple.android.music.library2.LibraryViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L10
                Qj.x0 r5 = r2.getLibraryPins()     // Catch: java.lang.Throwable -> L10
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L10
                java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L10
                r7.f44206a = r3     // Catch: java.lang.Throwable -> L10
                java.lang.Object r7 = r8.b(r1, r5, r7)     // Catch: java.lang.Throwable -> L10
                if (r7 != r0) goto L79
                return r0
            L79:
                com.apple.android.music.library2.LibraryViewModel.access$getTAG$cp()     // Catch: java.lang.Throwable -> L10
                java.util.ArrayList r7 = com.apple.android.music.library2.LibraryViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L10
                r7.size()     // Catch: java.lang.Throwable -> L10
                java.util.ArrayList r7 = com.apple.android.music.library2.LibraryViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L10
                java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L10
                java.util.ArrayList r7 = com.apple.android.music.library2.LibraryViewModel.access$getOriginalPinnedItemList$p(r2)     // Catch: java.lang.Throwable -> L10
                r7.clear()     // Catch: java.lang.Throwable -> L10
                java.util.concurrent.atomic.AtomicBoolean r7 = com.apple.android.music.library2.LibraryViewModel.access$isCommitingEditChanges$p(r2)
                r7.set(r4)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L9b:
                java.util.concurrent.atomic.AtomicBoolean r8 = com.apple.android.music.library2.LibraryViewModel.access$isCommitingEditChanges$p(r2)
                r8.set(r4)
                throw r7
        }
    }

    static {
            com.apple.android.music.library2.LibraryViewModel$a r0 = new com.apple.android.music.library2.LibraryViewModel$a
            r0.<init>()
            com.apple.android.music.library2.LibraryViewModel.Companion = r0
            return
    }

    public LibraryViewModel(android.app.Application r4, androidx.lifecycle.SavedStateHandle r5) {
            r3 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "savedState"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>(r4)
            r3.savedState = r5
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.NORMAL
            r3.previousLibraryStateObserved = r4
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r3.isCommitingEditChanges = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            java.lang.String r2 = com.apple.android.music.library2.LibraryViewModel.SAVED_LIBRARY_STATE
            java.lang.Object r5 = r5.a(r2)
            com.apple.android.music.library.model.LibraryState r5 = (com.apple.android.music.library.model.LibraryState) r5
            if (r5 != 0) goto L28
            goto L29
        L28:
            r4 = r5
        L29:
            r0.<init>(r4)
            r3.libraryStateLiveData = r0
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r3.headersLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r3.titlesLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r3.recentItemsLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r3.bannerProgressLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r3.showLibraryBottomSheetEditMenuLiveData = r4
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r4)
            r3.isServiceDownloading$delegate = r5
            z0.A0 r5 = new z0.A0
            r5.<init>(r1)
            r3.remainingDownloadsCount$delegate = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r3.originalPinnedItemList = r5
            bi.x r5 = p042bi.x.f36258a
            Qj.y0 r5 = Qj.z0.a(r5)
            r3._libraryPins = r5
            Qj.l0 r5 = com.apple.android.music.library3.Q0.f(r5)
            r3.libraryPins = r5
            Qj.y0 r5 = Qj.z0.a(r4)
            r3._isSubscriberEnabled = r5
            Qj.l0 r5 = com.apple.android.music.library3.Q0.f(r5)
            r3.isSubscriberEnabled = r5
            r5 = 0
            Qj.y0 r0 = Qj.z0.a(r5)
            r3._libraryLoaderState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r3.libraryLoaderState = r0
            Qj.y0 r5 = Qj.z0.a(r5)
            r3._libraryLoadingErrorState = r5
            Qj.l0 r5 = com.apple.android.music.library3.Q0.f(r5)
            r3.libraryLoadingErrorState = r5
            Qj.y0 r4 = Qj.z0.a(r4)
            r3._libraryRefreshingSate = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r3.libraryRefreshingState = r4
            return
    }

    public static final /* synthetic */ p522zh.m access$createInstance(com.apple.android.music.library2.LibraryViewModel r0) {
            zh.m r0 = r0.createInstance()
            return r0
    }

    public static final /* synthetic */ java.util.ArrayList access$getOriginalPinnedItemList$p(com.apple.android.music.library2.LibraryViewModel r0) {
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.originalPinnedItemList
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.library2.LibraryViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_libraryPins$p(com.apple.android.music.library2.LibraryViewModel r0) {
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0._libraryPins
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$isCommitingEditChanges$p(com.apple.android.music.library2.LibraryViewModel r0) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCommitingEditChanges
            return r0
    }

    public static /* synthetic */ void commitChangesToLibrarySections$default(com.apple.android.music.library2.LibraryViewModel r0, java.util.List r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.commitChangesToLibrarySections(r1)
            return
    }

    private final void commitPersistedSections(java.util.List<com.apple.android.music.library.model.LibrarySections> r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.next()
            r1 = r0
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            boolean r1 = r1.isEnabled()
            if (r1 == 0) goto Lb
            r2.add(r0)
            goto Lb
        L22:
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.NORMAL
            p202ja.Y.r(r2, r3)
            return
    }

    private final <F, S> F component1(android.util.Pair<F, S> r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r0 = r1.first
            return r0
    }

    private final <F, S> S component2(android.util.Pair<F, S> r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r0 = r1.second
            return r0
    }

    private final p522zh.m<com.apple.android.medialibrary.results.SVMediaError> createInstance() {
            r11 = this;
            boolean r2 = p202ja.J.h()
            boolean r4 = p202ja.Y.o()
            boolean r11 = p202ja.C5107c.g()     // Catch: A6.b -> L7e
            if (r11 == 0) goto L3f
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: A6.b -> L7e
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: A6.b -> L7e
            com.apple.android.music.download.b r1 = new com.apple.android.music.download.b     // Catch: A6.b -> L7e
            r1.<init>()     // Catch: A6.b -> L7e
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r3 = com.apple.android.music.AppleMusicApplication.a.b()     // Catch: A6.b -> L7e
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: A6.b -> L7e
            com.apple.android.music.AppleMusicApplication$d r5 = r11.f37877L     // Catch: A6.b -> L7e
            com.apple.android.music.X0 r6 = new com.apple.android.music.X0     // Catch: A6.b -> L7e
            r6.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.V0 r7 = new com.apple.android.music.V0     // Catch: A6.b -> L7e
            r7.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.U0 r8 = new com.apple.android.music.U0     // Catch: A6.b -> L7e
            r8.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.W0 r9 = new com.apple.android.music.W0     // Catch: A6.b -> L7e
            r9.<init>()     // Catch: A6.b -> L7e
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r10 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: A6.b -> L7e
            com.apple.android.medialibrary.library.a.Z(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: A6.b -> L7e
            goto L72
        L3f:
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: A6.b -> L7e
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: A6.b -> L7e
            com.apple.android.music.download.b r1 = new com.apple.android.music.download.b     // Catch: A6.b -> L7e
            r1.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: A6.b -> L7e
            com.apple.android.music.AppleMusicApplication$d r5 = r11.f37877L     // Catch: A6.b -> L7e
            com.apple.android.music.X0 r6 = new com.apple.android.music.X0     // Catch: A6.b -> L7e
            r6.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.V0 r7 = new com.apple.android.music.V0     // Catch: A6.b -> L7e
            r7.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.U0 r8 = new com.apple.android.music.U0     // Catch: A6.b -> L7e
            r8.<init>()     // Catch: A6.b -> L7e
            com.apple.android.music.W0 r9 = new com.apple.android.music.W0     // Catch: A6.b -> L7e
            r9.<init>()     // Catch: A6.b -> L7e
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r10 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: A6.b -> L7e
            com.apple.android.medialibrary.library.a r11 = com.apple.android.medialibrary.library.a.f37766E     // Catch: A6.b -> L7e
            java.lang.Class<com.apple.android.medialibrary.library.a> r11 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r11)     // Catch: A6.b -> L7e
            r3 = 0
            com.apple.android.medialibrary.library.a.Z(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r11)     // Catch: A6.b -> L7e
        L72:
            com.apple.android.medialibrary.results.SVMediaError r11 = new com.apple.android.medialibrary.results.SVMediaError     // Catch: A6.b -> L7e
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError     // Catch: A6.b -> L7e
            r11.<init>(r0)     // Catch: A6.b -> L7e
            goto L82
        L7a:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L7c
            throw r0     // Catch: A6.b -> L7e
        L7c:
            r0 = move-exception
            goto L7a
        L7e:
            r0 = move-exception
            r11 = r0
            com.apple.android.medialibrary.results.SVMediaError r11 = r11.f328a
        L82:
            Mh.k r11 = p522zh.m.g(r11)
            return r11
    }

    private final java.util.List<com.apple.android.music.library.model.LibrarySections> generateHeadersToDisplay(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r4, boolean r5, boolean r6) {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Collection r4 = (java.util.Collection) r4
            r0.addAll(r4)
            com.apple.android.music.library.model.LibraryState r4 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r4 != r1) goto L1f
            if (r5 != 0) goto L1f
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r2 = r0.contains(r4)
            if (r2 != 0) goto L1f
            r0.add(r4)
        L1f:
            if (r5 == 0) goto L4f
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r0.remove(r4)
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            boolean r5 = r4.isEnabled()
            r2 = 0
            if (r5 != 0) goto L35
            com.apple.android.music.library.model.LibraryState r5 = r3.getCurrentLibraryState()
            if (r5 != r1) goto L3e
        L35:
            boolean r5 = r0.contains(r4)
            if (r5 != 0) goto L3e
            r0.add(r2, r4)
        L3e:
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.PINS
            r0.remove(r4)
            if (r6 != 0) goto L59
            com.apple.android.music.library.model.LibraryState r3 = r3.getCurrentLibraryState()
            if (r3 == r1) goto L59
            r0.add(r2, r4)
            goto L59
        L4f:
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.PINS
            r0.remove(r3)
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            r0.remove(r3)
        L59:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r3 = r3.areMusicVideosAllowed()
            if (r3 != 0) goto L68
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            r0.remove(r3)
        L68:
            return r0
    }

    public static /* synthetic */ void notifyModeChanged$default(com.apple.android.music.library2.LibraryViewModel r0, boolean r1, boolean r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.notifyModeChanged(r1, r2, r3, r4)
            return
    }

    private static final com.apple.android.music.library.model.LibraryState notifyModeChanged$lambda$12(boolean r0, boolean r1, boolean r2, boolean r3, com.apple.android.music.library2.LibraryViewModel r4) {
            if (r0 == 0) goto L5
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            return r0
        L5:
            if (r1 == 0) goto La
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            return r0
        La:
            if (r2 == 0) goto L14
            if (r3 == 0) goto L11
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            return r0
        L11:
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            return r0
        L14:
            if (r3 == 0) goto L19
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            goto L1b
        L19:
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
        L1b:
            androidx.lifecycle.SavedStateHandle r1 = r4.savedState
            java.lang.String r2 = com.apple.android.music.library2.LibraryViewModel.SAVED_LIBRARY_STATE
            r1.c(r2, r0)
            return r0
    }

    private final void notifyRecentItemsChanged(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.recentItemsLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    private final boolean showDownloadedSection(com.apple.android.music.library.model.LibrarySections r3) {
            r2 = this;
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r0) goto L27
            ja.Y r3 = p202ja.Y.f60604a
            r3.getClass()
            ja.E0 r3 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60606c
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L27
            boolean r3 = r2.isDownloadsEmpty
            if (r3 != 0) goto L27
            boolean r2 = r2.isLibraryEmpty
            if (r2 != 0) goto L27
            r2 = 1
            return r2
        L27:
            r2 = 0
            return r2
    }

    public static /* synthetic */ void unpinItem$default(com.apple.android.music.library2.LibraryViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2, p308oi.a r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 0
        La:
            r0.unpinItem(r1, r2, r3)
            return
    }

    private final void updatePage(com.apple.android.medialibrary.results.l r4, com.apple.android.medialibrary.results.l r5, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r6, boolean r7) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto Lb
            int r1 = r4.getItemCount()
            if (r1 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = r0
        Lc:
            java.util.List r6 = r3.generateHeadersToDisplay(r6, r7, r1)
            r3.notifyHeadersChanged(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r4 == 0) goto L37
            int r7 = r4.getItemCount()
            if (r7 <= 0) goto L37
            int r7 = r4.getItemCount()
            r1 = r0
        L25:
            if (r1 >= r7) goto L37
            com.apple.android.music.model.CollectionItemView r2 = r4.getItemAtIndex(r1)
            if (r2 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r2)
            r6.add(r2)
        L34:
            int r1 = r1 + 1
            goto L25
        L37:
            r6.size()
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.originalPinnedItemList
            r4.clear()
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.originalPinnedItemList
            r4.addAll(r6)
            r3.notifyPinItemsChanged(r6)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            if (r5 == 0) goto L6a
            int r6 = r5.getItemCount()
            if (r6 <= 0) goto L6a
            int r6 = r5.getItemCount()
        L58:
            if (r0 >= r6) goto L6a
            com.apple.android.music.model.CollectionItemView r7 = r5.getItemAtIndex(r0)
            if (r7 == 0) goto L67
            com.apple.android.music.mediaapi.models.MediaEntity r7 = C9.C1012e.i(r7)
            r4.add(r7)
        L67:
            int r0 = r0 + 1
            goto L58
        L6a:
            r3.notifyRecentItemsChanged(r4)
            return
    }

    public final void cacheNewItemPositions(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r1 = this;
            java.lang.String r0 = "newLibItemPositions"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.size()
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1._libraryPins
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = p042bi.v.O0(r2)
            r1.setValue(r2)
            return
    }

    public final void commitChangesToLibrarySections(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r6) {
            r5 = this;
            if (r6 != 0) goto La
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r6 = r5.headersLiveData
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
        La:
            if (r6 == 0) goto L57
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.ArrayList r6 = p042bi.v.O0(r6)
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r1 = r6.contains(r0)
            if (r1 != 0) goto L1d
            r6.add(r0)
        L1d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r1 = r6.iterator()
        L2c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            com.apple.android.music.library.model.LibrarySections r2 = (com.apple.android.music.library.model.LibrarySections) r2
            android.util.Pair r3 = new android.util.Pair
            int r4 = r2.getPosition()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r2 = r2.isEnabled()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3.<init>(r4, r2)
            r0.add(r3)
            goto L2c
        L51:
            p202ja.Y.y(r0)
            r5.commitPersistedSections(r6)
        L57:
            return
    }

    public final void createNewPlaylist(android.content.Context r3, long r4) {
            r2 = this;
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r3, r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.utils.w0 r0 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            com.apple.android.music.utils.ExtensionsKt.k(r2, r0)
            java.lang.String r0 = "launchMode"
            r1 = 2
            r2.putInt(r0, r1)
            java.lang.String r0 = "intent_key_new_playlist_parent_pid"
            r2.putLong(r0, r4)
            java.lang.String r4 = "intent_destination_id"
            r5 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r4 = r2.getInt(r4, r5)
            r5 = 4
            M9.p.d(r3, r4, r2, r5)
            return
    }

    public final void forceNextLibraryRecentsRequery() {
            r1 = this;
            r0 = 1
            r1.forceRequeryRecentDownloads = r0
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.library2.C3643a> getBannerProgressLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.a> r0 = r0.bannerProgressLiveData
            return r0
    }

    public final com.apple.android.music.library.model.LibraryState getCurrentLibraryState() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r0.libraryStateLiveData
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.model.LibraryState r0 = (com.apple.android.music.library.model.LibraryState) r0
            return r0
    }

    public final java.util.List<com.apple.android.music.library.model.LibrarySections> getCurrentSectionHeaders() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r0 = r0.headersLiveData
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.library.model.LibrarySections>> getHeadersLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r0 = r0.headersLiveData
            return r0
    }

    public final boolean getIgnoreAllLibraryImportUpdates() {
            r0 = this;
            boolean r0 = r0.ignoreAllLibraryImportUpdates
            return r0
    }

    public final Qj.x0<com.apple.android.music.library3.G> getLibraryLoaderState() {
            r0 = this;
            Qj.x0<com.apple.android.music.library3.G> r0 = r0.libraryLoaderState
            return r0
    }

    public final Qj.x0<com.apple.android.music.library3.H> getLibraryLoadingErrorState() {
            r0 = this;
            Qj.x0<com.apple.android.music.library3.H> r0 = r0.libraryLoadingErrorState
            return r0
    }

    public final Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getLibraryPins() {
            r0 = this;
            Qj.x0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.libraryPins
            return r0
    }

    public final java.lang.Object getLibraryPins$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.library2.LibraryViewModel.c
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.library2.LibraryViewModel$c r0 = (com.apple.android.music.library2.LibraryViewModel.c) r0
            int r1 = r0.f44173c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44173c = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$c r0 = new com.apple.android.music.library2.LibraryViewModel$c
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f44171a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f44173c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L48
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.android.music.library.model.LibraryQueryHelper r5 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r4 = r4.isDownloadedMusicMode()
            r5.<init>(r4)
            zh.m r4 = r5.getLibraryPins()
            r0.f44173c = r3
            java.lang.Object r5 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            java.lang.String r4 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r5, r4)
            return r5
    }

    public final java.lang.Object getLibraryRecents$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.l> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.library2.LibraryViewModel.d
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.library2.LibraryViewModel$d r0 = (com.apple.android.music.library2.LibraryViewModel.d) r0
            int r1 = r0.f44176c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44176c = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$d r0 = new com.apple.android.music.library2.LibraryViewModel$d
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f44174a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f44176c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r9)
            goto Lf5
        L28:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            p020ai.r.b(r9)
            com.apple.android.medialibrary.results.l r9 = r8.recentsQueryResult
            com.apple.android.music.library.model.LibraryState r2 = r8.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r2 != r4) goto L4b
            if (r9 == 0) goto L4b
            boolean r2 = r9.h()
            if (r2 != 0) goto L4b
            Mh.k r8 = p522zh.m.g(r9)
            goto Lec
        L4b:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L59
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            long r4 = r2.q0()
            int r2 = (int) r4
            goto L5a
        L59:
            r2 = -1
        L5a:
            com.apple.android.music.library.model.LibraryState r4 = r8.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r4 != r5) goto L82
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L6f
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            long r4 = r4.a0()
            goto L71
        L6f:
            r4 = -1
        L71:
            if (r9 == 0) goto L78
            int r6 = r9.k()
            goto L7b
        L78:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L7b:
            long r6 = (long) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L82
            r8.forceRequeryRecentDownloads = r3
        L82:
            com.apple.android.music.library.model.LibraryState r4 = r8.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r5 = r8.previousLibraryStateObserved
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r5)
            boolean r4 = r8.forceRequeryRecentDownloads
            if (r4 != 0) goto Lb1
            if (r2 == 0) goto Lb1
            int r4 = r8.svQueryResultVersionNumber
            if (r4 != r2) goto Lb1
            if (r9 == 0) goto Lb1
            boolean r2 = r9.h()
            if (r2 != 0) goto Lb1
            com.apple.android.music.library.model.LibraryState r2 = r8.previousLibraryStateObserved
            com.apple.android.music.library.model.LibraryState r4 = r8.getCurrentLibraryState()
            if (r2 == r4) goto La9
            goto Lb1
        La9:
            r8.isDownloadedMusicMode()
            Mh.k r8 = p522zh.m.g(r9)
            goto Lec
        Lb1:
            r8.isDownloadedMusicMode()
            r9 = 0
            r8.forceRequeryRecentDownloads = r9
            boolean r9 = r8.isDownloadedMusicMode()
            if (r9 == 0) goto Ld5
            com.apple.android.music.library.model.LibraryState r9 = r8.getCurrentLibraryState()
            r8.previousLibraryStateObserved = r9
            com.apple.android.music.library.model.LibraryQueryHelper r9 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r2 = r8.isDownloadedMusicMode()
            r9.<init>(r2)
            com.apple.android.music.library.model.LibraryState r8 = r8.getCurrentLibraryState()
            zh.m r8 = r9.getLibraryRecentlyDownloaded(r8)
            goto Lec
        Ld5:
            com.apple.android.music.library.model.LibraryState r9 = r8.getCurrentLibraryState()
            r8.previousLibraryStateObserved = r9
            com.apple.android.music.library.model.LibraryQueryHelper r9 = new com.apple.android.music.library.model.LibraryQueryHelper
            boolean r2 = r8.isDownloadedMusicMode()
            r9.<init>(r2)
            com.apple.android.music.library.model.LibraryState r8 = r8.getCurrentLibraryState()
            zh.m r8 = r9.getLibraryRecentlyAdded(r8)
        Lec:
            r0.f44176c = r3
            java.lang.Object r9 = com.apple.android.music.utils.P0.a(r8, r0)
            if (r9 != r1) goto Lf5
            return r1
        Lf5:
            java.lang.String r8 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r9, r8)
            return r9
    }

    public final Qj.x0<java.lang.Boolean> getLibraryRefreshingState() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.libraryRefreshingState
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.library.model.LibraryState> getLibraryStateLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r0.libraryStateLiveData
            return r0
    }

    public final Qj.InterfaceC1832g<java.lang.Boolean> getMediaLibraryCreationFlow() {
            r3 = this;
            Xh.c r3 = com.apple.android.medialibrary.library.a.f37767F
            java.lang.String r0 = "libraryCreationObservable(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            Qj.b r3 = p515z9.j.a(r3)
            com.apple.android.music.library2.LibraryViewModel$e r0 = new com.apple.android.music.library2.LibraryViewModel$e
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            Qj.K r1 = new Qj.K
            r1.<init>(r3, r0)
            return r1
    }

    public final Qj.InterfaceC1832g<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> getMediaLibraryInitializedFlow() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            if (r3 == 0) goto L1d
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            Xh.c r3 = r3.f37786p
            if (r3 == 0) goto L1d
            Qj.b r3 = p515z9.j.a(r3)
            com.apple.android.music.library2.LibraryViewModel$f r0 = new com.apple.android.music.library2.LibraryViewModel$f
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            Qj.K r1 = new Qj.K
            r1.<init>(r3, r0)
            return r1
        L1d:
            Qj.f r3 = Qj.C1831f.f16108a
            return r3
    }

    public final Qj.InterfaceC1832g<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> getMediaLibraryUpdateFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.c r0 = r0.f37787q
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            Qj.f r0 = Qj.C1831f.f16108a
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getRecentItemsLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.recentItemsLiveData
            return r0
    }

    public final int getRemainingDownloadsCount() {
            r0 = this;
            z0.r0 r0 = r0.remainingDownloadsCount$delegate
            int r0 = r0.p()
            return r0
    }

    public final java.lang.Object getSectionHeaderList$app_fuseRelease(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r5, boolean r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.library.model.LibrarySections>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.library2.LibraryViewModel.g
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.library2.LibraryViewModel$g r0 = (com.apple.android.music.library2.LibraryViewModel.g) r0
            int r1 = r0.f44181c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44181c = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$g r0 = new com.apple.android.music.library2.LibraryViewModel$g
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f44179a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f44181c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L58
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r7)
            if (r6 == 0) goto L41
            com.apple.android.music.library.model.LibraryState r6 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r7 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r6 != r7) goto L41
            Mh.k r4 = p522zh.m.g(r5)
            goto L4f
        L41:
            com.apple.android.music.library.model.LibraryQueryHelper r6 = new com.apple.android.music.library.model.LibraryQueryHelper
            r7 = 0
            r6.<init>(r7)
            com.apple.android.music.library.model.LibraryState r4 = r4.getCurrentLibraryState()
            zh.m r4 = r6.getSectionsToShow(r5, r4)
        L4f:
            r0.f44181c = r3
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r7 != r1) goto L58
            return r1
        L58:
            java.lang.String r4 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r7, r4)
            return r7
    }

    public final androidx.lifecycle.H<kotlin.Unit> getShowLibraryBottomSheetEditMenuLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Unit> r0 = r0.showLibraryBottomSheetEditMenuLiveData
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.library2.I> getTitlesLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.I> r0 = r0.titlesLiveData
            return r0
    }

    public final java.util.List<com.apple.android.music.library.model.LibrarySections> getUserSelectedSectionHeaders(boolean r8, boolean r9) {
            r7 = this;
            java.util.List r0 = p202ja.Y.l()
            r7.userSelectedSections = r0
            com.apple.android.music.library.model.LibraryState r0 = r7.getCurrentLibraryState()
            java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> r1 = r7.userSelectedSections
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            java.util.List<? extends android.util.Pair<java.lang.Integer, java.lang.Boolean>> r0 = r7.userSelectedSections
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L127
            com.apple.android.music.library.model.LibraryState r8 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r9 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r8 != r9) goto Lc0
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = r0
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r9, r4)
            r3.<init>(r4)
            java.util.Iterator r9 = r9.iterator()
        L37:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r9.next()
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r4 = r4.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            r3.add(r4)
            goto L37
        L4b:
            java.util.Set r9 = p042bi.v.R0(r3)
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8e
            java.lang.Object r3 = r0.next()
            android.util.Pair r3 = (android.util.Pair) r3
            java.lang.Object r4 = r7.component1(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r3 = r7.component2(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r4)
            if (r4 == 0) goto L53
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r4 != r5) goto L87
            boolean r5 = r7.showDownloadedSection(r4)
            if (r5 == 0) goto L87
            r4.setEnabled(r1)
            goto L8a
        L87:
            r4.setEnabled(r3)
        L8a:
            r8.add(r4)
            goto L53
        L8e:
            hi.b r7 = com.apple.android.music.library2.LibraryViewModel.b.f44170a
            r7.getClass()
            bi.c$b r0 = new bi.c$b
            r0.<init>(r7)
        L98:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto Lbf
            java.lang.Object r7 = r0.next()
            com.apple.android.music.library.model.LibrarySections r7 = (com.apple.android.music.library.model.LibrarySections) r7
            int r1 = r7.getPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r9.contains(r1)
            if (r1 != 0) goto L98
            boolean r1 = r7.isHidden()
            if (r1 != 0) goto L98
            r7.setEnabled(r2)
            r8.add(r7)
            goto L98
        Lbf:
            return r8
        Lc0:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.apple.android.music.library.model.LibraryState r9 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r9 == r3) goto Ldd
            com.apple.android.music.library.model.LibraryState r9 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r9 == r3) goto Ldd
            com.apple.android.music.library.model.LibraryState r9 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r9 != r3) goto Lde
        Ldd:
            r2 = r1
        Lde:
            java.util.Iterator r9 = r0.iterator()
        Le2:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L126
            java.lang.Object r0 = r9.next()
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r3 = r7.component1(r0)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r0 = r7.component2(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.getItemAtPosition(r3)
            if (r3 == 0) goto Le2
            if (r2 == 0) goto L10c
            if (r0 != 0) goto L10e
        L10c:
            if (r2 != 0) goto L115
        L10e:
            r3.setEnabled(r0)
            r8.add(r3)
            goto Le2
        L115:
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r0) goto Le2
            boolean r0 = r7.showDownloadedSection(r3)
            if (r0 == 0) goto Le2
            r3.setEnabled(r1)
            r8.add(r3)
            goto Le2
        L126:
            return r8
        L127:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r9 = com.apple.android.music.library.model.LibrarySections.getDefaultEnabledSections(r9)
            hi.b r3 = com.apple.android.music.library2.LibraryViewModel.b.f44170a
            r3.getClass()
            bi.c$b r4 = new bi.c$b
            r4.<init>(r3)
        L13a:
            boolean r3 = r4.hasNext()
            if (r3 == 0) goto L195
            java.lang.Object r3 = r4.next()
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            boolean r5 = r9.contains(r3)
            if (r5 != 0) goto L150
            r3.setEnabled(r2)
            goto L16c
        L150:
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r3 != r5) goto L16c
            if (r8 != 0) goto L169
            boolean r5 = r7.isDownloadsEmpty
            if (r5 != 0) goto L169
            boolean r5 = r7.isDownloadedMusicMode()
            if (r5 == 0) goto L161
            goto L169
        L161:
            boolean r5 = r7.isDownloadsEmpty
            if (r5 != 0) goto L16c
            r3.setEnabled(r1)
            goto L16c
        L169:
            r3.setEnabled(r2)
        L16c:
            com.apple.android.music.library.model.LibraryState r5 = r7.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r5 != r6) goto L185
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            if (r3 != r5) goto L17b
            r3.setEnabled(r2)
        L17b:
            boolean r5 = r3.isHidden()
            if (r5 != 0) goto L13a
            r0.add(r3)
            goto L13a
        L185:
            boolean r5 = r3.isEnabled()
            if (r5 == 0) goto L13a
            boolean r5 = r3.isHidden()
            if (r5 != 0) goto L13a
            r0.add(r3)
            goto L13a
        L195:
            return r0
    }

    public final boolean hasDownloadedContent() {
            r0 = this;
            boolean r0 = r0.isDownloadsEmpty
            r0 = r0 ^ 1
            return r0
    }

    public final com.apple.android.music.library2.LibraryViewModel init(com.apple.android.music.viewmodel.b r2, com.apple.android.music.viewmodel.c r3) {
            r1 = this;
            java.lang.String r0 = "activityAttributesReaderWriter"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "activityChangesNotifier"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.activityLevelAttributesReaderWriterInterface = r2
            r1.notifyActivityOfChanges = r3
            return r1
    }

    public final void initializeEmptyLibraryPage(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r5, boolean r6) {
            r4 = this;
            java.lang.String r0 = "librarySections"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.medialibrary.results.l r0 = r4.recentsQueryResult
            r1 = 0
            if (r0 == 0) goto Lf
            int r0 = r0.getItemCount()
            goto L10
        Lf:
            r0 = r1
        L10:
            r2 = 0
            if (r0 <= 0) goto L20
            com.apple.android.medialibrary.results.l r0 = r4.recentsQueryResultToRelease
            if (r0 == 0) goto L1a
            r0.release()
        L1a:
            com.apple.android.medialibrary.results.l r0 = r4.recentsQueryResult
            r4.recentsQueryResultToRelease = r0
            r4.recentsQueryResult = r2
        L20:
            com.apple.android.music.library.model.LibraryState r0 = r4.getCurrentLibraryState()
            if (r0 == 0) goto L34
            com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 == r3) goto L2b
            r1 = 1
        L2b:
            if (r1 == 0) goto L2e
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 == 0) goto L34
            p202ja.Y.r(r5, r0)
        L34:
            if (r6 != 0) goto L41
            boolean r0 = r4.userStatusUpdatedDirtyFlag
            if (r0 == 0) goto L41
            com.apple.android.medialibrary.results.l r0 = r4.recentsQueryResultToRelease
            if (r0 == 0) goto L41
            r0.release()
        L41:
            r4.updatePage(r2, r2, r5, r6)
            return
    }

    public final boolean isAddMusicToPlaylistMode() {
            r1 = this;
            com.apple.android.music.viewmodel.b r0 = r1.activityLevelAttributesReaderWriterInterface
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isAddMusicMode()
            return r1
    }

    public final boolean isCommitingEditPinChanges() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCommitingEditChanges
            boolean r0 = r0.get()
            return r0
    }

    public final boolean isDownloadedMusicMode() {
            r1 = this;
            com.apple.android.music.viewmodel.b r0 = r1.activityLevelAttributesReaderWriterInterface
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r1 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r1)
            boolean r1 = r1.isDownloadMode()
            return r1
    }

    public final java.lang.Object isLibraryEmpty(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.library2.LibraryViewModel.h
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.library2.LibraryViewModel$h r0 = (com.apple.android.music.library2.LibraryViewModel.h) r0
            int r1 = r0.f44186e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44186e = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$h r0 = new com.apple.android.music.library2.LibraryViewModel$h
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f44184c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f44186e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            com.apple.android.music.library2.LibraryViewModel r6 = r0.f44183b
            com.apple.android.music.library2.LibraryViewModel r0 = r0.f44182a
            p020ai.r.b(r7)
            goto L88
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            com.apple.android.music.library2.LibraryViewModel r6 = r0.f44183b
            com.apple.android.music.library2.LibraryViewModel r2 = r0.f44182a
            p020ai.r.b(r7)
            goto L61
        L3e:
            p020ai.r.b(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 == 0) goto L91
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            boolean r7 = r7.r()
            if (r7 != r4) goto L91
            zh.m r7 = com.apple.android.music.library.model.LibraryQueryHelper.isRecentlyAddedEmpty()
            r0.f44182a = r6
            r0.f44183b = r6
            r0.f44186e = r4
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r0)
            if (r7 != r1) goto L60
            goto L85
        L60:
            r2 = r6
        L61:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r6.isLibraryEmpty = r7
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            com.apple.android.music.library.model.LibraryState r7 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r7 != r5) goto L74
            goto L75
        L74:
            r4 = 0
        L75:
            zh.m r6 = com.apple.android.music.library.model.LibraryQueryHelper.isEntityEmpty(r6, r4)
            r0.f44182a = r2
            r0.f44183b = r2
            r0.f44186e = r3
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            r6 = r2
            r0 = r6
        L88:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r6.isDownloadsEmpty = r7
            r6 = r0
        L91:
            boolean r6 = r6.isLibraryEmpty
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
    }

    public final boolean isServiceDownloading() {
            r0 = this;
            z0.t0 r0 = r0.isServiceDownloading$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final Qj.x0<java.lang.Boolean> isSubscriberEnabled() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.isSubscriberEnabled
            return r0
    }

    public final void loadEntirePageContents(com.apple.android.medialibrary.results.l r3, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r4, com.apple.android.medialibrary.results.l r5, boolean r6) {
            r2 = this;
            java.lang.String r0 = "svPinQueryResults"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "librarySections"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "svQueryResults"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            r5.getItemCount()
            java.util.Objects.toString(r0)
            boolean r0 = r5.h()
            if (r0 != 0) goto L2d
            com.apple.android.medialibrary.results.l r0 = r2.recentsQueryResult
            if (r5 == r0) goto L2d
            r2.recentsQueryResultToRelease = r0
            r2.recentsQueryResult = r5
            int r0 = r5.l()
            r2.svQueryResultVersionNumber = r0
        L2d:
            com.apple.android.music.library.model.LibraryState r0 = r2.getCurrentLibraryState()
            if (r0 == 0) goto L3e
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r0 == r1) goto L38
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 == 0) goto L3e
            p202ja.Y.r(r4, r0)
        L3e:
            boolean r0 = r2.userStatusUpdatedDirtyFlag
            if (r6 != 0) goto L4e
            if (r0 == 0) goto L4e
            com.apple.android.medialibrary.results.l r0 = r2.recentsQueryResultToRelease
            if (r0 == 0) goto L4b
            r0.release()
        L4b:
            r0 = 0
            r2.userStatusUpdatedDirtyFlag = r0
        L4e:
            r2.updatePage(r3, r5, r4, r6)
            return
    }

    public final void notifyHeadersChanged(java.util.List<com.apple.android.music.library.model.LibrarySections> r2) {
            r1 = this;
            java.lang.String r0 = "displayHeaders"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r1 = r1.headersLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }

    public final void notifyLibraryLoaderDataChanged(com.apple.android.music.library3.G r1) {
            r0 = this;
            Qj.j0<com.apple.android.music.library3.G> r0 = r0._libraryLoaderState
            r0.setValue(r1)
            return
    }

    public final void notifyLibraryLoadingErrorChanged(com.apple.android.music.library3.H r1) {
            r0 = this;
            Qj.j0<com.apple.android.music.library3.H> r0 = r0._libraryLoadingErrorState
            r0.setValue(r1)
            return
    }

    public final void notifyModeChanged(com.apple.android.music.library.model.LibraryStateInterpretor.State r9) {
            r8 = this;
            java.lang.String r0 = "interpreterState"
            kotlin.jvm.internal.l.g(r9, r0)
            boolean r2 = r9.isLibrarySectionEditMode()
            boolean r3 = r9.isAddMusicMode()
            boolean r4 = r9.isDownloadMode()
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r8
            notifyModeChanged$default(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final void notifyModeChanged(boolean r3, boolean r4, boolean r5, boolean r6) {
            r2 = this;
            com.apple.android.music.library2.I r0 = new com.apple.android.music.library2.I
            r0.<init>(r3, r4, r6)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.I> r1 = r2.titlesLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r1, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r2.libraryStateLiveData
            com.apple.android.music.library.model.LibraryState r2 = notifyModeChanged$lambda$12(r6, r3, r4, r5, r2)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r2)
            return
    }

    public final void notifyPinItemsChanged(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r4 = this;
            java.lang.String r0 = "pins"
            kotlin.jvm.internal.l.g(r5, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.library2.LibraryViewModel$i r2 = new com.apple.android.music.library2.LibraryViewModel$i
            r2.<init>(r1)
            com.apple.android.music.library2.LibraryViewModel$j r1 = new com.apple.android.music.library2.LibraryViewModel$j
            r3 = 0
            r1.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    public final void notifyProgressBannerChanged(com.apple.android.music.library2.C3643a r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library2.a> r0 = r0.bannerProgressLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            com.apple.android.medialibrary.results.l r0 = r2.recentsQueryResult
            if (r0 == 0) goto La
            r0.release()
        La:
            r0 = 0
            r2.recentsQueryResult = r0
            com.apple.android.medialibrary.results.l r1 = r2.recentsQueryResultToRelease
            if (r1 == 0) goto L14
            r1.release()
        L14:
            r2.recentsQueryResultToRelease = r0
            com.apple.android.medialibrary.results.l r1 = r2.pinsQueryResult
            if (r1 == 0) goto L1d
            r1.release()
        L1d:
            r2.pinsQueryResult = r0
            r2.activityLevelAttributesReaderWriterInterface = r0
            r2.notifyActivityOfChanges = r0
            r2.userSelectedSections = r0
            return
    }

    public final java.lang.Object queryRepresentativeAlbumContent$app_fuseRelease(com.apple.android.music.mediaapi.models.Album r8, kotlin.coroutines.Continuation<? super com.apple.android.music.model.CollectionItemView> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.library2.LibraryViewModel.k
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.library2.LibraryViewModel$k r0 = (com.apple.android.music.library2.LibraryViewModel.k) r0
            int r1 = r0.f44192c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44192c = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$k r0 = new com.apple.android.music.library2.LibraryViewModel$k
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.f44190a
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f44192c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L28
            p020ai.r.b(r7)     // Catch: A6.b -> L84
            goto L71
        L28:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L30:
            p020ai.r.b(r7)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 != 0) goto L3a
            goto L84
        L3a:
            r1 = r7
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.r()
            if (r1 != 0) goto L44
            goto L84
        L44:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r4 = M6.d.b.ID_TYPE_PID
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            boolean r5 = r8 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r8
            goto L54
        L53:
            r8 = r2
        L54:
            if (r8 == 0) goto L5b
            long r5 = r8.getRepresentativeItemPersistentId()
            goto L5d
        L5b:
            r5 = 0
        L5d:
            M6.d r8 = new M6.d
            r8.<init>(r1, r4, r5)
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7     // Catch: A6.b -> L84
            zh.m r7 = r7.C(r8, r2)     // Catch: A6.b -> L84
            r0.f44192c = r3     // Catch: A6.b -> L84
            java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r0)     // Catch: A6.b -> L84
            if (r7 != r9) goto L71
            return r9
        L71:
            kotlin.jvm.internal.l.d(r7)     // Catch: A6.b -> L84
            com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7     // Catch: A6.b -> L84
            int r8 = r7.getItemCount()
            if (r8 != r3) goto L81
            r8 = 0
            com.apple.android.music.model.CollectionItemView r2 = r7.getItemAtIndex(r8)
        L81:
            r7.release()
        L84:
            return r2
    }

    public final java.lang.Object recreateMediaLibraryInstance$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.SVMediaError> r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto Lb
            zh.m r2 = r2.createInstance()
            goto L1e
        Lb:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            zh.m r0 = com.apple.android.medialibrary.library.a.Y(r0)
            com.apple.android.music.library2.LibraryViewModel$l r1 = new com.apple.android.music.library2.LibraryViewModel$l
            r1.<init>(r2)
            Mh.i r2 = r0.f(r1)
        L1e:
            java.lang.Object r2 = com.apple.android.music.utils.P0.a(r2, r3)
            return r2
    }

    public final void refreshHeaders() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r0 = r1.headersLiveData
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lf
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.library.model.LibrarySections>> r1 = r1.headersLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r1, r0)
        Lf:
            return
    }

    public final java.lang.Object reinitializeMediaLibraryInstance$app_fuseRelease(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.library2.LibraryViewModel.m
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.library2.LibraryViewModel$m r0 = (com.apple.android.music.library2.LibraryViewModel.m) r0
            int r1 = r0.f44196c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44196c = r1
            goto L18
        L13:
            com.apple.android.music.library2.LibraryViewModel$m r0 = new com.apple.android.music.library2.LibraryViewModel$m
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f44194a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f44196c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L55
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L40
            com.apple.android.medialibrary.results.SVMediaError r4 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r5 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidMLInstance
            r4.<init>(r5)
            return r4
        L40:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.m r4 = r4.c0(r1)
            r0.f44196c = r2
            java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r0)
            if (r4 != r5) goto L55
            return r5
        L55:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final void removePinItemFromCache(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.j0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1._libraryPins
            java.lang.Object r0 = r1.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            r0.remove(r2)
            r1.setValue(r0)
            return
    }

    public final void setIgnoreAllLibraryImportUpdates(boolean r2) {
            r1 = this;
            boolean r0 = r1.ignoreAllLibraryImportUpdates
            if (r0 == r2) goto L6
            r1.ignoreAllLibraryImportUpdates = r2
        L6:
            return
    }

    public final void setRemainingDownloadsCount(int r1) {
            r0 = this;
            z0.r0 r0 = r0.remainingDownloadsCount$delegate
            r0.f(r1)
            return
    }

    public final void setServiceDownloading(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.isServiceDownloading$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setSubscriberEnabled(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._isSubscriberEnabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void unpinItem(com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, p308oi.a<kotlin.Unit> r6) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L29
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L29
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.library2.LibraryViewModel$n r1 = new com.apple.android.music.library2.LibraryViewModel$n
            r1.<init>(r0)
            com.apple.android.music.library2.LibraryViewModel$o r0 = new com.apple.android.music.library2.LibraryViewModel$o
            r2 = 0
            r0.<init>(r4, r5, r6, r2)
            r4 = 2
            Nj.C1699g.c(r3, r1, r2, r0, r4)
        L29:
            return
    }

    public final void updatePinItemAction(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L29
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L29
            u3.a r3 = androidx.lifecycle.c0.a(r3)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.library2.LibraryViewModel$p r1 = new com.apple.android.music.library2.LibraryViewModel$p
            r1.<init>(r0)
            com.apple.android.music.library2.LibraryViewModel$q r0 = new com.apple.android.music.library2.LibraryViewModel$q
            r2 = 0
            r0.<init>(r4, r5, r2)
            r4 = 2
            Nj.C1699g.c(r3, r1, r2, r0, r4)
        L29:
            return
    }

    public final void updatePinItemNewPositions() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lf
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto Lf
            return
        Lf:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.library2.LibraryViewModel$r r2 = new com.apple.android.music.library2.LibraryViewModel$r
            r2.<init>(r1)
            com.apple.android.music.library2.LibraryViewModel$s r1 = new com.apple.android.music.library2.LibraryViewModel$s
            r3 = 0
            r1.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    public final void updatePullToRefreshState(boolean r1) {
            r0 = this;
            Qj.j0<java.lang.Boolean> r0 = r0._libraryRefreshingSate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }
}
